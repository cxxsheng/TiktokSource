package X;

import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;

/* renamed from: X.05dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1438205dJ {
    public static final boolean LIZ(SelfFansGroup selfFansGroup) {
        if (selfFansGroup == null || selfFansGroup.LJIIIZ != 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(SelfFansGroup selfFansGroup) {
        Integer numLJIIIZ;
        if (selfFansGroup == null || (numLJIIIZ = selfFansGroup.LJIIIZ()) == null) {
            return false;
        }
        numLJIIIZ.intValue();
        Integer numLJIIIZ2 = selfFansGroup.LJIIIZ();
        if (numLJIIIZ2 == null || numLJIIIZ2.intValue() != 1) {
            return false;
        }
        return true;
    }
}
