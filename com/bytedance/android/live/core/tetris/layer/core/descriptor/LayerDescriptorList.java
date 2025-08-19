package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import java.util.ArrayList;

/* loaded from: classes34.dex */
public final class LayerDescriptorList extends ArrayList<LayerDescriptor<? extends LayerContext>> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(LayerDescriptor<? extends LayerContext> layerDescriptor) {
        return super.contains((Object) layerDescriptor);
    }

    public /* bridge */ int indexOf(LayerDescriptor<? extends LayerContext> layerDescriptor) {
        return super.indexOf((Object) layerDescriptor);
    }

    public /* bridge */ int lastIndexOf(LayerDescriptor<? extends LayerContext> layerDescriptor) {
        return super.lastIndexOf((Object) layerDescriptor);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ LayerDescriptor<? extends LayerContext> remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ LayerDescriptor<? extends LayerContext> removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof LayerDescriptor)) {
            return false;
        }
        return contains((LayerDescriptor<? extends LayerContext>) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof LayerDescriptor)) {
            return -1;
        }
        return indexOf((LayerDescriptor<? extends LayerContext>) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof LayerDescriptor)) {
            return -1;
        }
        return lastIndexOf((LayerDescriptor<? extends LayerContext>) obj);
    }

    public /* bridge */ boolean remove(LayerDescriptor<? extends LayerContext> layerDescriptor) {
        return super.remove((Object) layerDescriptor);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof LayerDescriptor)) {
            return false;
        }
        return remove((LayerDescriptor<? extends LayerContext>) obj);
    }
}
