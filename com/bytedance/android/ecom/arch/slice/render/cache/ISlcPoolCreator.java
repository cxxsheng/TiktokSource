package com.bytedance.android.ecom.arch.slice.render.cache;

/* loaded from: classes53.dex */
public interface ISlcPoolCreator {
    boolean canPreCreate();

    String getElementType();

    int poolSize();

    float threshold();
}
