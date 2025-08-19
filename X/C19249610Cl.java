package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.10Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19249610Cl {
    public static void LIZ(InterfaceC19249710Cm interfaceC19249710Cm, boolean z, String str, String str2, Integer num) {
        String str3;
        int iIntValue;
        String strRelease;
        C19250010Cp performanceMonitor = interfaceC19249710Cm.getPerformanceMonitor();
        if (interfaceC19249710Cm.getHasOpen()) {
            str3 = "refresh";
        } else {
            str3 = "open";
        }
        long beginTime = interfaceC19249710Cm.getBeginTime();
        if (z) {
            InterfaceC19249710Cm.r1.getClass();
            iIntValue = 0;
        } else if (num != null) {
            iIntValue = num.intValue();
        } else {
            InterfaceC19249710Cm.r1.getClass();
            iIntValue = -1;
        }
        if (z) {
            strRelease = null;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch content failed, msg = ");
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        }
        performanceMonitor.LIZ(iIntValue, beginTime, str3, strRelease, str);
        if (z) {
            interfaceC19249710Cm.setHasOpen(true);
        }
    }
}
