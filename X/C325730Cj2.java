package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325730Cj2 extends FrameLayout implements IECLiveHybridCallback {
    public C325740Cj3 a;
    public IECLiveHybridComponent b;

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onFirstScreen(View view) {
        IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onRuntimeReady(View view) {
        IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325730Cj2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadSuccess(View lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.LynxNodeView", "com_bytedance_android_shopping_feed_resourcecard_view_LynxNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onInnerFallback(int i, String str) {
        IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageFinished(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageStart(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean onFallback(int i, String str) {
        return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadFailed(View lynxView, String str) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        C325740Cj3 c325740Cj3 = this.a;
        if (c325740Cj3 != null) {
            int iLJFF = c325740Cj3.LJFF();
            if (this.a != null) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) Math.ceil((r0.LIZLLL() / iLJFF) * size), 1073741824));
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onReceivedError(View view, String str, String str2) {
        IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z, String str) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
        return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
    }
}
