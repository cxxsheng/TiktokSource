package X;

import android.animation.Animator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.FloatViewAdsorbState;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.126U, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126U extends ICloudGameFloatLayout {
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C126C f4003m;
    public boolean n;
    public Animator o;

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public final boolean LJFF() {
        return !this.n;
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public final void LJII() {
        C126C c126c = this.f4003m;
        if (c126c != null) {
            c126c.LIZJ(this);
        }
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public Integer getFloatViewHeight() {
        return Integer.valueOf(this.k);
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public Integer getFloatViewWidth() {
        return Integer.valueOf(this.l);
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public ViewGroup.LayoutParams getFloatViewLayoutParam() {
        C126C c126c = this.f4003m;
        if (c126c != null) {
            return c126c.getLayoutParams();
        }
        return null;
    }

    public final void setDragState(boolean z) {
        this.n = z;
    }

    public final void setVisibility(boolean z) {
        C126C c126c = this.f4003m;
        if (c126c != null) {
            UtilityKotlinExtentionsKt.LJIIJJI(c126c, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C126U(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = UtilityKotlinExtentionsKt.LIZJ(36);
        this.l = UtilityKotlinExtentionsKt.LIZJ(36);
        this.n = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0008  */
    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L8
            r1 = 1
            if (r8 == r1) goto L9
            r1 = 2
            if (r8 == r1) goto L9
        L8:
            r1 = 0
        L9:
            X.126C r6 = r7.f4003m
            if (r6 == 0) goto L34
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r0 = "newState"
            org.json.JSONObject r0 = r5.put(r0, r1)     // Catch: java.lang.Throwable -> L1c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1c
            goto L2f
        L1c:
            r4 = move-exception
            java.lang.String r3 = "c.b.g.cl.flo9.clo32"
            java.lang.String r2 = "odra2sta1cha1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L2f:
            java.lang.String r0 = "XplayFloatViewDragStateChange"
            r6.LJI(r0, r5)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C126U.LIZLLL(int):void");
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout
    public final void LJ(FloatViewAdsorbState floatViewAdsorbState) {
        int i;
        Intrinsics.checkNotNullParameter(floatViewAdsorbState, "floatViewAdsorbState");
        super.LJ(floatViewAdsorbState);
        C126C c126c = this.f4003m;
        if (c126c != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (floatViewAdsorbState == FloatViewAdsorbState.ADSORB_LEFT) {
                    i = 0;
                } else {
                    i = 1;
                }
                Result.m1866constructorimpl(jSONObject.put("newState", i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.flo9.clo32", "oflvads2sta1cha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c126c.LJI("XplayFloatViewAdsorbStateChange", jSONObject);
        }
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout, com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.clo32", "com_bytedance_gamecp_cloudgame_impl_float_view_CloudGameFloatLynxContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C777260UUf r12, final kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C126U.LJIIIZ(X.0UUf, kotlin.jvm.functions.Function0):void");
    }
}
