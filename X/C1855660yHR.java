package X;

import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.DynamicIndicatorServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855660yHR {
    public final /* synthetic */ DynamicIndicatorServiceLogic LIZ;

    public C1855660yHR(DynamicIndicatorServiceLogic dynamicIndicatorServiceLogic) {
        this.LIZ = dynamicIndicatorServiceLogic;
    }

    public static C1855240yGl LIZ(C1855660yHR c1855660yHR, Boolean bool, String str, String str2, String str3, String str4, C1855240yGl c1855240yGl, boolean z, int i) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            c1855240yGl = null;
        }
        boolean zBooleanValue = false;
        if ((i & 64) != 0) {
            z = false;
        }
        c1855660yHR.getClass();
        if (str2 == null) {
            if ((z && (c1855240yGl == null || (Intrinsics.areEqual(c1855240yGl.LIZ, Boolean.TRUE) && Intrinsics.areEqual(bool, Boolean.FALSE)))) || c1855240yGl == null) {
                str2 = null;
            } else {
                str2 = c1855240yGl.LIZJ;
            }
        }
        if (str3 == null) {
            if ((z && (c1855240yGl == null || (Intrinsics.areEqual(c1855240yGl.LIZ, Boolean.TRUE) && Intrinsics.areEqual(bool, Boolean.FALSE)))) || c1855240yGl == null) {
                str3 = null;
            } else {
                str3 = c1855240yGl.LIZLLL;
            }
        }
        if (str4 == null) {
            if ((z && (c1855240yGl == null || (Intrinsics.areEqual(c1855240yGl.LIZ, Boolean.TRUE) && Intrinsics.areEqual(bool, Boolean.FALSE)))) || c1855240yGl == null) {
                str4 = null;
            } else {
                str4 = c1855240yGl.LJ;
            }
        }
        if (bool != null || (c1855240yGl != null && (bool = c1855240yGl.LIZ) != null)) {
            zBooleanValue = bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        if (str == null) {
            if (c1855240yGl != null) {
                str = c1855240yGl.LIZIZ;
            } else {
                str = null;
            }
        }
        C1855240yGl c1855240yGl2 = new C1855240yGl(boolValueOf, str, str2, str3, str4);
        if (Intrinsics.areEqual(c1855240yGl2, c1855240yGl)) {
            return null;
        }
        return c1855240yGl2;
    }
}
