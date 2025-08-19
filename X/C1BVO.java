package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVO implements C1BWZ {
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public final Map<String, Map<String, Object>> LIZIZ = new ConcurrentHashMap();
    public final Map<String, Integer> LIZJ = new ConcurrentHashMap();
    public final Map<String, Long> LIZLLL = new ConcurrentHashMap();
    public final Map<String, C1BVR> LJ = new ConcurrentHashMap();

    @Override // X.C1BWZ
    public final void LIZIZ(int i, String tabId) {
        Integer num;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVR c1bvr = (C1BVR) ((ConcurrentHashMap) this.LJ).get(tabId);
        if (c1bvr == null) {
            return;
        }
        Long l = c1bvr.LJFF;
        if (l != null && l.longValue() != 0 && (num = c1bvr.LIZJ) != null && num.intValue() == 2) {
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordBadgeHide fail, oldBadgeInfo.hideTime = ");
            sb.append(c1bvr.LJFF);
            sb.append(", oldBadgeInfo.badgeState = ");
            sb.append(c1bvr.LIZJ);
            c1buj.LIZLLL("BottomTabBadgeManager", StringBuilderCache.release(sb));
            return;
        }
        Integer num2 = c1bvr.LJI;
        if ((num2 == null || i != num2.intValue()) && i != 0) {
            C1BUJ c1buj2 = C1BUJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recordBadgeHide fail, badgeType = ");
            sb2.append(i);
            sb2.append(", oldBadgeInfo.dotType = ");
            sb2.append(c1bvr.LJI);
            c1buj2.LIZLLL("BottomTabBadgeManager", StringBuilderCache.release(sb2));
            return;
        }
        ((ConcurrentHashMap) this.LJ).put(tabId, C1BVR.LIZ(c1bvr, null, false, 2, null, Long.valueOf(SystemClock.elapsedRealtime()), null, null, null, null, false, null, null, 8155));
        C1BUJ c1buj3 = C1BUJ.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("recordBadgeHide: lastBadgeInfo[");
        sb3.append(tabId);
        sb3.append("] = ");
        sb3.append(((ConcurrentHashMap) this.LJ).get(tabId));
        c1buj3.LIZLLL("BottomTabBadgeManager", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x016a  */
    @Override // X.C1BWZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r35, java.lang.String r36, java.lang.Integer r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, X.C853280XSp r41, int r42, boolean r43, java.lang.Integer r44) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BVO.LIZ(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, X.0XSp, int, boolean, java.lang.Integer):void");
    }
}
