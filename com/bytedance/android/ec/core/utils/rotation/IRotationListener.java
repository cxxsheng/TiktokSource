package com.bytedance.android.ec.core.utils.rotation;

import android.view.View;

/* loaded from: classes.dex */
public interface IRotationListener<T> {
    View getRotationLayout(int i);

    void rotate(int i, T t2);
}
