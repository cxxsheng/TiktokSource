package com.bytedance.android.ecom.arch.slice.action;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public final class ActionExtensionKt {
    public static final List<ISlice> getFlattenSlices(ActionUIContext actionUIContext) {
        SlcContext slcContext = getSlcContext(actionUIContext);
        if (slcContext != null) {
            return slcContext.getFlattenSlices();
        }
        return null;
    }

    public static final SlcContext getSlcContext(ActionUIContext actionUIContext) {
        Object obj = actionUIContext.getExtraUiParam().get("slc-context");
        if (!(obj instanceof SlcContext)) {
            obj = null;
        }
        return (SlcContext) obj;
    }

    public static final ISlice getSlice(ActionUIContext actionUIContext) {
        Object obj = actionUIContext.getExtraUiParam().get("slice-data");
        if (!(obj instanceof ISlice)) {
            obj = null;
        }
        return (ISlice) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.Object> LIZLLL(com.bytedance.android.ecom.arch.slice.ISlice r4) {
        /*
            if (r4 == 0) goto L41
            java.util.Map r3 = r4.getData()
            if (r3 == 0) goto L41
        L8:
            java.lang.String r2 = "slice_id"
            r1 = 0
            if (r4 == 0) goto L40
            java.util.Map r0 = r4.getData()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r0.get(r2)
            if (r0 != 0) goto L40
            if (r4 == 0) goto L40
        L1b:
            java.lang.String r0 = r4.getSliceId()
            if (r0 == 0) goto L40
            int r0 = r0.length()
            if (r0 == 0) goto L40
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            if (r4 == 0) goto L32
            java.lang.String r1 = r4.getSliceId()
        L32:
            r3.put(r2, r1)
            if (r4 == 0) goto L40
            java.util.Map r0 = r4.getData()
            if (r0 == 0) goto L40
            r3.putAll(r0)
        L40:
            return r3
        L41:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt.LIZLLL(com.bytedance.android.ecom.arch.slice.ISlice):java.util.Map");
    }

    public static final void setSlcContext(ActionUIContext actionUIContext, SlcContext slcContext) {
        actionUIContext.getExtraUiParam().put("slc-context", slcContext);
    }

    public static final void setSlice(ActionUIContext actionUIContext, ISlice iSlice) {
        actionUIContext.getExtraUiParam().put("slice-data", iSlice);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.Object> LIZ(com.bytedance.android.ecom.arch.slice.action.ActionUIContext r9, com.bytedance.android.ecom.arch.slice.ISlice r10) {
        /*
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.util.Map r5 = LIZLLL(r10)
            r7 = 0
            if (r9 == 0) goto L75
            com.bytedance.android.ecom.arch.slice.ISlice r8 = getSlice(r9)
            android.view.View r1 = r9.getView()
            if (r1 == 0) goto L76
            r0 = 2131395449(0x7f0a8379, float:1.841161E38)
            java.lang.Object r1 = r1.getTag(r0)
        L1d:
            boolean r0 = r1 instanceof com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
            if (r0 != 0) goto L22
            r1 = r7
        L22:
            com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager r1 = (com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager) r1
            if (r1 == 0) goto L70
            java.util.Map r1 = r1.getDataCtx()
            if (r1 == 0) goto L70
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L70
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r4.putAll(r1)
            if (r8 == 0) goto L67
            java.lang.String r0 = r8.getSliceId()
            if (r0 == 0) goto L67
            int r0 = r0.length()
            if (r0 == 0) goto L67
            java.lang.String r3 = "data"
            java.lang.Object r2 = r1.get(r3)
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto L67
            java.util.HashMap r1 = new java.util.HashMap
            java.util.Map r2 = (java.util.Map) r2
            r1.<init>(r2)
            if (r8 == 0) goto L5f
            java.lang.String r7 = r8.getSliceId()
        L5f:
            java.lang.String r0 = "slice_id"
            r1.put(r0, r7)
            r4.put(r3, r1)
        L67:
            r6.putAll(r4)
            java.lang.String r0 = "target"
            r6.put(r0, r5)
            return r6
        L70:
            java.util.Map r4 = LIZLLL(r8)
            goto L67
        L75:
            r8 = r7
        L76:
            r1 = r7
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt.LIZ(com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.ISlice):java.util.Map");
    }

    public static Object LIZIZ(ActionUIContext actionUIContext, String str, ISlice iSlice) {
        SlcContext slcContext;
        SlcExprContext exprContext;
        if (actionUIContext == null || (slcContext = getSlcContext(actionUIContext)) == null || (exprContext = slcContext.getExprContext()) == null) {
            return null;
        }
        return exprContext.evaluate(str, LIZ(actionUIContext, iSlice), null);
    }

    public static Map LIZJ(ActionUIContext actionUIContext, Map map, ISlice iSlice, int i, int i2) {
        SlcContext slcContext;
        SlcExprContext exprContext;
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if (actionUIContext == null || (slcContext = getSlcContext(actionUIContext)) == null || (exprContext = slcContext.getExprContext()) == null) {
            return null;
        }
        return new JsonTemplate(map, exprContext).execute(LIZ(actionUIContext, iSlice), i, null);
    }
}
