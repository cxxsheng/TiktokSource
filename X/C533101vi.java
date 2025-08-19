package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C533101vi implements InterfaceC533601vn {
    public final /* synthetic */ CompletionBlock<InterfaceC533001vh> LIZ;

    public C533101vi(CompletionBlock<InterfaceC533001vh> completionBlock) {
        this.LIZ = completionBlock;
    }

    @Override // X.InterfaceC533601vn
    public final void LIZ(Map<String, ? extends Object> res) {
        Intrinsics.checkNotNullParameter(res, "res");
        CompletionBlock<InterfaceC533001vh> completionBlock = this.LIZ;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC533001vh.class);
        ((InterfaceC533001vh) xBaseModelCreateXModel).setData(res);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    @Override // X.InterfaceC533601vn
    public final void onError(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CompletionBlock<InterfaceC533001vh> completionBlock = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload Failed: ");
        sb.append(msg);
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
    }
}
