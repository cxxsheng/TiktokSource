package X;

import android.content.Context;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.text.DateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.0HX0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HX0 extends AbstractC446570HWi {
    public final C0HYZ d;
    public final C446690HWu e;

    @Override // X.AbstractC446570HWi
    public final void LIZIZ(Message message) throws JSONException {
        if (message != null && message.what == 1) {
            LIZ(this.e, 1);
            this.e.LJFF = ToolUtils.LJFF();
            try {
                QmiHandler.removeMessages2(this.c, 1);
                long jLJFF = ToolUtils.LJFF();
                C446690HWu c446690HWu = this.e;
                if (c446690HWu.LJFF > jLJFF) {
                    c446690HWu.LJFF = jLJFF - TimeUnit.SECONDS.toMillis(c446690HWu.LJ);
                    C0HYZ c0hyz = this.d;
                    if (c0hyz != null) {
                        ((C447000HXz) c0hyz).LIZ(this.e);
                    }
                }
                long millis = TimeUnit.SECONDS.toMillis(this.e.LJ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RadicalStrategy ");
                sb.append(this.e.LIZLLL);
                sb.append(" next wakeup time = ");
                sb.append(DateFormat.getDateTimeInstance().format(new Date(jLJFF + millis)));
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                this.c.sendEmptyMessageDelayed(1, millis);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.str.RadicalStrategy", "onScheduleWakeUp", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            C0HYZ c0hyz2 = this.d;
            if (c0hyz2 != null) {
                ((C447000HXz) c0hyz2).LIZ(this.e);
            }
        }
    }

    public C0HX0(Context context, C446690HWu c446690HWu, String str, C447000HXz c447000HXz) {
        super(context, str);
        this.e = c446690HWu;
        this.d = c447000HXz;
    }
}
