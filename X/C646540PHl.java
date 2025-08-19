package X;

import com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayPanelVisibilityResultModel;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646540PHl extends AbstractC667570Q0i<JsonObject, GetXplayPanelVisibilityResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C646540PHl(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PFA] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r5, com.bytedance.ies.web.jsbridge2.CallContext r6) {
        /*
            r4 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayPanelVisibilityResultModel r3 = new com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayPanelVisibilityResultModel
            r3.<init>()
            com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayPanelVisibilityResultModel$Code r0 = com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayPanelVisibilityResultModel.Code.Success
            r3.LIZ(r0)
            X.0PFA r2 = new X.0PFA
            r2.<init>()
            java.lang.ref.WeakReference<X.12Bz> r0 = r4.a
            java.lang.Object r1 = r0.get()
            X.12Bz r1 = (X.C19758012Bz) r1
            if (r1 == 0) goto L5c
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZIZ(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider r0 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider) r0
            if (r0 == 0) goto L5c
            X.1258 r0 = r0.LJJIJL()
            if (r0 == 0) goto L5c
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper r0 = r0.LIZJ
            if (r0 == 0) goto L5c
            com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameLynxDialog r0 = r0.v
            if (r0 == 0) goto L5a
            android.app.Dialog r0 = r0.getDialog()
            if (r0 == 0) goto L5a
            boolean r1 = r0.isShowing()
            r0 = 1
            if (r1 != r0) goto L5a
        L4c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L50:
            r2.LIZ(r0)
            r3.LIZIZ(r2)
            r4.finishWithResult(r3)
            return
        L5a:
            r0 = 0
            goto L4c
        L5c:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C646540PHl.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
