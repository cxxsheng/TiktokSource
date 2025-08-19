package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.util;

import X.AbstractC661840Pqt;
import Y.AUListenerS126S1100000_15;
import Y.AUListenerS22S0100100_15;
import android.animation.ValueAnimator;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class LiveKtvMidiRenderElementFpsAnimator extends ValueAnimator {
    public long a;
    public ArrayList<ValueAnimator.AnimatorUpdateListener> b;
    public final AUListenerS22S0100100_15 c = new AUListenerS22S0100100_15(this, 1);

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        super.removeAllUpdateListeners();
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.b = null;
    }

    public LiveKtvMidiRenderElementFpsAnimator() {
        this.a = 1L;
        if (((Integer) ResCacheOpt.LIZIZ(LiveInfraSettingKeys.LIVE_ANIMATOR_DEGRADE_FPS_OPT)).intValue() > 0) {
            this.a = ((Integer) ResCacheOpt.LIZIZ(r1)).intValue();
        }
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (this.b == null) {
            this.b = new ArrayList<>();
            super.addUpdateListener(this.c);
        }
        this.b.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorUpdateListener);
        if (this.b.size() == 0) {
            super.removeUpdateListener(this.c);
            this.b = null;
        }
    }

    public static LiveKtvMidiRenderElementFpsAnimator LIZ(AbstractC661840Pqt abstractC661840Pqt, String str, float... fArr) {
        LiveKtvMidiRenderElementFpsAnimator liveKtvMidiRenderElementFpsAnimator = new LiveKtvMidiRenderElementFpsAnimator();
        liveKtvMidiRenderElementFpsAnimator.setFloatValues(fArr);
        liveKtvMidiRenderElementFpsAnimator.addUpdateListener(new AUListenerS126S1100000_15(abstractC661840Pqt, str, 0));
        return liveKtvMidiRenderElementFpsAnimator;
    }
}
