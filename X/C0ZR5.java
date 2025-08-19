package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import defpackage.v2;
import java.lang.reflect.Method;

/* renamed from: X.0ZR5, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZR5 extends SurfaceView implements InterfaceC1670780tTF {
    public static Method b;
    public C908100Zd7 a;

    public final /* synthetic */ void LIZJ(String str, String str2, ViewGroup.LayoutParams layoutParams) {
        C0ZR6.LIZ(this, str, str2, layoutParams);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Kd() {
        C0ZR6.LIZ(this, "reqLy", "VideoScaling", getLayoutParams());
        requestLayout();
    }

    public final void LIZLLL() throws NoSuchMethodException, SecurityException {
        if (PlayerSettingCenter.isFixWindowCropBlackBackground() && getWidth() >= 0 && getHeight() >= 0) {
            setWindowCrop(new Rect(0, 0, getWidth(), getHeight()));
        } else {
            setWindowCrop(new Rect());
        }
    }

    @Override // X.InterfaceC1670780tTF
    public C908100Zd7 getLogger() {
        if (this.a == null && getHolder() != null && getHolder().getSurface() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getHolder().getSurface());
            sb.append("");
            this.a = new C908100Zd7(StringBuilderCache.release(sb));
        }
        return this.a;
    }

    public final void LIZ() throws NoSuchMethodException, SecurityException {
        Object parent = getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            if (getWidth() > 0 && getHeight() > 0) {
                int width = (getWidth() - view.getWidth()) / 2;
                int i = 0;
                if (width < 0) {
                    width = 0;
                }
                int height = (getHeight() - view.getHeight()) / 2;
                if (height >= 0) {
                    i = height;
                }
                setWindowCrop(new Rect(width, i, getWidth() - width, getHeight() - i));
            }
        }
    }

    public final void LIZIZ() {
        Object parent = getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            if (getWidth() == view.getWidth() && getHeight() > view.getHeight()) {
                int iAbs = Math.abs(getTop());
                setWindowCrop(new Rect(0, iAbs, getWidth(), view.getHeight() + iAbs));
            }
            if (getHeight() == view.getHeight() && getWidth() > view.getWidth()) {
                int iAbs2 = Math.abs(getLeft());
                setWindowCrop(new Rect(iAbs2, 0, view.getWidth() + iAbs2, getHeight()));
            }
        }
    }

    public C0ZR5(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Od(layoutParams, "UNKNOWN");
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        Md(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        Ld(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        Qd(f, "UNKNOWN");
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        Rd(f, "UNKNOWN");
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setVisibility(int i) {
        Nd(i, "UNKNOWN");
    }

    @Override // android.view.View
    public final void startAnimation(Animation animation) {
        Pd("UNKNOWN", animation);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.dsu", "com_ss_android_ugc_playerkit_videoview_DSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void setWindowCrop(Rect rect) throws NoSuchMethodException, SecurityException {
        if (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze()) {
            setWindowCropNew(rect);
            return;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            SurfaceControl surfaceControl = getSurfaceControl();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Method declaredMethod = SurfaceControl.Transaction.class.getDeclaredMethod("setWindowCrop", SurfaceControl.class, Rect.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, transaction, new Object[]{surfaceControl, rect});
            transaction.apply();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.dsu", "sewicro", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void setWindowCropNew(Rect rect) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        SurfaceControl surfaceControl = getSurfaceControl();
        try {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                if (b == null) {
                    Method declaredMethod = SurfaceControl.Transaction.class.getDeclaredMethod("setWindowCrop", SurfaceControl.class, Rect.class);
                    b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(b, transaction, new Object[]{surfaceControl, rect});
                transaction.apply();
                transaction.close();
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.dsu", "sewicrone", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1670780tTF
    public final void Ld(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("scaleY", str, StringBuilderCache.release(sb));
        }
        super.setScaleY(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Md(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("scaleX", str, StringBuilderCache.release(sb));
        }
        super.setScaleX(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Nd(int i, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("");
            logger.LIZ("visible", str, StringBuilderCache.release(sb));
        }
        super.setVisibility(i);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Pd(String str, Animation animation) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            logger.LIZ("stAnim", str, "");
        }
        super.startAnimation(animation);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Qd(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("transX", str, StringBuilderCache.release(sb));
        }
        super.setTranslationX(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Rd(float f, String str) {
        C908100Zd7 logger = getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append("");
            logger.LIZ("transY", str, StringBuilderCache.release(sb));
        }
        super.setTranslationY(f);
    }

    @Override // X.InterfaceC1670780tTF
    public final void Od(ViewGroup.LayoutParams layoutParams, String str) {
        LIZJ("setLp", str, layoutParams);
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }
}
