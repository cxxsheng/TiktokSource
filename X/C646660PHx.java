package X;

import com.bytedance.gamecp.cloudgame_impl.desktop.DesktopHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.XplayExitGuideAddShortcutResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0PHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646660PHx extends C0Q0Z<JsonObject, XplayExitGuideAddShortcutResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C646660PHx(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        DesktopHelper desktopHelper;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (desktopHelper = anonymousClass1258LJJIJL.LJIIJ) != null) {
            desktopHelper.LJIIJ();
        }
        XplayExitGuideAddShortcutResultModel xplayExitGuideAddShortcutResultModel = new XplayExitGuideAddShortcutResultModel();
        xplayExitGuideAddShortcutResultModel.LIZ(XplayExitGuideAddShortcutResultModel.Code.Success);
        finishWithResult(xplayExitGuideAddShortcutResultModel);
    }
}
