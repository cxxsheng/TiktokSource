package X;

import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814800Vr1 {
    public static PadFeedBreakPoint LIZ(BreakPointClass breakPointClass) {
        Object next;
        Intrinsics.checkNotNullParameter(breakPointClass, "breakPointClass");
        if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZJ)) {
            return PadFeedBreakPoint.POINT_0;
        }
        if (!Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJ)) {
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJFF)) {
                return PadFeedBreakPoint.POINT_480;
            }
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJI)) {
                return PadFeedBreakPoint.POINT_600;
            }
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJII)) {
                return PadFeedBreakPoint.POINT_704;
            }
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIIIZZ)) {
                return PadFeedBreakPoint.POINT_800;
            }
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIIZ)) {
                return PadFeedBreakPoint.POINT_960;
            }
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIJ)) {
                return PadFeedBreakPoint.POINT_1024;
            }
            if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIJJI)) {
                return PadFeedBreakPoint.POINT_1366;
            }
            int iMax = Math.max(breakPointClass.LIZ, (int) PadFeedBreakPoint.POINT_0.getSize());
            PadFeedBreakPoint[] padFeedBreakPointArrValues = PadFeedBreakPoint.values();
            ArrayList arrayList = new ArrayList();
            for (PadFeedBreakPoint padFeedBreakPoint : padFeedBreakPointArrValues) {
                if (padFeedBreakPoint.getSize() <= iMax) {
                    arrayList.add(padFeedBreakPoint);
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    float f = iMax;
                    float fAbs = Math.abs(((PadFeedBreakPoint) next).getSize() - f);
                    do {
                        Object next2 = it.next();
                        float fAbs2 = Math.abs(((PadFeedBreakPoint) next2).getSize() - f);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            next = next2;
                            fAbs = fAbs2;
                        }
                    } while (it.hasNext());
                }
            }
            PadFeedBreakPoint padFeedBreakPoint2 = (PadFeedBreakPoint) next;
            if (padFeedBreakPoint2 == null) {
                PadFeedBreakPoint padFeedBreakPoint3 = PadFeedBreakPoint.POINT_800;
                EnsureManager.ensureNotReachHere("transToPadFeedBreakPoint error!!");
                return padFeedBreakPoint3;
            }
            return padFeedBreakPoint2;
        }
        return PadFeedBreakPoint.POINT_375;
    }
}
