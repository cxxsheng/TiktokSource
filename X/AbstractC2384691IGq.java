package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import java.util.List;

/* renamed from: X.1IGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2384691IGq extends AbstractViewOnTouchListenerC2384681IGp {
    public long x4;
    public boolean y4;

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIIZI() {
        LJJIIZ(9);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ long getActionDownTime() {
        return super.getActionDownTime();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ int getCurrentScaleMode() {
        return super.getCurrentScaleMode();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public /* bridge */ /* synthetic */ DashPathEffect getDashPathEffect() {
        return super.getDashPathEffect();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ int getLastMode() {
        return super.getLastMode();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ int getMode() {
        return super.getMode();
    }

    @Override // X.C0R00
    public final void LJ() {
        LJJIIZ(10);
        invalidate();
    }

    @Override // X.C0R00
    public final void LJIILL() {
        int i = this.f5035t;
        if (i == 10 || i == 9) {
            LJJIIZ(12);
            invalidate();
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJIILIIL() {
        LJJJJL();
        int i = this.f5035t;
        if (i == 3 || i == 2 || i == 11) {
            if (this.x4 > 0) {
                LJJIIZ(9);
            } else {
                LJJIIZ(4);
            }
            this.v4 = false;
        }
        LJJIIJZLJL(0);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJIJI() {
        int i = this.f5035t;
        if (i == 1 || i == 4 || i == 12 || (RecordLivePhotoShootButtonStyleB.LIZ() && this.f5035t == 6)) {
            LJJIIZ(2);
            invalidate();
            return;
        }
        int i2 = this.f5035t;
        if (i2 != 10 && i2 != 9) {
            if (i2 == 3 || i2 == 2) {
                LJJIIZ(4);
                return;
            }
            return;
        }
        LJJIIZ(11);
        invalidate();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJIILJJIL() {
        LJJJJL();
        setHasBeenMoveScaled(false);
        this.s4.LIZLLL();
        int i = this.f5035t;
        if (i == 3 || i == 2 || i == 11) {
            if (this.x4 > 0) {
                LJJIIZ(9);
            } else {
                LJJIIZ(4);
            }
        }
        CameraShootSource cameraShootSource = this.t4;
        if (cameraShootSource == null || !cameraShootSource.LJFF()) {
            this.s4.LJI(true);
        }
        this.V0 = System.currentTimeMillis();
        invalidate();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJIL(Context context) {
        super.LJJJIL(context);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setActivity(Activity activity) {
        super.setActivity(activity);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setCameraShootSource(CameraShootSource cameraShootSource) {
        super.setCameraShootSource(cameraShootSource);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setColorSchemeBackground(FrameLayout frameLayout) {
        super.setColorSchemeBackground(frameLayout);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setColorSchemeIcon(ImageView imageView) {
        super.setColorSchemeIcon(imageView);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setColorSchemeIconRes(int i) {
        super.setColorSchemeIconRes(i);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setCurrentScaleMode(int i) {
        super.setCurrentScaleMode(i);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setHasBeenMoveScaled(boolean z) {
        super.setHasBeenMoveScaled(z);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setIsRecording(boolean z) {
        super.setIsRecording(z);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setLiveRecordingDuration(int i) {
        super.setLiveRecordingDuration(i);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setOnGestureListener(C1FYZ c1fyz) {
        super.setOnGestureListener(c1fyz);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setOnLongPressedClickListenerList(List list) {
        super.setOnLongPressedClickListenerList(list);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setPhotoModeStopRecordInterceptor(C0R0K c0r0k) {
        super.setPhotoModeStopRecordInterceptor(c0r0k);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setPressRecordGestureListener(InterfaceC2384761IGx interfaceC2384761IGx) {
        super.setPressRecordGestureListener(interfaceC2384761IGx);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setQuickRecordIconRes(int i) {
        super.setQuickRecordIconRes(i);
    }

    public void setQuickShootProgressAnimationExpr(boolean z) {
        this.y4 = z;
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setRecordEffectLoadingListener(C1IH3 c1ih3) {
        super.setRecordEffectLoadingListener(c1ih3);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setRecordListener(InterfaceC2384731IGu interfaceC2384731IGu) {
        super.setRecordListener(interfaceC2384731IGu);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setRecordLogicCallbackApi(InterfaceC688550Qss interfaceC688550Qss) {
        super.setRecordLogicCallbackApi(interfaceC688550Qss);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setRecordOnStickerPanel(boolean z) {
        super.setRecordOnStickerPanel(z);
    }

    @Override // X.C0R00
    public void setRecordingTime(long j) {
        this.x4 = j;
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setScaleGestureDetector(ScaleGestureDetector scaleGestureDetector) {
        super.setScaleGestureDetector(scaleGestureDetector);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setShortVideoContext(ShortVideoContext shortVideoContext) {
        super.setShortVideoContext(shortVideoContext);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public /* bridge */ /* synthetic */ void setShotScreenNewMode(boolean z) {
        super.setShotScreenNewMode(z);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onLongClickListener = new C0E4I(this, onLongClickListener);
        }
        super.setOnLongClickListener(onLongClickListener);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIJ(Canvas canvas) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = this.f5035t;
        if (i == 2 || i == 11) {
            LJJJI();
            LJJJJLL();
        }
        if (this.f5035t == 2 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(3);
        }
        if (this.f5035t == 9 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(10);
            invalidate();
        }
        if (this.f5035t == 11 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(3);
            invalidate();
        }
        int i2 = this.f5035t;
        if ((i2 == 4 || i2 == 12) && jUptimeMillis - this.Q > 300) {
            LJIJ();
            LJJJJZ();
            LJJIIZ(1);
            invalidate();
        }
        LJJIJIIJI(canvas);
        if (this.f5035t != 1) {
            invalidate();
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(this, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(this, onClickListener);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIJIL(Canvas canvas) {
        canvas.save();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f5035t == 2) {
            LJJJI();
            LJJJJLL();
        }
        if (this.f5035t == 2 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(3);
            LJJIIJZLJL(0);
        }
        if (this.f5035t == 9 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(10);
            LJJIIJZLJL(0);
            this.L0 = false;
            invalidate();
        }
        if (this.f5035t == 11) {
            LJJJI();
            if (jUptimeMillis - this.Q > 300) {
                LJJIIZ(3);
                LJJIIJZLJL(0);
                invalidate();
            }
        }
        int i = this.f5035t;
        if (i == 4 || i == 12) {
            if (jUptimeMillis - this.Q > 300) {
                if (!LJIJJ()) {
                    LJIJ();
                    LJJJJZ();
                }
                LJJIIZ(1);
                LJJIIJZLJL(0);
                this.L0 = false;
                this.f5034O = 0.0f;
                this.P = 0.0f;
                invalidate();
            } else {
                this.f5034O = (1.0f - (((jUptimeMillis - r2) * 1.0f) / 300.0f)) * this.f5034O;
                this.P = (1.0f - (((jUptimeMillis - r2) * 1.0f) / 300.0f)) * this.P;
            }
        }
        if (this.f5035t == 3) {
            int i2 = this.x;
            if (i2 == 0) {
                if (jUptimeMillis - this.b1 > AbstractViewOnTouchListenerC2384681IGp.w4 && !this.L0) {
                    LJJIIJZLJL(2);
                }
            } else if (i2 == 2 && jUptimeMillis - this.R > 200) {
                LJJIIJZLJL(1);
                this.s4.LIZ(2);
            }
        }
        LJJIJIIJIL(this.x, canvas);
        canvas.restore();
        if (!this.y4 && jUptimeMillis - this.b1 > AbstractViewOnTouchListenerC2384681IGp.w4 && this.x != 2 && (getCurrentVolumeKeyAction() & 4) <= 0 && this.f5035t != 3) {
            int i3 = this.f5035t;
            if (i3 != 1 && i3 != 3 && i3 != 10) {
                invalidate();
                return;
            }
            return;
        }
        if (this.f5035t == 1) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0361  */
    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.AbstractC706800RhD, X.C0R00, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2384691IGq.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public AbstractC2384691IGq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC2384691IGq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040318, R.attr.__res_0x7f040319, R.attr.__res_0x7f040d14});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -2);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -2);
        typedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelSize2 > 0 && dimensionPixelSize3 > 0) {
            this.g2 = dimensionPixelSize2 * 1.0f;
            this.b2 = dimensionPixelSize * 1.0f;
            this.V1 = dimensionPixelSize3 * 1.0f;
        }
        super.LJJJIL(context);
    }
}
