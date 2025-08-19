package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21403518ik {
    public static final C21403518ik LIZ = new C21403518ik();
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static boolean LIZLLL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && !TextUtils.isEmpty(awemeRawAd.getLightWebUrl())) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && LIZLLL(AwemeRawAdExtensions.LIZIZ(aweme))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return -1;
        }
        int i = awemeRawAd.pricingType;
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            if (awemeRawAd.getSystemOrigin() != 1 && awemeRawAd.getAdType() != 1) {
                if (Intrinsics.areEqual(awemeRawAd.getEnterFromMerge(), "ad_link") || !Intrinsics.areEqual(awemeRawAd.getEnterFromMerge(), "ad_feedslive")) {
                    return 1;
                }
            } else {
                return 3;
            }
        }
        return 2;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        Room room;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 105) {
            return true;
        }
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && aweme.getAwemeType() == 101) {
            if (true == room.liveTypeVsLive || true == room.liveTypeVsPremiere) {
                return true;
            }
            return false;
        }
        return false;
    }
}
