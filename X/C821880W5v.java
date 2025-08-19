package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821880W5v extends AbstractC1506330pC0 {
    public final String a;
    public C0HDZ b;
    public boolean c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public final RunnableC821890W5w g;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.c = true;
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.c = false;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LIZIZ();
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super.release();
        if (this.e) {
            if (!this.f) {
                ThreadUtils.LIZ(this.g);
            }
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r11 = this;
            X.0HDZ r2 = r11.b
            if (r2 == 0) goto L46
            android.content.Context r0 = r2.LIZIZ
            android.content.ContentResolver r7 = r0.getContentResolver()
            r3 = 100601(0x188f9, float:1.40972E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L4a
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L4a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/database/ContentObserver;)V"
            r10.<init>(r1, r0)
            r0 = 1419588430(0x549d334e, float:5.4013649E12)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 100601(0x188f9, float:1.40972E-40)
            java.lang.String r5 = "android/content/ContentResolver"
            java.lang.String r6 = "unregisterContentObserver"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L4a
        L46:
            r0 = 0
            r11.b = r0
            return
        L4a:
            r7.unregisterContentObserver(r2)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C821880W5v.LIZIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0W5w] */
    public C821880W5v(ContextProviderFactory contextProviderFactory) {
        boolean zHitJsbMemoryOptimization;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        IBulletService iBulletService;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "monitorScreenshot";
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iBulletService = (IBulletService) serviceManager.getService(IBulletService.class)) != null) {
            zHitJsbMemoryOptimization = iBulletService.hitJsbMemoryOptimization();
        } else {
            zHitJsbMemoryOptimization = true;
        }
        this.d = zHitJsbMemoryOptimization;
        this.f = true;
        if (!zHitJsbMemoryOptimization) {
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
        this.g = new Runnable() { // from class: X.0W5w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner2;
                Lifecycle lifecycle2;
                Object context2 = this.a.getContext();
                if ((context2 instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) context2) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle2.addObserver(this.a);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r16, X.InterfaceC537170KvI r17) {
        /*
            r15 = this;
            java.lang.String r0 = "params"
            r5 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "iReturn"
            r4 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r15.e
            r3 = 0
            r8 = 1
            if (r0 != 0) goto L45
            boolean r0 = r15.d
            if (r0 == 0) goto L45
            r15.e = r8
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            if (r0 == 0) goto Ld1
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
        L24:
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r15.f = r0
            if (r0 == 0) goto Lca
            android.content.Context r1 = r15.getContext()
            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L45
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            if (r1 == 0) goto L45
            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
            if (r0 == 0) goto L45
            r0.addObserver(r15)
        L45:
            java.lang.String r0 = "actionType"
            r6 = 0
            int r0 = r5.optInt(r0, r6)
            if (r0 == 0) goto Lc6
            if (r0 != r8) goto Lbc
            X.0HDZ r0 = r15.b
            if (r0 != 0) goto L62
            X.0HDZ r2 = new X.0HDZ
            kotlin.jvm.internal.ALambdaS544S0200000_19 r1 = new kotlin.jvm.internal.ALambdaS544S0200000_19
            r0 = 50
            r1.<init>(r15, r5, r0)
            r2.<init>(r1)
            r15.b = r2
        L62:
            X.0HDZ r5 = r15.b
            if (r5 == 0) goto Lbc
            android.content.Context r0 = r5.LIZIZ
            android.content.ContentResolver r11 = r0.getContentResolver()
            android.net.Uri r2 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 <= r0) goto Lc4
            r1 = 1
        L75:
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r5)
            r7 = 100600(0x188f8, float:1.4097E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11)
            if (r0 != 0) goto Lc0
            r0 = 3
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r12[r6] = r2
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r12[r8] = r0
            r0 = 2
            r12[r0] = r5
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11, r12)
            if (r0 != 0) goto Lc0
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V"
            r14.<init>(r6, r0)
            r0 = 850307391(0x32aea93f, float:2.033323E-8)
            r14.setHashTokenValue(r0)
            r14.psm = r6
            r8 = 100600(0x188f8, float:1.4097E-40)
            java.lang.String r9 = "android/content/ContentResolver"
            java.lang.String r10 = "registerContentObserver"
            java.lang.String r13 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lc0
        Lbc:
            r4.onSuccess(r3)
            return
        Lc0:
            r11.registerContentObserver(r2, r1, r5)
            goto Lbc
        Lc4:
            r1 = 0
            goto L75
        Lc6:
            r15.LIZIZ()
            goto Lbc
        Lca:
            X.0W5w r0 = r15.g
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            goto L45
        Ld1:
            r1 = r3
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C821880W5v.handle(org.json.JSONObject, X.0KvI):void");
    }
}
