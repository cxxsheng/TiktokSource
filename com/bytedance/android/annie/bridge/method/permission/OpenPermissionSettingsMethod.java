package com.bytedance.android.annie.bridge.method.permission;

import X.AbstractC1411170miW;
import X.C1518380pVR;
import X.C1518560pVj;
import X.C1518730pW0;
import X.InterfaceC1518640pVr;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.bridge.method.abs.OpenPermissionSettingsParamModel;
import com.bytedance.android.annie.bridge.method.abs.OpenPermissionSettingsResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OpenPermissionSettingsMethod extends AbstractC1411170miW<OpenPermissionSettingsParamModel, OpenPermissionSettingsResultModel> {
    public Lifecycle.Event a;
    public Context b;
    public Permission c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 5));

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e A[EDGE_INSN: B:42:0x007e->B:18:0x0036 BREAK  A[LOOP:1: B:36:0x006a->B:79:0x006a]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.annie.bridge.method.permission.PermissionStatus LJIIIIZZ(android.content.Context r6, com.bytedance.android.annie.bridge.method.permission.Permission r7) {
        /*
            int[] r4 = X.C1518570pVk.LIZ
            int r0 = r7.ordinal()
            r1 = r4[r0]
            r0 = 4
            if (r1 == r0) goto Lbd
            r0 = 5
            r3 = 1
            r2 = -1
            java.lang.String r5 = "context"
            if (r1 == r0) goto L99
            int r0 = r7.ordinal()
            r1 = r4[r0]
            if (r1 == r3) goto L8c
            r0 = 2
            if (r1 == r0) goto L87
            r0 = 3
            if (r1 == r0) goto L82
            java.util.List r4 = r7.getPermission()
        L24:
            int r0 = r4.size()
            if (r0 != r3) goto L62
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7e
            boolean r2 = X.C1518730pW0.LIZ(r6, r0)
        L36:
            java.util.Map<java.lang.String, X.0pVr> r0 = X.C1518730pW0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            boolean r0 = r6 instanceof android.app.Activity
            if (r0 == 0) goto L60
            android.app.Activity r6 = (android.app.Activity) r6
            if (r6 == 0) goto L60
            java.util.Iterator r1 = r4.iterator()
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L47
            boolean r0 = androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(r6, r0)
            if (r0 != 0) goto L47
        L5b:
            if (r2 == 0) goto L91
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.PERMITTED
            return r0
        L60:
            r3 = 0
            goto L5b
        L62:
            java.util.Map<java.lang.String, X.0pVr> r0 = X.C1518730pW0.LIZ
            if (r6 == 0) goto L7e
            java.util.Iterator r1 = r4.iterator()
        L6a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L6a
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r6, r0)
            if (r0 != r2) goto L6a
        L7e:
            r2 = 0
            goto L36
        L80:
            r2 = 1
            goto L36
        L82:
            java.util.List r4 = X.C1518730pW0.LIZLLL()
            goto L24
        L87:
            java.util.List r4 = X.C1518730pW0.LJFF()
            goto L24
        L8c:
            java.util.List r4 = X.C1518730pW0.LIZJ()
            goto L24
        L91:
            if (r3 == 0) goto L96
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.DENIED
            return r0
        L96:
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.UNDETERMINED
            return r0
        L99:
            java.util.Map<java.lang.String, X.0pVr> r0 = X.C1518730pW0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            boolean r0 = X.C1518730pW0.LJIIIIZZ(r6)
            if (r0 != 0) goto La7
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.DENIED
            return r0
        La7:
            java.lang.String r0 = "android.permission.ACCESS_COARSE_LOCATION"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r6, r0)
            if (r0 == r2) goto Lba
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r6, r0)
            if (r0 == r2) goto Lba
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.PERMITTED
            return r0
        Lba:
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.DENIED
            return r0
        Lbd:
            boolean r0 = X.C1518730pW0.LJI(r6)
            if (r0 == 0) goto Lc6
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.PERMITTED
            return r0
        Lc6:
            com.bytedance.android.annie.bridge.method.permission.PermissionStatus r0 = com.bytedance.android.annie.bridge.method.permission.PermissionStatus.UNDETERMINED
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.method.permission.OpenPermissionSettingsMethod.LJIIIIZZ(android.content.Context, com.bytedance.android.annie.bridge.method.permission.Permission):com.bytedance.android.annie.bridge.method.permission.PermissionStatus");
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Intent intentLIZLLL;
        Intent intentLIZJ;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        OpenPermissionSettingsParamModel params = (OpenPermissionSettingsParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        OpenPermissionSettingsParamModel.Permission permissionLIZ = params.LIZ();
        if (permissionLIZ == null) {
            OpenPermissionSettingsResultModel openPermissionSettingsResultModel = new OpenPermissionSettingsResultModel();
            openPermissionSettingsResultModel.LIZ(OpenPermissionSettingsResultModel.Code.InvalidParam);
            openPermissionSettingsResultModel.LIZIZ("Illegal permission");
            finishWithResult(openPermissionSettingsResultModel);
            return;
        }
        C1518560pVj c1518560pVj = Permission.Companion;
        String string = permissionLIZ.toString();
        c1518560pVj.getClass();
        Permission permissionLIZ2 = C1518560pVj.LIZ(string);
        this.c = permissionLIZ2;
        this.b = context.getContext();
        if (permissionLIZ2 == Permission.UNKNOWN) {
            OpenPermissionSettingsResultModel openPermissionSettingsResultModel2 = new OpenPermissionSettingsResultModel();
            openPermissionSettingsResultModel2.LIZ(OpenPermissionSettingsResultModel.Code.InvalidParam);
            openPermissionSettingsResultModel2.LIZIZ("Illegal permission");
            finishWithResult(openPermissionSettingsResultModel2);
            return;
        }
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        PermissionStatus permissionStatusLJIIIIZZ = LJIIIIZZ(context2, permissionLIZ2);
        if (permissionStatusLJIIIIZZ == PermissionStatus.PERMITTED) {
            OpenPermissionSettingsResultModel openPermissionSettingsResultModel3 = new OpenPermissionSettingsResultModel();
            openPermissionSettingsResultModel3.LIZ(OpenPermissionSettingsResultModel.Code.Success);
            String lowerCase = "PERMITTED".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            openPermissionSettingsResultModel3.LIZIZ(lowerCase);
            String lowerCase2 = "PERMITTED".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            openPermissionSettingsResultModel3.LIZJ(lowerCase2);
            finishWithResult(openPermissionSettingsResultModel3);
            return;
        }
        Context context3 = context.getContext();
        if ((context3 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context3) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver((LifecycleObserver) this.d.getValue());
        }
        if (permissionLIZ2 == Permission.LOCATION && permissionStatusLJIIIIZZ == PermissionStatus.DENIED) {
            Context context4 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context.context");
            Map<String, InterfaceC1518640pVr> map = C1518730pW0.LIZ;
            String brand = Build.MANUFACTURER;
            Map<String, InterfaceC1518640pVr> map2 = C1518730pW0.LIZ;
            Intrinsics.checkNotNullExpressionValue(brand, "brand");
            String lowerCase3 = brand.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            InterfaceC1518640pVr interfaceC1518640pVr = map2.get(lowerCase3);
            if (interfaceC1518640pVr == null || (intentLIZJ = interfaceC1518640pVr.LIZJ(context4)) == null) {
                intentLIZJ = new C1518380pVR().LIZJ(context4);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context4, intentLIZJ);
            return;
        }
        if (permissionLIZ2 == Permission.NOTIFICATION) {
            Context context5 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "context.context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context5, C1518730pW0.LIZIZ(context5));
            return;
        }
        Context context6 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "context.context");
        Map<String, InterfaceC1518640pVr> map3 = C1518730pW0.LIZ;
        String brand2 = Build.MANUFACTURER;
        Map<String, InterfaceC1518640pVr> map4 = C1518730pW0.LIZ;
        Intrinsics.checkNotNullExpressionValue(brand2, "brand");
        String lowerCase4 = brand2.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        InterfaceC1518640pVr interfaceC1518640pVr2 = map4.get(lowerCase4);
        if (interfaceC1518640pVr2 == null || (intentLIZLLL = interfaceC1518640pVr2.LIZ(context6)) == null) {
            intentLIZLLL = C1518380pVR.LIZLLL(context6);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context6, intentLIZLLL);
    }
}
