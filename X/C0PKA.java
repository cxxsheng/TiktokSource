package X;

import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.XplayCloseExitGuidePageResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0PKA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKA extends C0Q0X<C1751906mo, XplayCloseExitGuidePageResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C0PKA(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameDialogHelper cloudGameDialogHelper;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (cloudGameDialogHelper = anonymousClass1258LJJIJL.LJ) != null) {
            ThreadUtils.LIZJ(new RunnableC648250POa(cloudGameDialogHelper));
        }
        XplayCloseExitGuidePageResultModel xplayCloseExitGuidePageResultModel = new XplayCloseExitGuidePageResultModel();
        xplayCloseExitGuidePageResultModel.LIZ(XplayCloseExitGuidePageResultModel.Code.Success);
        finishWithResult(xplayCloseExitGuidePageResultModel);
    }
}
