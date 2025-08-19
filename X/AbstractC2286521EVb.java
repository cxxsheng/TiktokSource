package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2286521EVb extends ViewGroup {
    public InterfaceC2286641EVn a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public float g;
    public long h;

    public abstract float LIZ();

    public abstract float LIZIZ();

    public final long getCurProgress() {
        return this.h;
    }

    public final float getHopeHeight() {
        return this.c;
    }

    public final float getHopeWidth() {
        return this.b;
    }

    public final long getLevelTime() {
        return this.e;
    }

    public final float getParentWidth() {
        return this.g;
    }

    public final InterfaceC2286641EVn getRequest() {
        return this.a;
    }

    public final float getScaleRuler() {
        return this.d;
    }

    public final float getXOnScreen() {
        return this.f;
    }

    public void LIZJ() {
        this.b = LIZIZ();
        this.c = LIZ();
    }

    public final void setCurProgress(long j) {
        this.h = j;
    }

    public final void setHopeHeight(float f) {
        this.c = f;
    }

    public final void setHopeWidth(float f) {
        this.b = f;
    }

    public final void setLevelTime(long j) {
        this.e = j;
    }

    public final void setParentWidth(float f) {
        this.g = f;
    }

    public final void setScaleRuler(float f) {
        this.d = f;
    }

    public final void setXOnScreen(float f) {
        this.f = f;
    }

    public final void setParentWidth(int i) {
        this.g = i;
        LIZJ();
    }

    public final void setRequest(InterfaceC2286641EVn interfaceC2286641EVn) {
        Intrinsics.checkNotNullParameter(interfaceC2286641EVn, "<set-?>");
        this.a = interfaceC2286641EVn;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.BasePlugViewGroup", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_timeline_plug_clip_BasePlugViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2286521EVb(Context context, C1EVX request) {
        super(context);
        Intrinsics.checkNotNullParameter(request, "request");
        this.a = request;
    }
}
