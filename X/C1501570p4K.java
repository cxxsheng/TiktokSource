package X;

import com.bytedance.ies.xbridge.XBridgeMethod;

/* renamed from: X.0p4K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501570p4K implements InterfaceC1501600p4N {
    public final /* synthetic */ AbstractC1501510p4E LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C1501570p4K(AbstractC1501510p4E abstractC1501510p4E, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1501510p4E;
        this.LIZIZ = callback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L12;
     */
    @Override // X.InterfaceC1501600p4N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel$ResultAction r0 = r8.LIZ
            if (r0 == 0) goto L32
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel$ResultAction r1 = r8.LIZ
            com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel$ResultAction r0 = com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel.ResultAction.SELECT
            if (r1 != r0) goto L40
            X.0p4M r0 = r8.LIZIZ
            if (r0 == 0) goto L32
            java.lang.Integer r0 = r0.LIZ
            if (r0 == 0) goto L32
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "index"
            r3.put(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L40
        L32:
            X.0p4E r0 = r7.LIZ
            com.bytedance.ies.xbridge.XBridgeMethod$Callback r1 = r7.LIZIZ
            r2 = -5
            r3 = 0
            r5 = 12
            r4 = r3
            r6 = r3
            com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(r0, r1, r2, r3, r4, r5, r6)
            return
        L40:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel$ResultAction r0 = r8.LIZ
            if (r0 == 0) goto L52
            java.lang.String r1 = "action"
            java.lang.String r0 = r0.getAction()
            r2.put(r1, r0)
        L52:
            java.lang.String r0 = "detail"
            r2.put(r0, r3)
            X.0p4E r1 = r7.LIZ
            com.bytedance.ies.xbridge.XBridgeMethod$Callback r0 = r7.LIZIZ
            r1.onSuccess(r0, r2, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1501570p4K.LIZ(com.bytedance.ies.xbridge.ui.model.XShowActionSheetResultModel, java.lang.String):void");
    }
}
