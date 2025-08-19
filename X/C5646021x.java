package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5646021x {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "android.resource://" + context.getPackageName() + '/';
        try {
            switch (i) {
                case 1:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone1);
                case 2:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone2);
                case 3:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone3);
                case 4:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone4);
                case 5:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone5);
                case 6:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone6);
                case 7:
                    return Uri.parse(str + R.raw.douyin_new_customezed_tone7);
                default:
                    return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.t.pus44", "gpussouuri", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
