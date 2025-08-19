package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartResult;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KHX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KHX implements C0KHY {
    public final /* synthetic */ CompletionBlock<C0KHU> LIZ;

    public C0KHX(CompletionBlock<C0KHU> completionBlock) {
        this.LIZ = completionBlock;
    }

    @Override // X.C0KHY
    public final void LIZ(MusicChartResult<Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ()) {
            CompletionBlock<C0KHU> completionBlock = this.LIZ;
            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(C0KHU.class);
            C0KHU c0khu = (C0KHU) xBaseModelCreateModel;
            c0khu.setCode(Integer.valueOf(result.LIZ.getCode()));
            c0khu.setMsg(result.LIZ.getMsg());
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(this.LIZ, result.LIZ.getCode(), result.LIZ.getMsg(), null, 4, null);
    }
}
