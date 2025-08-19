package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;

/* renamed from: X.0u68, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694890u68 {
    public static final boolean LIZLLL(Aweme aweme) {
        MixStruct mixInfo;
        if (aweme != null) {
            mixInfo = aweme.getMixInfo();
        } else {
            mixInfo = null;
        }
        return LIZJ(mixInfo);
    }

    public static final boolean LIZ(MixStruct mixStruct) {
        String str;
        if (mixStruct != null && (str = mixStruct.mixId) != null && str.length() > 0 && mixStruct.mixType == 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme == null || !LIZLLL(aweme) || !C1693090u3E.LJIIIIZZ(aweme) || !C1693090u3E.LJIIJ(aweme)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(MixStruct mixStruct) {
        if (mixStruct == null || !LIZ(mixStruct) || !C1694940u6D.LIZJ(mixStruct)) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Aweme aweme) {
        if (aweme == null || !LIZLLL(aweme) || !C1693090u3E.LJIIIIZZ(aweme) || C1693090u3E.LJIIJ(aweme)) {
            return false;
        }
        return true;
    }

    public static final long LJFF(Aweme aweme) {
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            return mixStatisStruct.currentEpisode;
        }
        return 1L;
    }

    public static final long LJI(Aweme aweme) {
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            return mixStatisStruct.updatedToEpisode;
        }
        return 1L;
    }
}
