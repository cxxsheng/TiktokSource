package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.schduler.AbsSchduler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F6L, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6L extends AbsSchduler {
    public static volatile boolean f = true;
    public C1F6M d;
    public final ConcurrentHashMap<Integer, String> e;

    public C1F6L() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        MessageQueue queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
        Intrinsics.checkExpressionValueIsNotNull(queue, "Looper.getMainLooper().queue");
        C1F6M c1f6m = new C1F6M(this, queue);
        this.d = c1f6m;
        if (!c1f6m.LIZIZ) {
            queue.addIdleHandler(c1f6m);
            c1f6m.LIZIZ = true;
        }
        this.e = new ConcurrentHashMap<>();
    }

    public final void LJI() {
        synchronized (this.b) {
            if (this.c.size() > 0) {
                String strRemove = this.c.remove(0);
                Intrinsics.checkExpressionValueIsNotNull(strRemove, "inflateList.removeAt(0)");
                String str = strRemove;
                ArrayList<Function0<Unit>> arrayList = this.b.get(str);
                if (arrayList != null) {
                    if (arrayList.size() > 0) {
                        Function0<Unit> function0Remove = arrayList.remove(0);
                        Intrinsics.checkExpressionValueIsNotNull(function0Remove, "inflateTasks!!.removeAt(0)");
                        function0Remove.invoke();
                    } else {
                        this.b.remove(str);
                    }
                }
                if (this.b.size() > 0 && !QmiHandler.hasMessages2(this.a, 1)) {
                    Message messageObtainMessage = this.a.obtainMessage();
                    Intrinsics.checkExpressionValueIsNotNull(messageObtainMessage, "handler.obtainMessage()");
                    messageObtainMessage.what = 1;
                    messageObtainMessage.obj = null;
                    QmiHandler.removeMessages2(this.a, 1);
                    this.a.sendMessageDelayed(messageObtainMessage, 5000L);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI();
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // com.bytedance.nita.schduler.AbsSchduler, X.C1F6S
    public final void LIZIZ(Context context) {
        String str = this.e.get(Integer.valueOf(context.hashCode()));
        if (str != null) {
            synchronized (this.b) {
                if (this.c.size() > 0) {
                    this.b.remove(str);
                    this.c.remove(str);
                }
            }
        }
    }

    @Override // X.C1F6S
    public final void LIZ(int i, Context context, INitaView iNitaView) {
        synchronized (this.b) {
            if (this.b.get(iNitaView.viewTag()) == null) {
                this.b.put(iNitaView.viewTag(), new ArrayList<>());
            }
            ArrayList<Function0<Unit>> arrayList = this.b.get(iNitaView.viewTag());
            if (arrayList == null) {
                Intrinsics.throwNpe();
            }
            arrayList.add(LJ(iNitaView, i, context, AFLambdaS348S0000000_50.get$arr$(280)));
            this.c.add(iNitaView.viewTag());
        }
        if (this.b.size() != 0) {
            if (!(context instanceof C12ZZ)) {
                this.e.put(Integer.valueOf(context.hashCode()), iNitaView.viewTag());
            }
            if (!QmiHandler.hasMessages2(this.a, 1)) {
                Message messageObtainMessage = this.a.obtainMessage();
                Intrinsics.checkExpressionValueIsNotNull(messageObtainMessage, "handler.obtainMessage()");
                messageObtainMessage.what = 1;
                messageObtainMessage.obj = null;
                QmiHandler.removeMessages2(this.a, 1);
                this.a.sendMessageDelayed(messageObtainMessage, 5000L);
            }
            C1F6M c1f6m = this.d;
            if (c1f6m != null && !c1f6m.LIZIZ) {
                c1f6m.LIZ.addIdleHandler(c1f6m);
                c1f6m.LIZIZ = true;
            }
        }
    }
}
