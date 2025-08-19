package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.ab.preview.HardAdPreviewExtendAreaAB;
import com.ss.android.ugc.aweme.live_ad.ab.preview.SoftAdPreviewExtendAreaAB;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KA {
    public static final boolean LIZ = ((Boolean) SoftAdPreviewExtendAreaAB.LIZ.getValue()).booleanValue();
    public static final boolean LIZIZ = ((Boolean) HardAdPreviewExtendAreaAB.LIZ.getValue()).booleanValue();

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (!aweme.isAd() || awemeRawAdLIZIZ == null) {
            return true;
        }
        if (awemeRawAdLIZIZ.isHardAd()) {
            if (awemeRawAdLIZIZ.getAdPreviewExtendAreaInfo() != null || LIZIZ) {
                return true;
            }
            return false;
        }
        return LIZ;
    }
}
