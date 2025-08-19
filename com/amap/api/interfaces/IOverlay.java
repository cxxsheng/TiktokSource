package com.amap.api.interfaces;

/* loaded from: classes41.dex */
public interface IOverlay {
    void destroy();

    boolean equalsRemote(IOverlay iOverlay);

    String getId();

    float getZIndex();

    int hashCodeRemote();

    boolean isVisible();

    void remove();

    void setVisible(boolean z);

    void setZIndex(float f);
}
