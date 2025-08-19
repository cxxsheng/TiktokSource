package com.bytedance.android.btm.api.cache;

/* loaded from: classes47.dex */
public interface ISavable<T> {
    T parse(String str);

    String save();
}
