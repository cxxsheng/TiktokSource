package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.16z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20994916z2 implements InterfaceC20883616h5 {
    public final FrameLayout LIZ;
    public final Context LIZIZ;
    public final Map<String, C20996516zI> LIZJ;
    public final Map<String, Boolean> LIZLLL;
    public final Map<String, Boolean> LJ;

    public final void LIZ() {
        Iterator it = ((LinkedHashMap) this.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            C20996516zI c20996516zI = (C20996516zI) ((Map.Entry) it.next()).getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c20996516zI.LIZ, c20996516zI.LIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c20996516zI.LIZ, c20996516zI.LIZJ);
        }
        ((LinkedHashMap) this.LIZJ).clear();
    }

    public final void LIZIZ(C20977616wF layoutStatus) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(layoutStatus, "layoutStatus");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayoutStatus ");
        sb.append(layoutStatus.LIZ);
        C21223317um.LIZJ(4, "WindowServiceImpl", StringBuilderCache.release(sb), null);
        List<C20971516vG> list = layoutStatus.LIZ;
        if (list != null) {
            for (C20971516vG c20971516vG : list) {
                C20996516zI c20996516zI = (C20996516zI) ((LinkedHashMap) this.LIZJ).get(c20971516vG.LIZ);
                if (c20996516zI == null) {
                    c20996516zI = new C20996516zI(this.LIZIZ, this.LIZ);
                    if (this.LIZLLL.containsKey(c20971516vG.LIZ)) {
                        C1638160scd.LJFF(c20996516zI.LIZIZ, !Intrinsics.areEqual(((LinkedHashMap) this.LIZLLL).get(c20971516vG.LIZ), Boolean.TRUE));
                        TypeIntrinsics.asMutableMap(this.LIZLLL).remove(c20971516vG.LIZ);
                    } else {
                        C1638160scd.LJFF(c20996516zI.LIZIZ, false);
                    }
                    if (this.LJ.containsKey(c20971516vG.LIZ)) {
                        C1638160scd.LJFF(c20996516zI.LIZJ, Intrinsics.areEqual(((LinkedHashMap) this.LJ).get(c20971516vG.LIZ), Boolean.TRUE));
                        TypeIntrinsics.asMutableMap(this.LJ).remove(c20971516vG.LIZ);
                    } else {
                        C1638160scd.LJFF(c20996516zI.LIZJ, !c20971516vG.LJII);
                    }
                }
                C1638160scd.LJFF(c20996516zI.LIZJ, !c20971516vG.LJII);
                if (c20996516zI.LIZIZ.getParent() == null) {
                    c20996516zI.LIZ.addView(c20996516zI.LIZIZ, new FrameLayout.LayoutParams(c20971516vG.LJ, c20971516vG.LJFF));
                }
                if (c20996516zI.LIZJ.getParent() == null) {
                    c20996516zI.LIZ.addView(c20996516zI.LIZJ, new FrameLayout.LayoutParams(c20971516vG.LJ, c20971516vG.LJFF));
                }
                ViewGroup.LayoutParams layoutParams3 = c20996516zI.LIZIZ.getLayoutParams();
                if (!(layoutParams3 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams3) == null) {
                    layoutParams = new FrameLayout.LayoutParams(c20971516vG.LJ, c20971516vG.LJFF);
                }
                layoutParams.width = c20971516vG.LJ;
                layoutParams.height = c20971516vG.LJFF;
                layoutParams.leftMargin = c20971516vG.LIZJ;
                layoutParams.topMargin = c20971516vG.LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20996516zI.LIZIZ, layoutParams);
                ViewGroup.LayoutParams layoutParams4 = c20996516zI.LIZJ.getLayoutParams();
                if (!(layoutParams4 instanceof FrameLayout.LayoutParams) || (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) == null) {
                    layoutParams2 = new FrameLayout.LayoutParams(c20971516vG.LJ, c20971516vG.LJFF);
                }
                layoutParams2.width = c20971516vG.LJ;
                layoutParams2.height = c20971516vG.LJFF;
                layoutParams2.leftMargin = c20971516vG.LIZJ;
                layoutParams2.topMargin = c20971516vG.LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20996516zI.LIZJ, layoutParams2);
                String str = c20971516vG.LIZ;
                if (str != null) {
                    linkedHashMap.put(str, c20996516zI);
                }
            }
        }
        for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
            Object key = entry.getKey();
            C20996516zI c20996516zI2 = (C20996516zI) entry.getValue();
            if (!linkedHashMap.containsKey(key)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c20996516zI2.LIZ, c20996516zI2.LIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c20996516zI2.LIZ, c20996516zI2.LIZJ);
            }
        }
        ((LinkedHashMap) this.LIZJ).clear();
        this.LIZJ.putAll(linkedHashMap);
    }

    public C20994916z2(Context context, FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = container;
        this.LIZIZ = context;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
    }

    @Override // X.InterfaceC20883616h5
    public final void setStatus(String linkerID, boolean z) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStatus linkerID: ");
        sb.append(linkerID);
        sb.append(", isForeGround:");
        sb.append(z);
        C21223317um.LIZJ(4, "WindowServiceImpl", StringBuilderCache.release(sb), null);
        if (this.LIZJ.containsKey(linkerID)) {
            C20996516zI c20996516zI = (C20996516zI) ((LinkedHashMap) this.LIZJ).get(linkerID);
            if (c20996516zI != null) {
                C1638160scd.LJFF(c20996516zI.LIZIZ, !z);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setStatus found rtcContent: ");
            sb2.append(((LinkedHashMap) this.LIZJ).get(linkerID));
            C21223317um.LIZJ(4, "WindowServiceImpl", StringBuilderCache.release(sb2), null);
            return;
        }
        this.LIZLLL.put(linkerID, Boolean.valueOf(z));
        C21223317um.LIZJ(4, "WindowServiceImpl", "setStatus cache", null);
    }
}
