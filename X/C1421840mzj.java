package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.bridge.method.abs.LoginResultModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421840mzj extends AbstractC1411140miT<C0KZ4, LoginResultModel> {
    public final WeakReference<Activity> a;
    public final DialogFragment b;

    public C1421840mzj(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(Activity.class);
        if (objProvideInstance != null) {
            this.a = new WeakReference<>(objProvideInstance);
        }
        DialogFragment dialogFragment = (DialogFragment) providerFactory.provideInstance(DialogFragment.class);
        if (dialogFragment != null) {
            this.b = dialogFragment;
        }
    }

    public C1421840mzj(WeakReference<Activity> activityRef, DialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.a = activityRef;
        this.b = dialogFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r9, com.bytedance.ies.web.jsbridge2.CallContext r10) {
        /*
            r8 = this;
            X.0KZ4 r9 = (X.C0KZ4) r9
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Boolean r0 = r9.LIZIZ()
            if (r0 == 0) goto L5d
            boolean r5 = r0.booleanValue()
        L16:
            java.lang.Class<com.bytedance.android.annie.service.userinfo.IUserInfoService> r2 = com.bytedance.android.annie.service.userinfo.IUserInfoService.class
            java.lang.String r1 = r10.getBizKey()
            java.lang.String r0 = "context.bizKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.02Xl r6 = com.bytedance.android.annie.Annie.LJIIIZ(r2, r1)
            com.bytedance.android.annie.service.userinfo.IUserInfoService r6 = (com.bytedance.android.annie.service.userinfo.IUserInfoService) r6
            r6.hasLogin()
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            com.google.gson.JsonObject r4 = r9.LIZ()
            if (r4 == 0) goto L5f
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r3 = r0.iterator()
        L3d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            com.google.gson.JsonElement r0 = r4.get(r2)
            java.lang.String r1 = r0.getAsString()
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.toString()
            r7.put(r2, r1)
            goto L3d
        L5d:
            r5 = 1
            goto L16
        L5f:
            X.0mzk r2 = new X.0mzk
            r2.<init>(r6, r8)
            java.lang.ref.WeakReference<android.app.Activity> r0 = r8.a
            if (r0 == 0) goto L79
            java.lang.Object r1 = r0.get()
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto L79
            if (r5 == 0) goto L91
            r6.LJJLIIIJLLLLLLLZ(r1, r2)
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L90
        L79:
            com.bytedance.android.annie.bridge.method.abs.LoginResultModel r1 = new com.bytedance.android.annie.bridge.method.abs.LoginResultModel
            r1.<init>()
            com.bytedance.android.annie.bridge.method.abs.LoginResultModel$Code r0 = com.bytedance.android.annie.bridge.method.abs.LoginResultModel.Code.Failed
            r1.LIZIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZ(r0)
            java.lang.String r0 = "Activity is Null"
            r1.LIZJ(r0)
            r8.finishWithResult(r1)
        L90:
            return
        L91:
            com.bytedance.android.annie.service.userinfo.IUserInfoService$LoginParamsExt r0 = new com.bytedance.android.annie.service.userinfo.IUserInfoService$LoginParamsExt
            r0.<init>()
            r0.setKeepOpen(r5)
            r6.LJJIIZI(r1, r2, r0)
            androidx.fragment.app.DialogFragment r0 = r8.b
            if (r0 == 0) goto La7
            r0.dismissAllowingStateLoss()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L75
        La7:
            r1.finish()
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1421840mzj.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
