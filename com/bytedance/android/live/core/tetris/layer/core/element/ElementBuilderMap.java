package com.bytedance.android.live.core.tetris.layer.core.element;

import X.AbstractC1622206Gr;
import X.InterfaceC16002068f;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes34.dex */
public final class ElementBuilderMap extends HashMap<Class<? extends InterfaceC16002068f>, AbstractC1622206Gr<? extends InterfaceC16002068f>> {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Class<? extends InterfaceC16002068f>, AbstractC1622206Gr<? extends InterfaceC16002068f>>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<Class<? extends InterfaceC16002068f>, AbstractC1622206Gr<? extends InterfaceC16002068f>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Class<? extends InterfaceC16002068f>> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<AbstractC1622206Gr<? extends InterfaceC16002068f>> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Class<? extends InterfaceC16002068f>> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<AbstractC1622206Gr<? extends InterfaceC16002068f>> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(Class<? extends InterfaceC16002068f> cls) {
        return super.containsKey((Object) cls);
    }

    public /* bridge */ boolean containsValue(AbstractC1622206Gr<? extends InterfaceC16002068f> abstractC1622206Gr) {
        return super.containsValue((Object) abstractC1622206Gr);
    }

    public /* bridge */ AbstractC1622206Gr<? extends InterfaceC16002068f> get(Class<? extends InterfaceC16002068f> cls) {
        return (AbstractC1622206Gr) super.get((Object) cls);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Class)) {
            return false;
        }
        return containsKey((Class<? extends InterfaceC16002068f>) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof AbstractC1622206Gr)) {
            return false;
        }
        return containsValue((AbstractC1622206Gr<? extends InterfaceC16002068f>) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ AbstractC1622206Gr<? extends InterfaceC16002068f> get(Object obj) {
        if (!(obj instanceof Class)) {
            return null;
        }
        return get((Class<? extends InterfaceC16002068f>) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof Class)) {
            return null;
        }
        return remove((Class<? extends InterfaceC16002068f>) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof Class)) {
            return null;
        }
        return get((Class<? extends InterfaceC16002068f>) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ AbstractC1622206Gr<? extends InterfaceC16002068f> remove(Object obj) {
        if (!(obj instanceof Class)) {
            return null;
        }
        return remove((Class<? extends InterfaceC16002068f>) obj);
    }

    public /* bridge */ AbstractC1622206Gr<? extends InterfaceC16002068f> remove(Class<? extends InterfaceC16002068f> cls) {
        return (AbstractC1622206Gr) super.remove((Object) cls);
    }

    public /* bridge */ AbstractC1622206Gr<? extends InterfaceC16002068f> getOrDefault(Class<? extends InterfaceC16002068f> cls, AbstractC1622206Gr<? extends InterfaceC16002068f> abstractC1622206Gr) {
        return (AbstractC1622206Gr) super.getOrDefault((Object) cls, (Class<? extends InterfaceC16002068f>) abstractC1622206Gr);
    }

    public /* bridge */ boolean remove(Class<? extends InterfaceC16002068f> cls, AbstractC1622206Gr<? extends InterfaceC16002068f> abstractC1622206Gr) {
        return super.remove((Object) cls, (Object) abstractC1622206Gr);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Class)) {
            return obj2;
        }
        return getOrDefault((Class<? extends InterfaceC16002068f>) obj, (AbstractC1622206Gr<? extends InterfaceC16002068f>) obj2);
    }

    public final /* bridge */ AbstractC1622206Gr getOrDefault(Object obj, AbstractC1622206Gr abstractC1622206Gr) {
        if (!(obj instanceof Class)) {
            return abstractC1622206Gr;
        }
        return getOrDefault((Class<? extends InterfaceC16002068f>) obj, (AbstractC1622206Gr<? extends InterfaceC16002068f>) abstractC1622206Gr);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof Class) || !(obj2 instanceof AbstractC1622206Gr)) {
            return false;
        }
        return remove((Class<? extends InterfaceC16002068f>) obj, (AbstractC1622206Gr<? extends InterfaceC16002068f>) obj2);
    }
}
