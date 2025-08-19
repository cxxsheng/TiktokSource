package com.bytedance.android.live.platformplayer;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes16.dex */
public interface IPlayerWidgetContainerFragment {
    Activity getActivity();

    Bundle getArguments();

    View getView();

    boolean isHide();

    boolean isResumed();

    boolean isUserVisible();

    boolean parentIsPreview();
}
