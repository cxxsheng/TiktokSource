package X;

import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgXplayFloatViewEventResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.126V, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126V extends AbstractC1412760ml5<C197454127d, CgXplayFloatViewEventResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C126V(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        C197454127d params = (C197454127d) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null) {
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(anonymousClass1258LJJIJL, params, this, 27));
            return;
        }
        C197347123a.LIZ("GameXplayFloatViewEventMethod", "fail to get middleWire");
        CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel = new CgXplayFloatViewEventResultModel();
        cgXplayFloatViewEventResultModel.LIZ(CgXplayFloatViewEventResultModel.Code.Failed);
        finishWithResult(cgXplayFloatViewEventResultModel);
    }
}
