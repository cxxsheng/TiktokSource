package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0Snm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736350Snm {
    public static final C736350Snm LIZ = new C736350Snm();
    public static int LIZIZ = 1;
    public static int LIZJ = 1;
    public static final ConcurrentHashMap<WeakReference<ViewGroup>, C732670Shq> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> LJ = new ConcurrentHashMap<>();
    public static WeakReference<ViewGroup> LJFF;

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.tools.sticker.coordinate.CoordinateTransformer.coordinateSystemParams", imports = {}))
    public static int LIZJ(ViewGroup viewGroup) {
        C736430Snu c736430SnuLIZIZ = LIZIZ(viewGroup);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LJFF;
        }
        return 1;
    }

    @Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.tools.sticker.coordinate.CoordinateTransformer.coordinateSystemParams", imports = {}))
    public static int LJ(ViewGroup viewGroup) {
        C736430Snu c736430SnuLIZIZ = LIZIZ(viewGroup);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LJ;
        }
        return 1;
    }

    public static int LJIIIZ(C736350Snm c736350Snm) {
        c736350Snm.getClass();
        C736430Snu c736430SnuLIZIZ = LIZIZ(null);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LIZJ;
        }
        return 1;
    }

    @Deprecated(message = "已废弃")
    public static int LJIIJ(ViewGroup viewGroup) {
        C736430Snu c736430SnuLIZIZ = LIZIZ(viewGroup);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LIZLLL;
        }
        return 1;
    }

    public static int LJIILIIL(ViewGroup viewGroup) {
        C736430Snu c736430SnuLIZIZ = LIZIZ(viewGroup);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LJI;
        }
        return 0;
    }

    @Deprecated(message = "已废弃")
    public static int LJII(ViewGroup viewGroup) {
        if ((viewGroup instanceof StickerContainer) && viewGroup.getMeasuredHeight() > 0) {
            return viewGroup.getMeasuredHeight();
        }
        C736430Snu c736430SnuLIZIZ = LIZIZ(viewGroup);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LIZIZ;
        }
        return 1;
    }

    @Deprecated(message = "已废弃")
    public static int LJIIJJI(ViewGroup viewGroup) {
        if ((viewGroup instanceof StickerContainer) && viewGroup.getMeasuredWidth() > 0) {
            return viewGroup.getMeasuredWidth();
        }
        C736430Snu c736430SnuLIZIZ = LIZIZ(viewGroup);
        if (c736430SnuLIZIZ != null) {
            return c736430SnuLIZIZ.LIZ;
        }
        return 1;
    }

    public static void LJIILLIIL(WeakReference weakReference) {
        LIZLLL.remove(weakReference);
        LJ.remove(weakReference);
        if (Intrinsics.areEqual(LJFF, weakReference)) {
            LJFF = null;
        }
    }

    public static boolean LJIILJJIL(WeakReference weakReference) {
        View view = (View) weakReference.get();
        if (view == null) {
            LJIILLIIL(weakReference);
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect.contains(LIZIZ / 2, LIZJ / 2);
    }

    public static void LJIIZILJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        ConcurrentHashMap<WeakReference<ViewGroup>, C732670Shq> concurrentHashMap = LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<WeakReference<ViewGroup>, C732670Shq> entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey().get(), container) || entry.getKey().get() == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            C736350Snm c736350Snm = LIZ;
            WeakReference weakReference = (WeakReference) entry2.getKey();
            c736350Snm.getClass();
            LJIILLIIL(weakReference);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C736430Snu LIZIZ(android.view.ViewGroup r6) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C736350Snm.LIZIZ(android.view.ViewGroup):X.0Snu");
    }

    public static void LJIILL(ViewGroup container, C732670Shq config) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        ConcurrentHashMap<WeakReference<ViewGroup>, C732670Shq> concurrentHashMap = LIZLLL;
        if (!concurrentHashMap.isEmpty()) {
            Iterator<Map.Entry<WeakReference<ViewGroup>, C732670Shq>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getKey().get(), container)) {
                    return;
                }
            }
        }
        LIZLLL.put(new WeakReference<>(container), config);
        C737430SpW.LIZ("[CoordinateTransform:registerContainer], sticker position, container: " + container);
    }

    public static void LIZ(ViewGroup viewGroup, String str) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        if (C734750SlC.LIZ) {
            ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap = LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry : concurrentHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey().get(), viewGroup)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C736430Snu c736430Snu = LJ.get(((Map.Entry) it.next()).getKey());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                from(");
                sb.append(str);
                sb.append(")\n                containerWidth=");
                Integer numValueOf7 = null;
                if (c736430Snu != null) {
                    numValueOf = Integer.valueOf(c736430Snu.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("\n                containerHeight=");
                if (c736430Snu != null) {
                    numValueOf2 = Integer.valueOf(c736430Snu.LIZIZ);
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append("\n                containerOffsetX=");
                if (c736430Snu != null) {
                    numValueOf3 = Integer.valueOf(c736430Snu.LIZJ);
                } else {
                    numValueOf3 = null;
                }
                sb.append(numValueOf3);
                sb.append("\n                containerOffsetY=");
                if (c736430Snu != null) {
                    numValueOf4 = Integer.valueOf(c736430Snu.LIZLLL);
                } else {
                    numValueOf4 = null;
                }
                sb.append(numValueOf4);
                sb.append("\n                canvasWidth=");
                if (c736430Snu != null) {
                    numValueOf5 = Integer.valueOf(c736430Snu.LJ);
                } else {
                    numValueOf5 = null;
                }
                sb.append(numValueOf5);
                sb.append("\n                canvasHeight=");
                if (c736430Snu != null) {
                    numValueOf6 = Integer.valueOf(c736430Snu.LJFF);
                } else {
                    numValueOf6 = null;
                }
                sb.append(numValueOf6);
                sb.append("\n                canvasTop=");
                if (c736430Snu != null) {
                    numValueOf7 = Integer.valueOf(c736430Snu.LJI);
                }
                sb.append(numValueOf7);
                sb.append("\n            ");
                StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(com.ss.android.ugc.tools.sticker.container.StickerContainer r13, X.C732670Shq r14) {
        /*
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.ref.WeakReference<android.view.ViewGroup>, X.0Shq> r0 = X.C736350Snm.LIZLLL
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.lang.Object r0 = r0.get()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r13)
            if (r0 == 0) goto L14
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto L14
        L3c:
            java.util.List r0 = kotlin.collections.MapsKt.toList(r4)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto Lc7
            java.lang.Object r2 = r0.getFirst()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r5 = r0.getSecond()
            X.0Shq r5 = (X.C732670Shq) r5
            if (r14 == 0) goto L73
            java.util.concurrent.ConcurrentHashMap<java.lang.ref.WeakReference<android.view.ViewGroup>, X.0Shq> r4 = X.C736350Snm.LIZLLL
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r3 = r14.LIZ
            kotlin.jvm.functions.Function0<android.graphics.RectF> r1 = r14.LIZIZ
            r5.getClass()
            X.0Shq r0 = new X.0Shq
            r0.<init>(r3, r1)
            r4.put(r2, r0)
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = r14.LIZ
            if (r0 == 0) goto L73
            java.lang.Object r3 = r0.invoke(r13)
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 != 0) goto L8c
        L73:
            r0 = 2
            int[] r4 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r13, r4)
            kotlin.Pair r3 = new kotlin.Pair
            r0 = 0
            r0 = r4[r0]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 1
            r0 = r4[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.<init>(r1, r0)
        L8c:
            X.0Snm r0 = X.C736350Snm.LIZ
            r0.getClass()
            X.0Snu r4 = LJI(r2, r5)
            if (r4 == 0) goto Lc7
            int r5 = r13.getWidth()
            int r6 = r13.getHeight()
            int r9 = r13.getWidth()
            int r10 = r13.getHeight()
            java.lang.Object r0 = r3.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r7 = r0.intValue()
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r8 = r0.intValue()
            r11 = 0
            r12 = 64
            X.0Snu r1 = X.C736430Snu.LIZ(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.util.concurrent.ConcurrentHashMap<java.lang.ref.WeakReference<android.view.ViewGroup>, X.0Snu> r0 = X.C736350Snm.LJ
            r0.put(r2, r1)
        Lc7:
            java.lang.String r0 = "updateContainerCoordinate"
            LIZ(r13, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C736350Snm.LJIJ(com.ss.android.ugc.tools.sticker.container.StickerContainer, X.0Shq):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[PHI: r4
      0x006a: PHI (r4v3 kotlin.Pair<java.lang.Integer, java.lang.Integer>) = (r4v0 kotlin.Pair<java.lang.Integer, java.lang.Integer>), (r4v5 kotlin.Pair<java.lang.Integer, java.lang.Integer>) binds: [B:21:0x0068, B:19:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014d A[PHI: r4
      0x014d: PHI (r4v1 kotlin.Pair<java.lang.Integer, java.lang.Integer>) = (r4v0 kotlin.Pair<java.lang.Integer, java.lang.Integer>), (r4v3 kotlin.Pair<java.lang.Integer, java.lang.Integer>) binds: [B:21:0x0068, B:23:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C736430Snu LJI(java.lang.ref.WeakReference r15, X.C732670Shq r16) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C736350Snm.LJI(java.lang.ref.WeakReference, X.0Shq):X.0Snu");
    }
}
