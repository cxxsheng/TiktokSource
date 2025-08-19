package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821860W5t extends BaseCommonJavaMethod {
    public C0HDX a;
    public boolean b;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.b = true;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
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
        this.b = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJIIIIZZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r11 = this;
            X.0HDX r2 = r11.a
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
            r0 = -1897204027(0xffffffff8eeaf6c5, float:-5.7923084E-30)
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
            r11.a = r0
            return
        L4a:
            r7.unregisterContentObserver(r2)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C821860W5t.LJIIIIZZ():void");
    }

    public C821860W5t(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Object obj = (Context) contextRef.get();
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
        super.attach(contextRef);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r14, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r15) {
        /*
            r13 = this;
            if (r14 != 0) goto L3
            return
        L3:
            if (r15 != 0) goto L6
            return
        L6:
            java.lang.String r0 = "actionType"
            r4 = 0
            int r0 = r14.optInt(r0, r4)
            if (r0 == 0) goto L89
            r6 = 1
            if (r0 != r6) goto L7e
            X.0HDX r0 = r13.a
            if (r0 != 0) goto L24
            X.0HDX r2 = new X.0HDX
            kotlin.jvm.internal.ALambdaS544S0200000_19 r1 = new kotlin.jvm.internal.ALambdaS544S0200000_19
            r0 = 51
            r1.<init>(r13, r14, r0)
            r2.<init>(r1)
            r13.a = r2
        L24:
            X.0HDX r3 = r13.a
            if (r3 == 0) goto L7e
            android.content.Context r0 = r3.LIZIZ
            android.content.ContentResolver r9 = r0.getContentResolver()
            android.net.Uri r2 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 <= r0) goto L87
            r1 = 1
        L37:
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r3)
            r5 = 100600(0x188f8, float:1.4097E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            if (r0 != 0) goto L83
            r0 = 3
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r4] = r2
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r10[r6] = r0
            r0 = 2
            r10[r0] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L83
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V"
            r12.<init>(r4, r0)
            r0 = 1828482230(0x6cfc6cb6, float:2.4413014E27)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 100600(0x188f8, float:1.4097E-40)
            java.lang.String r7 = "android/content/ContentResolver"
            java.lang.String r8 = "registerContentObserver"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L83
        L7e:
            r0 = 0
            r15.onSuccess(r0)
            return
        L83:
            r9.registerContentObserver(r2, r1, r3)
            goto L7e
        L87:
            r1 = 0
            goto L37
        L89:
            r13.LJIIIIZZ()
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C821860W5t.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
    }
}
