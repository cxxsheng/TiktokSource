package X;

import com.bytedance.android.live.browser.jsbridge.base.AbsGetLinkmicStatusMethod;
import com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusParamModel;
import com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusResultModel;

/* renamed from: X.0C3J, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C3J extends AbsGetLinkmicStatusMethod<GetLinkmicStatusParamModel, GetLinkmicStatusResultModel> {
    public final C0C3R b;

    public C0C3J(C0C3R c0c3r) {
        this.b = c0c3r;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r7, com.bytedance.ies.web.jsbridge2.CallContext r8) {
        /*
            r6 = this;
            com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusParamModel r7 = (com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusParamModel) r7
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r5 = r7.getType()
            java.lang.String r3 = ""
            if (r5 != 0) goto L15
            r5 = r3
        L15:
            java.lang.String r0 = r7.getBiz_id()
            if (r0 == 0) goto L1c
            r3 = r0
        L1c:
            com.google.gson.JsonObject r2 = r7.getExtra()
            X.0Q2i r4 = new X.0Q2i
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r5.toUpperCase(r1)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicGetType r0 = com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicGetType.valueOf(r1)
            r4.<init>(r0, r3, r2)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.0CEk r3 = r0.dynamicService()
            X.0C3R r0 = r6.b
            r1 = 0
            if (r0 == 0) goto L78
            com.google.gson.JsonObject r2 = r0.LJLZ(r4)
        L4e:
            if (r2 != 0) goto L62
            if (r3 != 0) goto L62
        L52:
            X.0Q9O r0 = X.C0Q9K.c
            r0.getClass()
            X.0C5R r0 = X.C0Q9O.LIZ()
            if (r0 == 0) goto L61
            com.google.gson.JsonObject r1 = r0.LJLZ(r4)
        L61:
            r2 = r1
        L62:
            com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusResultModel r1 = new com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusResultModel
            r1.<init>()
            com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusResultModel$Code r0 = com.bytedance.android.live.browser.jsbridge.base.GetLinkmicStatusResultModel.Code.Success
            r1.setCode(r0)
            r1.setData(r2)
            java.lang.String r0 = "get success"
            r1.setMsg(r0)
            r6.finishWithResult(r1)
            return
        L78:
            if (r3 == 0) goto L52
            com.google.gson.JsonObject r2 = r3.LJLZ(r4)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C3J.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
