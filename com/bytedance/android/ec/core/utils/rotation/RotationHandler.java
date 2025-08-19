package com.bytedance.android.ec.core.utils.rotation;

import X.C0OVW;
import android.animation.ValueAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class RotationHandler<T> {
    public List<? extends T> LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public ValueAnimator LJ;
    public ValueAnimator LJFF;
    public final TransmitHandler LJI;
    public int LJII;
    public int LJIIIIZZ;

    public abstract ValueAnimator createFadeInAnimation(View view);

    public abstract ValueAnimator createFadeOutAnimation(View view);

    public abstract View getRotationLayout(int i);

    public void onRotationEnd() {
    }

    public abstract void rotate(int i, T t2);

    public boolean rotateFromFirst() {
        return false;
    }

    public final boolean getEnableLoop() {
        return this.LIZLLL;
    }

    public final long getFirstRotationTime() {
        return this.LIZIZ;
    }

    public final List<T> getRotationData() {
        return this.LIZ;
    }

    public final long getRotationTime() {
        return this.LIZJ;
    }

    public void cancel() {
        QmiHandler.removeCallbacksAndMessages2(this.LJI, null);
        ValueAnimator valueAnimator = this.LJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJFF;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    public RotationHandler() {
        this.LIZ = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RotationHandler_<init>_handler");
        this.LJI = transmitHandler;
    }

    public void start() {
        if (this.LIZ.isEmpty()) {
            return;
        }
        if (rotateFromFirst()) {
            this.LJII = -1;
            this.LJIIIIZZ = -1;
            getRotationLayout(0).setVisibility(8);
            getRotationLayout(1).setVisibility(8);
        } else {
            this.LJII = 0;
            this.LJIIIIZZ = 0;
            getRotationLayout(0).setVisibility(0);
            getRotationLayout(1).setVisibility(8);
            rotate(0, this.LIZ.get(0));
        }
        long j = this.LIZIZ;
        this.LJI.postDelayed(new C0OVW(this), j);
    }

    public long getNextRotationTime(int i) {
        return this.LIZJ;
    }

    public final void setEnableLoop(boolean z) {
        this.LIZLLL = z;
    }

    public final void setFirstRotationTime(long j) {
        this.LIZIZ = j;
    }

    public final void setRotationTime(long j) {
        this.LIZJ = j;
    }

    public final void setRotationData(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }

    public int getNextIndex(int i) {
        int i2 = i + 1;
        if (i2 >= this.LIZ.size()) {
            if (this.LIZLLL) {
                return i2 % this.LIZ.size();
            }
            return -1;
        }
        return i2;
    }

    public void resetAnimationState(View layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.setAlpha(1.0f);
        layout.setTranslationX(0.0f);
        layout.setTranslationY(0.0f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RotationHandler(List<? extends T> rotationData, long j, long j2, boolean z) {
        this();
        Intrinsics.checkNotNullParameter(rotationData, "rotationData");
        this.LIZ = rotationData;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z;
    }
}
