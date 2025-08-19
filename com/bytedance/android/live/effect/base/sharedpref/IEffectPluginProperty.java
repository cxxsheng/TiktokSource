package com.bytedance.android.live.effect.base.sharedpref;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;

/* loaded from: classes52.dex */
public interface IEffectPluginProperty<T> {
    T getValue();

    T getValue(LiveEffectContextFactoryType liveEffectContextFactoryType);

    void setValue(LiveEffectContextFactoryType liveEffectContextFactoryType, T t2);

    void setValue(T t2);
}
