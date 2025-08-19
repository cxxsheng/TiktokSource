package com.bytedance.android.live.core.arch.mvvm;

import io.reactivex.Observable;

/* loaded from: classes34.dex */
public abstract class Property<T> extends Observable<T> {
    public abstract T getValue();
}
