package X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.dynamic.PoiDynamicActivity;

/* renamed from: X.168d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207672168d implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PoiCollectPageInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9 A[ORIG_RETURN, RETURN] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r7) {
        /*
            r6 = this;
            r3 = 0
            if (r7 == 0) goto L1e
            java.lang.String r1 = r7.getHost()
        L7:
            java.lang.String r0 = "nearby"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L20
            java.lang.String r1 = r7.getPath()
            java.lang.String r0 = "/collection"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            return r5
        L1e:
            r1 = r3
            goto L7
        L20:
            if (r7 != 0) goto L47
            r1 = r3
        L23:
            java.lang.String r0 = "user"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L61
            java.lang.String r1 = r7.getPath()
            java.lang.String r0 = "/my_collection_activity"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L83
            android.content.Intent r0 = r7.getExtra()
            java.lang.String r2 = "user_favorites_type_key"
            if (r0 == 0) goto L4c
            int r1 = r0.getIntExtra(r2, r4)
            r0 = 2
            if (r1 != r0) goto L4c
            return r5
        L47:
            java.lang.String r1 = r7.getHost()
            goto L23
        L4c:
            android.content.Intent r0 = r7.getExtra()
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.getStringExtra(r2)
        L56:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L83
            return r5
        L5f:
            r1 = r3
            goto L56
        L61:
            if (r7 != 0) goto L83
            r0 = r3
        L64:
            java.lang.String r2 = "favorite"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L88
            android.content.Intent r1 = r7.getExtra()
            if (r1 == 0) goto L81
            java.lang.String r0 = "tab_name"
            java.lang.String r1 = r1.getStringExtra(r0)
        L78:
            java.lang.String r0 = "location"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La1
            return r5
        L81:
            r1 = r3
            goto L78
        L83:
            java.lang.String r0 = r7.getHost()
            goto L64
        L88:
            if (r7 != 0) goto La1
            r0 = r3
        L8b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lb9
            android.content.Intent r0 = r7.getExtra()
            java.lang.String r2 = "type"
            if (r0 == 0) goto La6
            int r1 = r0.getIntExtra(r2, r4)
            r0 = 4
            if (r1 != r0) goto La6
            return r5
        La1:
            java.lang.String r0 = r7.getHost()
            goto L8b
        La6:
            android.content.Intent r0 = r7.getExtra()
            if (r0 == 0) goto Lb0
            java.lang.String r3 = r0.getStringExtra(r2)
        Lb0:
            java.lang.String r0 = "4"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Lb9
            return r5
        Lb9:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207672168d.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
    }

    public static void LIZ(Context context, RouteIntent routeIntent) {
        String stringExtra;
        Intent extra;
        if (context == null) {
            return;
        }
        C163Q.LIZ.getClass();
        Intent intent = new Intent(context, (Class<?>) PoiDynamicActivity.class);
        intent.putExtras(C163Q.LIZIZ(routeIntent));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        if (routeIntent == null || (extra = routeIntent.getExtra()) == null || (stringExtra = extra.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        C2401111IsM.LIZIZ.LJLLILLLL(stringExtra);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[PHI: r5
      0x0022: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:8:0x0012, B:10:0x0018, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014 A[PHI: r5
      0x0014: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:8:0x0012, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(final android.content.Context r7, final com.bytedance.router.RouteIntent r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L10
            android.content.Intent r1 = r8.getExtra()
            if (r1 == 0) goto L10
            java.lang.String r0 = "enter_from"
            java.lang.String r5 = r1.getStringExtra(r0)
            if (r5 != 0) goto L14
        L10:
            java.lang.String r5 = ""
            if (r8 == 0) goto L22
        L14:
            android.content.Intent r1 = r8.getExtra()
            if (r1 == 0) goto L22
            java.lang.String r0 = "enter_method"
            java.lang.String r4 = r1.getStringExtra(r0)
            if (r4 != 0) goto L24
        L22:
            java.lang.String r4 = "click_nearby_life_want_inventory"
        L24:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "only_login"
            r2 = 1
            r3.putBoolean(r0, r2)
            java.lang.String r1 = "auth_from_app"
            java.lang.String r0 = "enter_from_nearby_life_card"
            r3.putString(r1, r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L49
            X.168e r0 = new X.168e
            r0.<init>()
            com.ss.android.ugc.aweme.account.AccountProxyService.showLogin(r7, r5, r4, r3, r0)
            return r2
        L49:
            LIZ(r7, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207672168d.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
