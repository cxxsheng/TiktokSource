package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;

/* renamed from: X.0uVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710730uVg {
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5 A[PHI: r5
      0x00a5: PHI (r5v4 android.view.View) = (r5v8 android.view.View), (r5v7 android.view.View) binds: [B:37:0x009d, B:39:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x006a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.view.ViewGroup r14, X.C1710770uVk r15) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1710730uVg.LIZIZ(android.view.ViewGroup, X.0uVk):void");
    }

    public static void LIZ(List list, Map map, View view, int i) throws Resources.NotFoundException {
        View view2;
        ViewGroup.LayoutParams layoutParams;
        String resourceName = null;
        if (view instanceof ViewGroup) {
            for (Object obj : list) {
                C1710740uVh c1710740uVh = (C1710740uVh) map.get(obj);
                if (c1710740uVh != null) {
                    view2 = c1710740uVh.LIZ;
                    layoutParams = c1710740uVh.LIZIZ;
                } else {
                    view2 = null;
                    layoutParams = null;
                }
                if (view2 != null) {
                    if (layoutParams != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                    ((ViewGroup) view).addView(view2);
                    InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa = c1710740uVh.LIZJ;
                    if (interfaceC1710670uVa != null) {
                        interfaceC1710670uVa.setAddType(0);
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry entry : map.entrySet()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("k = ");
                        sb2.append(entry.getKey());
                        sb2.append(", v = ");
                        sb2.append(entry.getValue());
                        sb.append(StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("this Cell is not add in a CellInteract, ");
                    sb3.append(obj);
                    sb3.append(", \n ");
                    sb3.append((Object) sb);
                    C559630LqQ.LJI(new RuntimeException(StringBuilderCache.release(sb3)), true, false, 12);
                }
            }
            return;
        }
        try {
            resourceName = C1740710vI2.LIZJ().getResources().getResourceName(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.fac.cel2", "avietcon4", "java/lang/Exception", ProfileManager.VERSION);
        }
        throw new RuntimeException("can not add cellHolder in a view, container = " + view + ", resName = " + resourceName);
    }
}
