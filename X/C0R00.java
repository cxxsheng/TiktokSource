package X;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R00, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0R00 extends FrameLayout {
    public boolean a;
    public String b;
    public boolean c;
    public Function1<? super Float, Unit> d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public Function0<Unit> h;
    public Function0<Boolean> i;
    public int j;
    public boolean k;
    public boolean l;

    public abstract void LIZ();

    public abstract void LIZIZ(boolean z);

    public abstract void LIZJ();

    public abstract void LIZLLL(int i);

    public abstract void LJ();

    public abstract void LJFF();

    public abstract boolean LJI();

    public abstract boolean LJII();

    public abstract boolean LJIIIIZZ();

    public abstract boolean LJIIIZ();

    public abstract void LJIIJ();

    public abstract int LJIIJJI();

    public abstract void LJIIL(int i);

    public abstract void LJIILIIL();

    public abstract void LJIILJJIL();

    public abstract void LJIILL();

    public abstract void LJIILLIIL(int i, boolean z);

    public abstract void LJIIZILJ();

    public abstract void LJIJ();

    public abstract void LJIJI();

    public abstract boolean LJIJJ();

    public abstract void LJIJJLI(int i);

    public abstract long getActionDownTime();

    public abstract int getLastMode();

    public abstract int getMode();

    public abstract void setActivity(Activity activity);

    public abstract void setCameraShootSource(CameraShootSource cameraShootSource);

    public abstract void setColorSchemeBackground(FrameLayout frameLayout);

    public abstract void setColorSchemeIcon(ImageView imageView);

    public abstract void setColorSchemeIconRes(int i);

    public abstract void setHasBeenMoveScaled(boolean z);

    public abstract void setIsEcommerceIMRecord(boolean z);

    public abstract void setIsRecording(boolean z);

    public abstract void setLiveRecordingDuration(int i);

    public abstract void setOnGestureListener(C1FYZ c1fyz);

    public abstract void setOnLongPressedClickListenerList(List<? extends C1IH2> list);

    public abstract void setPhotoModeStopRecordInterceptor(C0R0K c0r0k);

    public abstract void setPressRecordGestureListener(InterfaceC2384761IGx interfaceC2384761IGx);

    public abstract void setQuickRecordIconRes(int i);

    public abstract void setRecordEffectLoadingListener(C1IH3 c1ih3);

    public abstract void setRecordListener(InterfaceC2384731IGu interfaceC2384731IGu);

    public abstract void setRecordLogicCallbackApi(InterfaceC688550Qss interfaceC688550Qss);

    public abstract void setRecordingTime(long j);

    public abstract void setScaleGestureDetector(ScaleGestureDetector scaleGestureDetector);

    public abstract void setShortVideoContext(ShortVideoContext shortVideoContext);

    public final String getCurBottomTabName() {
        return this.b;
    }

    public int getCurrentScaleMode() {
        return this.j;
    }

    public final boolean getNeedDrawCircle() {
        return this.a;
    }

    public final Function0<Unit> getOnIdleListener() {
        return this.f;
    }

    public final Function1<Float, Unit> getOnRadiusChangeListener() {
        return this.d;
    }

    public final Function0<Unit> getOnRecordingListener() {
        return this.e;
    }

    public final Function0<Unit> getOnStartIdleListener() {
        return this.g;
    }

    public final Function0<Unit> getOnStopRecordListener() {
        return this.h;
    }

    public final boolean getShowQuickShootIconInCombineMode() {
        return this.c;
    }

    public void setCurrentScaleMode(int i) {
        this.j = i;
    }

    public final void setLivePhotoMode(Function0<Boolean> function0) {
        this.i = function0;
    }

    public final void setNeedDrawCircle(boolean z) {
        this.a = z;
    }

    public final void setOnIdleListener(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setOnRadiusChangeListener(Function1<? super Float, Unit> function1) {
        this.d = function1;
    }

    public final void setOnRecordingListener(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setOnStartIdleListener(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setOnStopRecordListener(Function0<Unit> function0) {
        this.h = function0;
    }

    public void setRecordOnStickerPanel(boolean z) {
        this.k = z;
    }

    public void setShotScreenNewMode(boolean z) {
        this.l = z;
    }

    public final void setShowQuickShootIconInCombineMode(boolean z) {
        this.c = z;
    }

    public final void setCurBottomTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.BaseShootRecordLayout", "com_ss_android_ugc_aweme_shortvideo_widget_BaseShootRecordLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0R00(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0R00(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = "";
    }
}
