package com.bytedance.android.livehostapi.business.castscreen.interfaces;

import android.view.View;

/* loaded from: classes50.dex */
public interface ILiveCastLoadingView {
    View getView();

    boolean isAnimating();

    void startAnimation();

    void stopAnimation();
}
