package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593820NAr {
    public static final C593820NAr LIZ = new C593820NAr();

    public static void LIZIZ(IKitView iKitView, String schema) {
        LynxView lynxView;
        List<Pair> listLIZ;
        TemplateBundle templateBundle;
        Intrinsics.checkNotNullParameter(schema, "schema");
        View viewRealView = null;
        if (iKitView != null) {
            viewRealView = iKitView.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (listLIZ = C0NAX.LIZ(schema)) != null) {
            for (Pair pair : listLIZ) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if ((second instanceof TemplateBundle) && (templateBundle = (TemplateBundle) second) != null) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C0NBD c0nbd = C0NBD.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("registerDynamicComponent at LynxCardCacheLoader url = ");
                    sb.append(str);
                    ECMallLogUtil.LIZLLL(c0nbd, StringBuilderCache.release(sb));
                    lynxView.registerDynamicComponent(str, templateBundle);
                }
            }
        }
    }

    public static void LIZ(ILynxKitService lynxService, IKitView kitView, Map monitors) {
        Intrinsics.checkNotNullParameter(lynxService, "lynxService");
        Intrinsics.checkNotNullParameter(kitView, "kitView");
        Intrinsics.checkNotNullParameter(monitors, "monitors");
        for (String str : monitors.keySet()) {
            String str2 = (String) monitors.get(str);
            if (str2 == null) {
                str2 = "";
            }
            lynxService.LIZIZ(kitView, str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r10, com.lynx.tasm.TemplateData r11, com.bytedance.lynx.hybrid.base.IKitView r12, java.lang.Integer r13, boolean r14, kotlin.jvm.functions.Function1 r15) {
        /*
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9 = 0
            if (r11 == 0) goto Ld5
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto Ld5
            r3 = 1
            kotlin.Pair[] r1 = new kotlin.Pair[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.String r2 = "pre_decode"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            r1[r9] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r1)
            boolean r0 = X.C0NAY.LIZ(r10)
            if (r0 != 0) goto L2d
            if (r15 == 0) goto L2c
            r15.invoke(r1)
        L2c:
            return r9
        L2d:
            java.lang.String r4 = com.bytedance.android.ec.hybrid.card.util.UriUtilKt.LIZ(r10)
            r6 = 0
            if (r4 != 0) goto Lc5
            r0 = r6
        L35:
            r4 = r6
        L36:
            boolean r5 = r4 instanceof com.lynx.tasm.TemplateBundle
            if (r5 == 0) goto Lc2
            com.lynx.tasm.TemplateBundle r4 = (com.lynx.tasm.TemplateBundle) r4
        L3c:
            kotlin.Lazy r5 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NBC r7 = X.C0NBC.LIZIZ
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r5 = "get decode bundle, itemType = "
            r8.append(r5)
            r8.append(r13)
            java.lang.String r5 = ", url = "
            r8.append(r5)
            r8.append(r10)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r7, r5)
            if (r4 == 0) goto Lae
            boolean r5 = r4.isValid()
            if (r5 != r3) goto Lae
            if (r12 == 0) goto Lc0
            android.view.View r5 = r12.realView()
        L69:
            boolean r7 = r5 instanceof com.lynx.tasm.LynxView
            if (r7 == 0) goto Lbe
            com.lynx.tasm.LynxView r5 = (com.lynx.tasm.LynxView) r5
        L6f:
            if (r12 == 0) goto L7f
            com.bytedance.lynx.hybrid.param.HybridContext r7 = r12.getHybridContext()
            if (r7 == 0) goto L7f
            com.bytedance.lynx.hybrid.IKitInitParam r7 = r7.LIZLLL
            if (r7 == 0) goto L7f
            java.util.Map r6 = r7.LJIIL()
        L7f:
            if (r14 == 0) goto Lb4
            java.lang.Object r0 = r0.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = "__globalProps"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r6)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            com.lynx.tasm.TemplateData r0 = com.lynx.tasm.TemplateData.fromMap(r0)
            r11.updateWithTemplateData(r0)
        L9e:
            r11.markReadOnly()
            if (r5 == 0) goto La6
            r5.renderTemplateBundle(r4, r11, r10)
        La6:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.put(r2, r0)
            r9 = 1
        Lae:
            if (r15 == 0) goto Ld5
            r15.invoke(r1)
            return r9
        Lb4:
            if (r5 == 0) goto L9e
            com.lynx.tasm.TemplateData r0 = com.lynx.tasm.TemplateData.fromMap(r6)
            r5.setGlobalProps(r0)
            goto L9e
        Lbe:
            r5 = r6
            goto L6f
        Lc0:
            r5 = r6
            goto L69
        Lc2:
            r4 = r6
            goto L3c
        Lc5:
            X.0NAZ<java.lang.String, kotlin.Pair<java.lang.Object, java.lang.Boolean>> r0 = X.C0NAY.LIZ
            java.lang.Object r0 = r0.LIZIZ(r4)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L35
            java.lang.Object r4 = r0.getFirst()
            goto L36
        Ld5:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C593820NAr.LIZJ(java.lang.String, com.lynx.tasm.TemplateData, com.bytedance.lynx.hybrid.base.IKitView, java.lang.Integer, boolean, kotlin.jvm.functions.Function1):boolean");
    }
}
