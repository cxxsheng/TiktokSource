package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.1AKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2181831AKk extends FrameLayout implements InterfaceC2181971AKy {
    public boolean a;

    @Override // X.InterfaceC2181971AKy
    public abstract /* synthetic */ int getCurrentRotate();

    @Override // X.InterfaceC2181971AKy
    public abstract /* synthetic */ float getCurrentSpeed();

    public abstract /* synthetic */ int getEditState();

    public abstract View getEndSlide();

    public abstract /* synthetic */ long getLeftSeekingValue();

    @Override // X.InterfaceC2181971AKy
    public abstract /* synthetic */ long getMaxCutDuration();

    public abstract /* synthetic */ long getMultiPlayingPosition();

    public abstract /* synthetic */ long getMultiSeekTime();

    @Override // X.InterfaceC2181971AKy
    public abstract /* synthetic */ Pair<Long, Long> getPlayBoundary();

    public abstract /* synthetic */ long getPlayingPosition();

    public abstract /* synthetic */ long getRightSeekingValue();

    @Override // X.InterfaceC2181971AKy
    public abstract /* synthetic */ float getSelectedTime();

    public abstract /* synthetic */ long getSinglePlayingPosition();

    public abstract /* synthetic */ long getSingleSeekTime();

    public abstract /* synthetic */ Pair<Float, Float> getSlideX();

    public abstract View getStartSlide();

    public abstract /* synthetic */ void setCanEdit(boolean z);

    public abstract /* synthetic */ void setCurrentRotate(int i);

    public abstract /* synthetic */ void setDefaultMode(boolean z);

    public void setEditViewHeight(boolean z) {
    }

    public abstract /* synthetic */ void setExtractFramesInRoughMode(boolean z);

    public abstract /* synthetic */ void setLoadThumbnailDirectly(boolean z);

    public abstract /* synthetic */ void setMaxVideoLength(long j);

    public abstract /* synthetic */ void setMinVideoLength(long j);

    public abstract /* synthetic */ void setMultiEditEnableForStickPointMode(boolean z);

    public abstract /* synthetic */ void setUseCustomMaxVideoLengthDirectly(boolean z);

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoedit.AbstractVideoEditView", "com_ss_android_ugc_aweme_shortvideo_cut_videoedit_AbstractVideoEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC2181831AKk(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractC2181831AKk(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
