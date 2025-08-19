package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0f9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120430f9a extends AbstractC1120440f9b {
    public static void LIZ(CompletionBlock completionBlock, boolean z) {
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1120460f9d.class));
        InterfaceC1120460f9d interfaceC1120460f9d = (InterfaceC1120460f9d) xBaseModelCreateXModel;
        interfaceC1120460f9d.setCode(1);
        interfaceC1120460f9d.setSuccess(Boolean.valueOf(z));
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v80, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r15, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r16, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r17) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1120430f9a.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
