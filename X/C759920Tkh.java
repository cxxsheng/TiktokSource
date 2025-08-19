package X;

import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;

/* renamed from: X.0Tkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759920Tkh {
    public static final boolean LIZ(Integer num) {
        int type = AnchorBusinessType.BEAUTY_ME_ANCHOR.getTYPE();
        if (num == null || num.intValue() != type) {
            int type2 = AnchorBusinessType.KESONG_ANCHOR.getTYPE();
            if (num == null || num.intValue() != type2) {
                int type3 = AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE();
                if (num == null || num.intValue() != type3) {
                    int type4 = AnchorBusinessType.KESONG_INSPIRATION_ANCHOR.getTYPE();
                    if (num != null && num.intValue() == type4) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
