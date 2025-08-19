package com.bytedance.android.ecom.arch.slice.render.cache;

/* loaded from: classes53.dex */
public abstract class BaseSlcPoolCreator implements ISlcPoolCreator {
    @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
    public boolean canPreCreate() {
        return false;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
    public int poolSize() {
        return 10;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
    public float threshold() {
        return 0.2f;
    }

    static {
        new Object() { // from class: X.0CQI
        };
    }
}
