package X;

import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.skity.graphics.Paint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0XAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848550XAk {
    public static final C848550XAk LJ = new C848550XAk();
    public final C848530XAi LIZ = new C848530XAi();
    public final List<DanmakuConfig> LIZIZ;
    public final List<HashMap<IDanmakuTheme.Mode, C848590XAo<Paint>>> LIZJ;
    public final AtomicInteger LIZLLL;

    public C848550XAk() {
        ArrayList arrayList = new ArrayList(5);
        for (int i = 0; i < 5; i++) {
            arrayList.add(null);
        }
        this.LIZIZ = arrayList;
        ArrayList arrayList2 = new ArrayList(5);
        int i2 = 0;
        do {
            arrayList2.add(null);
            i2++;
        } while (i2 < 5);
        this.LIZJ = arrayList2;
        this.LIZLLL = new AtomicInteger(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C848590XAo<com.bytedance.skity.graphics.Paint> LIZ(com.bytedance.common.ultra.danmaku.DanmakuConfig r7, com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme.Mode r8) {
        /*
            r6 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.concurrent.atomic.AtomicInteger r0 = r6.LIZLLL
            int r0 = r0.get()
            int r0 = r0 % 5
            int r2 = java.lang.Math.abs(r0)
            java.util.List<com.bytedance.common.ultra.danmaku.DanmakuConfig> r0 = r6.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r0.get(r2)
            if (r1 != r7) goto Lc0
            r0 = 1
        L21:
            r5 = 0
            if (r0 == 0) goto L46
            if (r1 == 0) goto L46
            java.util.List<java.util.HashMap<com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme$Mode, X.0XAo<com.bytedance.skity.graphics.Paint>>> r0 = r6.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r2)
            java.util.HashMap r2 = (java.util.HashMap) r2
            if (r2 == 0) goto L46
        L32:
            java.lang.Object r0 = r2.get(r8)
            X.0XAo r0 = (X.C848590XAo) r0
            if (r0 != 0) goto L45
            X.0XAi r0 = r6.LIZ
            com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme r0 = r0.createTheme(r7, r8)
            X.0XAo r0 = (X.C848590XAo) r0
            r2.put(r8, r0)
        L45:
            return r0
        L46:
            java.util.List<com.bytedance.common.ultra.danmaku.DanmakuConfig> r0 = r6.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r4 = r0.iterator()
            r3 = 0
        L4f:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r2 = r4.next()
            com.bytedance.common.ultra.danmaku.DanmakuConfig r2 = (com.bytedance.common.ultra.danmaku.DanmakuConfig) r2
            if (r2 == 0) goto Lbc
            float r0 = r2.getTextSize()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L65:
            float r0 = r7.getTextSize()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb9
            int r1 = r2.getAlpha()
            int r0 = r7.getAlpha()
            if (r1 != r0) goto Lb9
        L79:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            int r0 = r1.intValue()
            if (r0 < 0) goto Lae
            int r1 = r1.intValue()
            java.util.List<java.util.HashMap<com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme$Mode, X.0XAo<com.bytedance.skity.graphics.Paint>>> r0 = r6.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r1)
            java.util.HashMap r2 = (java.util.HashMap) r2
            if (r2 == 0) goto Lae
        L93:
            java.util.concurrent.atomic.AtomicInteger r0 = r6.LIZLLL
            int r0 = r0.incrementAndGet()
            int r0 = r0 % 5
            int r1 = java.lang.Math.abs(r0)
            java.util.List<com.bytedance.common.ultra.danmaku.DanmakuConfig> r0 = r6.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.set(r1, r7)
            java.util.List<java.util.HashMap<com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme$Mode, X.0XAo<com.bytedance.skity.graphics.Paint>>> r0 = r6.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.set(r1, r2)
            goto L32
        Lae:
            java.util.HashMap r2 = new java.util.HashMap
            com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme$Mode[] r0 = com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme.Mode.values()
            int r0 = r0.length
            r2.<init>(r0)
            goto L93
        Lb9:
            int r3 = r3 + 1
            goto L4f
        Lbc:
            r1 = r5
            goto L65
        Lbe:
            r3 = -1
            goto L79
        Lc0:
            r0 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C848550XAk.LIZ(com.bytedance.common.ultra.danmaku.DanmakuConfig, com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme$Mode):X.0XAo");
    }
}
