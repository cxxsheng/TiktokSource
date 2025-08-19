package X;

import android.app.Activity;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VLV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VLV {
    public static C0VA4 LIZ(Activity activity, C0IGY result, String platform) {
        C0VA4 c0va4LIZIZ;
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!platform.equals("toutiao") && !platform.equals("toutiao_v2")) {
            Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
            if (C0VLX.LIZ().LIZ(platform)) {
                c0va4LIZIZ = C0VLX.LIZ().LIZIZ(platform);
            } else {
                return null;
            }
        } else {
            Lazy<ThirdAuthServiceManager> lazy2 = ThirdAuthServiceManager.LIZIZ;
            c0va4LIZIZ = C0VLX.LIZ().LIZIZ("toutiao");
        }
        if (c0va4LIZIZ != null) {
            c0va4LIZIZ.LIZLLL(activity, result, platform);
        }
        return c0va4LIZIZ;
    }
}
