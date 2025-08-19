package com.bytedance.android.ec.adapter.api.drawer;

import androidx.fragment.app.Fragment;

/* loaded from: classes50.dex */
public interface ILiveDrawerCommonFragment {
    Fragment getFragment();

    void refresh();

    long tabId();

    void tabOnClick();
}
