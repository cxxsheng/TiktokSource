package X;

/* renamed from: X.0KcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525540KcX extends AbstractC525570Kca {
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r3 == null) goto L18;
     */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r12, com.bytedance.ies.xbridge.model.idl.CompletionBlock r13, com.bytedance.ies.xbridge.XBridgePlatformType r14) {
        /*
            r11 = this;
            X.0KcY r12 = (X.InterfaceC525550KcY) r12
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "callback"
            r5 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r4 = r11.provideContext(r0)
            android.content.Context r4 = (android.content.Context) r4
            if (r4 != 0) goto L26
            r6 = 0
            java.lang.String r7 = "Context not provided in host"
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
            return
        L26:
            java.lang.String r2 = r12.getKey()
            java.lang.String r3 = r12.getBiz()
            int r0 = r2.length()
            r1 = 1
            r6 = 0
            if (r0 != 0) goto L40
            r6 = -3
            java.lang.String r7 = ""
            r8 = 0
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
            return
        L40:
            if (r3 == 0) goto L49
            int r0 = r3.length()
            if (r0 == 0) goto L49
            r1 = 0
        L49:
            r8 = 0
            if (r1 != 0) goto L61
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.bytedance.ies.xbridge.api.INativeStorage r0 = com.bytedance.ies.xbridge.storage.utils.NativeProviderFactory.providerNativeStorage(r4)
            java.lang.Object r3 = X.C525640Kch.LIZ(r0, r3, r2)
        L57:
            if (r3 != 0) goto L8a
        L59:
            java.lang.String r7 = "Key not found in certain storage"
            r9 = 4
            r10 = r8
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r5, r6, r7, r8, r9, r10)
            return
        L61:
            com.bytedance.ies.xbridge.api.INativeStorage r0 = com.bytedance.ies.xbridge.storage.utils.NativeProviderFactory.providerNativeStorage(r4)
            java.lang.Object r3 = r0.getStorageItem(r2)
            if (r3 != 0) goto L8a
            java.lang.Class<com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime> r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.class
            java.lang.Object r0 = r11.provideContext(r0)
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = (com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime) r0
            if (r0 == 0) goto L79
            com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend r0 = r0.LJIIL
            if (r0 != 0) goto L85
        L79:
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime$Companion r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.Companion
            com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = r0.getINSTANCE()
            if (r0 == 0) goto L59
            com.bytedance.ies.xbridge.base.runtime.depend.IHostExternalStorageDepend r0 = r0.LJIIL
            if (r0 == 0) goto L59
        L85:
            java.lang.Object r3 = r0.readStorageValue(r2)
            goto L57
        L8a:
            com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments r1 = com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments.INSTANCE
            java.lang.Class<X.0KcZ> r0 = X.InterfaceC525560KcZ.class
            com.bytedance.ies.xbridge.model.idl.XBaseModel r2 = r1.createModel(r0)
            r1 = r2
            X.0KcZ r1 = (X.InterfaceC525560KcZ) r1
            X.0bGB r0 = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.LIZ(r3)
            r1.setData(r0)
            com.bytedance.ies.xbridge.model.idl.XBaseResultModel r2 = (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) r2
            r0 = 2
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r5, r2, r8, r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C525540KcX.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
