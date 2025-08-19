package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499960p1j {
    public final /* synthetic */ CompletionBlock<InterfaceC1499950p1i> LIZ;

    public C1499960p1j(CompletionBlock<InterfaceC1499950p1i> completionBlock) {
        this.LIZ = completionBlock;
    }

    public final void LIZ(C1499990p1m result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CompletionBlock<InterfaceC1499950p1i> completionBlock = this.LIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1499950p1i.class));
        InterfaceC1499950p1i interfaceC1499950p1i = (InterfaceC1499950p1i) xBaseModelCreateXModel;
        interfaceC1499950p1i.setNeedUpdate(Boolean.valueOf(result.LIZ));
        Long l = result.LIZIZ;
        if (l != null) {
            interfaceC1499950p1i.setTotalSize(Long.valueOf(l.longValue()));
        }
        String str = result.LIZJ;
        if (str != null) {
            interfaceC1499950p1i.setVersion(str);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }
}
