package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976740bPp {
    public static final C973850bLA LIZ(C973600bKl c973600bKl, NearbyPageType pageType) {
        RefreshType refreshType;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        String str4 = null;
        if (c973600bKl != null) {
            refreshType = c973600bKl.LIZIZ;
        } else {
            refreshType = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, Integer.valueOf(C989900bl3.LJII(pageType, refreshType)));
        String strLIZ = "";
        if (!C989900bl3.LJIILJJIL(pageType)) {
            str = "";
            str4 = "";
            str2 = "";
        } else {
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(pageType);
            if (c993790brKLJIIL != null) {
                str4 = c993790brKLJIIL.LJJIJIIJI;
            }
            if (str4 == null) {
                str4 = "";
            }
            if (c993790brKLJIIL == null || (str = c993790brKLJIIL.LJ) == null) {
                str = "";
            }
            if (c993790brKLJIIL == null || (str2 = c993790brKLJIIL.LIZLLL) == null) {
                str2 = "";
            }
            if (str.length() == 0) {
                if (c993790brKLJIIL != null && (str3 = c993790brKLJIIL.LJJIJLIJ) != null) {
                    strLIZ = str3;
                }
                str = strLIZ;
            }
            strLIZ = C989900bl3.LIZ(pageType);
        }
        return new C973850bLA(iLIZIZ, str, str4, strLIZ, str2);
    }
}
