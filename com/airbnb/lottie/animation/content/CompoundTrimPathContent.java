package com.airbnb.lottie.animation.content;

import X.C2367371Hf2;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class CompoundTrimPathContent {
    public List<TrimPathContent> contents = new ArrayList();

    public void addTrimPath(TrimPathContent trimPathContent) {
        this.contents.add(trimPathContent);
    }

    public void apply(Path path) {
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            C2367371Hf2.LIZIZ(path, this.contents.get(size));
        }
    }
}
