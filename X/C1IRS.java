package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRS, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IRS {
    public static C1IRT LIZIZ() {
        C1IRT value = new SSettingKey<C1IRT>() { // from class: X.1I58
            {
                new C1IRT();
                new C1IRT();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static boolean LIZ(EXTERNAL_CONFIG_TYPE type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0UQA.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return true;
                        }
                        C1IRW c1irwLJI = LIZIZ().LJI();
                        if (c1irwLJI == null || !c1irwLJI.LIZIZ()) {
                            return false;
                        }
                        if (str != null) {
                            if (Intrinsics.areEqual(str, "uvService")) {
                                return c1irwLJI.LIZJ();
                            }
                            if (Intrinsics.areEqual(str, "followService")) {
                                return c1irwLJI.LIZ();
                            }
                            return true;
                        }
                        return true;
                    }
                    return LIZIZ().LIZLLL();
                }
                C1IRV c1irvLJFF = LIZIZ().LJFF();
                if (c1irvLJFF == null || !c1irvLJFF.LIZJ()) {
                    return false;
                }
                if (str != null) {
                    if (Intrinsics.areEqual(str, "gravitySensing")) {
                        return c1irvLJFF.LIZ();
                    }
                    if (Intrinsics.areEqual(str, "orientationChange")) {
                        return c1irvLJFF.LIZIZ();
                    }
                    return true;
                }
                return true;
            }
            return LIZIZ().LIZ();
        }
        C1IRU c1iruLJ = LIZIZ().LJ();
        if (c1iruLJ == null || !c1iruLJ.LIZ()) {
            return false;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -426274807:
                    if (str.equals("rightScroll")) {
                        return c1iruLJ.LIZLLL();
                    }
                    break;
                case 3744723:
                    if (str.equals("zoom")) {
                        return c1iruLJ.LJFF();
                    }
                    break;
                case 114203431:
                    if (str.equals("longPress")) {
                        return c1iruLJ.LIZJ();
                    }
                    break;
                case 1834031882:
                    if (str.equals("upDownScroll")) {
                        return c1iruLJ.LJ();
                    }
                    break;
                case 2102464948:
                    if (str.equals("leftScroll")) {
                        return c1iruLJ.LIZIZ();
                    }
                    break;
            }
        }
        return true;
    }
}
