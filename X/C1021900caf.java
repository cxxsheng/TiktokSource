package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0caf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021900caf {
    public static final void LIZ(FragmentActivity activity) {
        String stringExtra;
        String stringExtra2;
        Boolean boolValueOf;
        String stringExtra3;
        String stringExtra4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C999830c14 c999830c14 = new C999830c14();
        Intent intent = activity.getIntent();
        String stringExtra5 = null;
        try {
            stringExtra = intent.getStringExtra("id");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            stringExtra = null;
        }
        try {
            stringExtra2 = intent.getStringExtra("ids");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            stringExtra2 = null;
        }
        try {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("close_use_feed_cache", false));
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            boolValueOf = null;
        }
        try {
            stringExtra3 = intent.getStringExtra("push_params");
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
            stringExtra3 = null;
        }
        try {
            stringExtra4 = intent.getStringExtra("card_type");
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
            stringExtra4 = null;
        }
        try {
            stringExtra5 = intent.getStringExtra("gd_label");
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
        }
        try {
            C999830c14 c999830c142 = new C999830c14();
            c999830c142.LIZ = Integer.valueOf(intent.getIntExtra("nearby_from", 0));
            c999830c142.LIZIZ = intent.getStringExtra("insert_aweme_ids");
            c999830c142.LIZJ = Integer.valueOf(intent.getIntExtra("insert_type", 0));
            c999830c14 = c999830c142;
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.ho.on.pus6", "papusint2p", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th7);
        }
        C2397141Ilx.LIZIZ.LJIILL(activity);
        C1021910cag c1021910cag = C0M4G.LIZ(activity).b;
        if (c1021910cag != null) {
            c1021910cag.LIZ = stringExtra;
            c1021910cag.LIZIZ = stringExtra2;
            c1021910cag.LIZJ = boolValueOf;
            c1021910cag.LIZLLL = stringExtra3;
            c1021910cag.LJ = stringExtra5;
            c1021910cag.LJFF = stringExtra4;
            c1021910cag.LJI = c999830c14;
        }
    }
}
