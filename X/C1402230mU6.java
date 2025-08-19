package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import defpackage.v2;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402230mU6 extends FrameLayout implements InterfaceC2244631CmY {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    @Override // X.InterfaceC2244631CmY
    public final void LIZ() {
    }

    public final ImageView getIvFrame() {
        throw null;
    }

    public final View getVFakeFrame() {
        throw null;
    }

    public final RoundedFrameLayout getVFrame() {
        throw null;
    }

    private final int getCameraBottom() {
        return getVFakeFrame().getBottom();
    }

    private final int getCameraTop() {
        return getVFakeFrame().getTop();
    }

    public Context getBackendContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    private final InterfaceC1404360mXX getMomentComponentService() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null) {
            return iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService();
        }
        return null;
    }

    @Override // X.InterfaceC2244631CmY
    public final void reset() {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getVFrame().getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.gravity = 49;
            layoutParams.topMargin = 0;
        }
        getVFrame().requestLayout();
        if (this.a) {
            getVFrame().setRadius(1);
        }
        this.a = false;
    }

    @Override // X.InterfaceC2244631CmY
    public final void LIZJ() {
        String strLJ;
        InterfaceC1404360mXX momentComponentService = getMomentComponentService();
        if (momentComponentService != null && (strLJ = momentComponentService.LJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pull, refreshFrameImage, path=");
            sb.append(strLJ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (strLJ.length() > 0 && C0HQ8.LJIILL(strLJ)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(strLJ));
                lightenImageRequestBuilderLoad.intoImageView(getIvFrame());
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.display();
            }
        }
    }

    public final void setRound(boolean z) {
        this.a = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.oth.msgpull.MomentPullOpenBannerView", "com_ss_android_ugc_aweme_closefriends_other_msgpull_MomentPullOpenBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2244631CmY
    public final void LIZIZ(int i) {
        int cameraTop;
        FrameLayout.LayoutParams layoutParams;
        if (getHeight() > 0 && getVFrame().getHeight() > 0 && getVFakeFrame().getHeight() > 0) {
            int iAbs = Math.abs(i);
            boolean z = false;
            if (iAbs > getCameraBottom()) {
                cameraTop = getCameraTop();
            } else if (iAbs > 0) {
                cameraTop = iAbs;
            } else {
                cameraTop = 0;
            }
            if (C1214150hak.LIZLLL(getVFrame()) != cameraTop) {
                ViewGroup.LayoutParams layoutParams2 = getVFrame().getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.topMargin = cameraTop;
                }
                getVFrame().requestLayout();
            }
            if (iAbs > 0) {
                z = true;
            }
            if (z != this.a) {
                if (z) {
                    CloseUtils.LJIIIIZZ(getVFrame());
                } else {
                    getVFrame().setRadius(1);
                }
            }
            this.a = z;
        }
    }
}
