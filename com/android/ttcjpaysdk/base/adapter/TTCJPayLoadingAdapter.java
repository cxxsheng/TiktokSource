package com.android.ttcjpaysdk.base.adapter;

import android.content.Context;

/* loaded from: classes52.dex */
public interface TTCJPayLoadingAdapter<T> {
    T initLoadingView(Context context, String str);

    void onHide(T t2);

    void onShow(T t2);

    void textAndBackgroundVisible(T t2, boolean z);
}
