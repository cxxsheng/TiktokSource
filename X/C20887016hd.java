package X;

import com.bytedance.android.livesdk.model.RevSeiRegion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20887016hd {
    public static final boolean LIZ(RevSeiRegion revSeiRegion, RevSeiRegion revSeiRegion2) {
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double dValueOf4;
        String uidStr;
        String uidStr2;
        Long lValueOf;
        Long lValueOf2;
        Double dValueOf5;
        Double dValueOf6;
        Double dValueOf7;
        if ((revSeiRegion == null && revSeiRegion2 == null) || Intrinsics.areEqual(revSeiRegion, revSeiRegion2)) {
            return true;
        }
        Double dValueOf8 = null;
        if (revSeiRegion != null) {
            dValueOf = Double.valueOf(revSeiRegion.getX());
        } else {
            dValueOf = null;
        }
        if (revSeiRegion2 != null) {
            dValueOf2 = Double.valueOf(revSeiRegion2.getX());
        } else {
            dValueOf2 = null;
        }
        if (Intrinsics.areEqual(dValueOf, dValueOf2)) {
            if (revSeiRegion != null) {
                dValueOf3 = Double.valueOf(revSeiRegion.getY());
            } else {
                dValueOf3 = null;
            }
            if (revSeiRegion2 != null) {
                dValueOf4 = Double.valueOf(revSeiRegion2.getY());
            } else {
                dValueOf4 = null;
            }
            if (Intrinsics.areEqual(dValueOf3, dValueOf4)) {
                if (revSeiRegion != null) {
                    uidStr = revSeiRegion.getUidStr();
                } else {
                    uidStr = null;
                }
                if (revSeiRegion2 != null) {
                    uidStr2 = revSeiRegion2.getUidStr();
                } else {
                    uidStr2 = null;
                }
                if (Intrinsics.areEqual(uidStr, uidStr2)) {
                    if (revSeiRegion != null) {
                        lValueOf = Long.valueOf(revSeiRegion.getUid());
                    } else {
                        lValueOf = null;
                    }
                    if (revSeiRegion2 != null) {
                        lValueOf2 = Long.valueOf(revSeiRegion2.getUid());
                    } else {
                        lValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        if (revSeiRegion != null) {
                            dValueOf5 = Double.valueOf(revSeiRegion.getWidth());
                        } else {
                            dValueOf5 = null;
                        }
                        if (revSeiRegion2 != null) {
                            dValueOf6 = Double.valueOf(revSeiRegion2.getWidth());
                        } else {
                            dValueOf6 = null;
                        }
                        if (Intrinsics.areEqual(dValueOf5, dValueOf6)) {
                            if (revSeiRegion != null) {
                                dValueOf7 = Double.valueOf(revSeiRegion.getHeight());
                            } else {
                                dValueOf7 = null;
                            }
                            if (revSeiRegion2 != null) {
                                dValueOf8 = Double.valueOf(revSeiRegion2.getHeight());
                            }
                            if (Intrinsics.areEqual(dValueOf7, dValueOf8)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
