package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0Vup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC817160Vup extends FrameLayout implements IColorChangeListener {
    public int mColorMode;
    public DmtTextView mTitleView;

    public boolean com_bytedance_ies_dmt_ui_titlebar_AbstractTitleBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public abstract void onColorModeChange(int i);

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_dmt_ui_titlebar_AbstractTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void setDividerLineBackground(int i);

    public abstract void showDividerLine(boolean z);

    public int getColorMode() {
        return this.mColorMode;
    }

    public DmtTextView getTitleView() {
        return this.mTitleView;
    }

    public AbstractC817160Vup(Context context) {
        super(context);
    }

    public void setColorMode(int i) {
        if (this.mColorMode != i) {
            this.mColorMode = i;
            onColorModeChange(i);
        }
        this.mColorMode = i;
    }

    public void setTitle(CharSequence charSequence) {
        DmtTextView dmtTextView = this.mTitleView;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setText(charSequence);
    }

    public void setTitleColor(int i) {
        DmtTextView dmtTextView = this.mTitleView;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setTextColor(i);
    }

    public void setTitleSize(float f) {
        DmtTextView dmtTextView = this.mTitleView;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setTextSize(f);
    }

    public void setTitle(int i) {
        DmtTextView dmtTextView = this.mTitleView;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setText(i);
    }

    public AbstractC817160Vup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setTitleSize(int i, float f) {
        DmtTextView dmtTextView = this.mTitleView;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setTextSize(i, f);
    }

    public static boolean com_bytedance_ies_dmt_ui_titlebar_AbstractTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbstractC817160Vup abstractC817160Vup, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC817160Vup.com_bytedance_ies_dmt_ui_titlebar_AbstractTitleBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC817160Vup);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.tit.AbstractTitleBar", "com_bytedance_ies_dmt_ui_titlebar_AbstractTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC817160Vup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
