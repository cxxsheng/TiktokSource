package com.alibaba.android.vlayout.graduallyrender;

import android.view.View;

/* loaded from: classes46.dex */
public interface GraduallyRenderComponent {
    void bind();

    GraduallyRenderRecorder getGraduallyRenderRecorder();

    View getView();

    View tryGetView();

    int visibility();
}
