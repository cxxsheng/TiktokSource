package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029T {
    public final /* synthetic */ C029W LIZ;
    public final /* synthetic */ CompletionBlock<C029Z> LIZIZ;

    public final void LIZ() {
        CompletionBlock.DefaultImpls.onFailure$default(this.LIZIZ, -100, "channel_bundle_null", null, 4, null);
    }

    public final void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C029W c029w = this.LIZ;
        CompletionBlock<C029Z> completionBlock = this.LIZIZ;
        c029w.getClass();
        C029W.LIZ(completionBlock, null);
    }

    public C029T(C029W c029w, CompletionBlock<C029Z> completionBlock) {
        this.LIZ = c029w;
        this.LIZIZ = completionBlock;
    }
}
