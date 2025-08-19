package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.push.interfaze.IHostWidgetService;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.UnDeadLog;
import com.bytedance.push.instr.ka.IKASettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447490HZw implements Handler.Callback, Observer {
    public static volatile C447490HZw e;
    public boolean a;
    public long b;
    public IHostWidgetService c;
    public TransmitHandler d;

    public static C447490HZw LIZ() {
        if (e == null) {
            synchronized (C447490HZw.class) {
                if (e == null) {
                    e = new C447490HZw();
                }
            }
        }
        return e;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            int i = message.what;
            if (i == 1801) {
                C0HBG.LIZ().addObserver(this);
            } else {
                if (i == 1802) {
                }
                StackCarrier.restore();
                return false;
            }
            if (C0HBG.LIZLLL()) {
                UnDeadLog.d("UnDozeTask", "do unDoze,updateWidget");
                this.c.updateWidget();
                this.d.sendEmptyMessageDelayed(1802, this.b);
            } else {
                UnDeadLog.d("UnDozeTask", "app is not in background,needn't updateWidget");
            }
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZIZ(Context context) {
        if (ToolUtils.LJJIII(context)) {
            C448160Hb1 c448160Hb1LJJI = ((IKASettings) C0HTK.LIZ(context, IKASettings.class)).LJJI();
            this.a = c448160Hb1LJJI.LJIIIZ;
            long j = c448160Hb1LJJI.LJIIJJI;
            this.b = j;
            if (j <= 0) {
                UnDeadLog.d("UnDozeTask", "mUpdateWidgetIntervalInMill<=0,set mEnableUnDoze to false");
                this.a = false;
            }
            if (this.a) {
                IHostWidgetService hostWidgetService = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getHostWidgetService();
                this.c = hostWidgetService;
                if (hostWidgetService == null) {
                    this.a = false;
                }
            }
            if (this.a) {
                int i = HandlerThreadC447530Ha0.b;
                TransmitHandler transmitHandler = new TransmitHandler(C447540Ha1.LIZ.getLooper(), this);
                QmiHandler.setName2(transmitHandler, "UnDozeTask_init_mHandler");
                this.d = transmitHandler;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mEnableUnDoze is ");
            sb.append(this.a);
            sb.append(" mUpdateWidgetIntervalInMill is ");
            sb.append(this.b);
            UnDeadLog.d("UnDozeTask", StringBuilderCache.release(sb));
            return;
        }
        UnDeadLog.d("UnDozeTask", "cur is not push process,needn't start unDoze task");
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("app from foreground to background, start unDoze after ");
            sb.append(this.b);
            UnDeadLog.d("UnDozeTask", StringBuilderCache.release(sb));
            this.d.sendEmptyMessageDelayed(1802, this.b);
            return;
        }
        UnDeadLog.d("UnDozeTask", "app from background to foreground, stop unDoze");
        QmiHandler.removeMessages2(this.d, 1802);
    }
}
