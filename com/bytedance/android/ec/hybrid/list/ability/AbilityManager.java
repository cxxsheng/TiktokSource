package com.bytedance.android.ec.hybrid.list.ability;

/* loaded from: classes7.dex */
public interface AbilityManager {
    <T> T getAbility(Class<T> cls);

    <T> void register(Class<T> cls, T t2);
}
