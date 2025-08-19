package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.teen.api.ITeenCreationService;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0RNK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RNK implements ByteXGenericLifecycleObserver {
    public String a;
    public ViewGroup b;
    public C14JC c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResumed();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPaused();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyed();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyed() {
        C14JC c14jc = this.c;
        if (c14jc != null) {
            c14jc.release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPaused() {
        C14JC c14jc = this.c;
        if (c14jc != null) {
            c14jc.pause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResumed() {
        C14JC c14jc = this.c;
        if (c14jc != null) {
            c14jc.LJI();
        }
    }

    public C0RNK() {
        ServiceManagerExt.loadService(Reflection.getOrCreateKotlinClass(ITeenCreationService.class)).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0RNO
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                this.LIZ.a = ((ITeenCreationService) obj).getRecognitionGuideFilePath();
            }
        }).requireByUser("");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "closeType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.14JC r0 = r7.c
            if (r0 == 0) goto L9e
            boolean r1 = r0.LIZJ()
            r0 = 1
            if (r1 != r0) goto L9e
        L10:
            r1 = 0
            if (r0 == 0) goto L2f
            X.14JC r0 = r7.c
            if (r0 == 0) goto L1f
            r0.LIZIZ()
            com.ss.ttvideoengine.TTVideoEngine r0 = r0.LIZ
            r0.stop()
        L1f:
            X.14JC r0 = r7.c
            if (r0 == 0) goto L26
            r0.LJ(r1)
        L26:
            X.14JC r0 = r7.c
            if (r0 == 0) goto L2d
            r0.release()
        L2d:
            r7.c = r1
        L2f:
            android.view.ViewGroup r2 = r7.b
            if (r2 == 0) goto L9d
            android.view.ViewParent r1 = r2.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L42
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L42
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r2)
        L42:
            android.content.Context r0 = r2.getContext()
            boolean r0 = r0 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L5c
            android.content.Context r1 = r2.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
            r0.removeObserver(r7)
        L5c:
            long r1 = X.C0RNJ.LJFF
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L9d
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = X.C0RNJ.LJFF
            long r1 = r1 - r3
            X.C0RNJ.LJFF = r5
            com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy r0 = com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy.INSTANCE
            X.0RNN r5 = r0.LIZLLL()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r3 = "enter_from"
            java.lang.String r0 = "video_shoot_page"
            r4.appendParam(r3, r0)
            java.lang.String r3 = "guide_type"
            java.lang.String r0 = "recognize"
            r4.appendParam(r3, r0)
            java.lang.String r0 = "close_type"
            r4.appendParam(r0, r8)
            java.lang.String r0 = "duration"
            r4.appendParam(r0, r1)
            java.util.Map r1 = r4.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "teen_guide_video_close"
            r5.onEvent(r0, r1)
        L9d:
            return
        L9e:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RNK.LIZ(java.lang.String):void");
    }
}
