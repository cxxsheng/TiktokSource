package com.airbnb.lottie.animation.content;

import X.InterfaceC2366191Hd8;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* loaded from: classes49.dex */
public interface KeyPathElementContent extends InterfaceC2366191Hd8, Content {
    @Override // X.InterfaceC2366191Hd8
    /* synthetic */ <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback);

    @Override // X.InterfaceC2366191Hd8
    /* synthetic */ void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2);
}
