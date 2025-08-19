package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.multitab.MultiTabActivity;
import com.ss.android.ugc.aweme.multitab.MultiTabDialogFragment;
import com.ss.android.ugc.aweme.multitab.entity.MultiTabRouterParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334300kiX implements IInterceptor {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public Bundle b = new Bundle();
    public C1334310kiY c;
    public volatile boolean d;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        if (routeIntent == null || (host = routeIntent.getHost()) == null) {
            host = "";
        }
        if (Intrinsics.areEqual(host, "life_multi_tab")) {
            return true;
        }
        if (routeIntent != null) {
            uri = routeIntent.getUri();
        } else {
            uri = null;
        }
        return C2305621F6n.LIZIZ(uri);
    }

    public static void LIZ(FragmentManager manager, Bundle arguments) {
        MultiTabRouterParams multiTabRouterParams;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        MultiTabDialogFragment multiTabDialogFragment = new MultiTabDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putBundle("biz_arguments", arguments);
        Object obj = arguments.get("multi_tab_router_params");
        if (!(obj instanceof MultiTabRouterParams) || (multiTabRouterParams = (MultiTabRouterParams) obj) == null) {
            multiTabRouterParams = multiTabDialogFragment.u;
        }
        multiTabDialogFragment.u = multiTabRouterParams;
        multiTabDialogFragment.setArguments(bundle);
        Intrinsics.checkNotNullParameter(manager, "manager");
        multiTabDialogFragment.f11367m = false;
        multiTabDialogFragment.n = true;
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(multiTabDialogFragment, "multi_tab_dialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0053 A[EXC_TOP_SPLITTER, PHI: r1 r2 r7 r8 r10
      0x0053: PHI (r1v1 java.lang.String) = (r1v12 java.lang.String), (r1v13 java.lang.String) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r2v3 java.lang.String) = (r2v11 java.lang.String), (r2v12 java.lang.String) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r7v4 java.lang.String) = (r7v6 java.lang.String), (r7v7 java.lang.String) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r8v2 java.lang.String) = (r8v4 java.lang.String), (r8v5 java.lang.String) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r10v0 java.lang.String) = (r10v2 java.lang.String), (r10v3 java.lang.String) binds: [B:22:0x003f, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[PHI: r1 r2 r7 r8
      0x003d: PHI (r1v12 java.lang.String) = (r1v0 java.lang.String), (r1v13 java.lang.String) binds: [B:34:0x0050, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r2v11 java.lang.String) = (r2v2 java.lang.String), (r2v12 java.lang.String) binds: [B:34:0x0050, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r7v6 java.lang.String) = (r7v3 java.lang.String), (r7v7 java.lang.String) binds: [B:34:0x0050, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:34:0x0050, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[PHI: r7
      0x0047: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v10 java.lang.String) binds: [B:25:0x0044, B:11:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004b A[PHI: r2 r7
      0x004b: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v14 java.lang.String) binds: [B:28:0x0048, B:14:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v9 java.lang.String) binds: [B:28:0x0048, B:14:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[PHI: r2 r7 r8
      0x004f: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v13 java.lang.String) binds: [B:31:0x004c, B:17:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x004f: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v8 java.lang.String) binds: [B:31:0x004c, B:17:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x004f: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:31:0x004c, B:17:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r14, com.bytedance.router.RouteIntent r15) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1334300kiX.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0kiY, android.app.Application$ActivityLifecycleCallbacks] */
    public final void LIZIZ(Context context, Bundle bundle, boolean z) {
        Application application;
        this.b = bundle;
        this.a = z;
        Context applicationContext = context.getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != 0) {
            this.d = true;
            if (this.c == null) {
                ?? r0 = new Application.ActivityLifecycleCallbacks() { // from class: X.0kiY
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle savedInstanceState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        FragmentManager supportFragmentManager;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (this.a.d) {
                            C1334300kiX c1334300kiX = this.a;
                            if (c1334300kiX.a) {
                                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(activity);
                                if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                                    C1334300kiX.LIZ(supportFragmentManager, this.a.b);
                                }
                            } else {
                                Bundle arguments = c1334300kiX.b;
                                Intrinsics.checkNotNullParameter(arguments, "arguments");
                                Intent intent = new Intent(activity, (Class<?>) MultiTabActivity.class);
                                intent.putExtra("biz_arguments", arguments);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                            }
                            this.a.d = false;
                        }
                    }
                };
                this.c = r0;
                application.registerActivityLifecycleCallbacks(r0);
            }
        }
    }
}
