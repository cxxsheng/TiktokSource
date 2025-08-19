package X;

import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayCollectStateResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.127N, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127N extends AbstractC1415060mon<JsonObject, GetXplayCollectStateResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C127N(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGamePlayEventHelper cloudGamePlayEventHelper;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (cloudGamePlayEventHelper = anonymousClass1258LJJIJL.LJFF) != null) {
            cloudGamePlayEventHelper.LJIIJJI(new ALambdaS564S0200000_39(anonymousClass1258LJJIJL, this, 69), new ALambdaS870S0100000_39(this, 256));
        }
    }
}
