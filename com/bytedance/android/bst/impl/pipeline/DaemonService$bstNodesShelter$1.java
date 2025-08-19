package com.bytedance.android.bst.impl.pipeline;

import android.view.View;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class DaemonService$bstNodesShelter$1 extends LinkedHashMap<WeakReference<View>, BSTNode> {
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<WeakReference<View>, BSTNode>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<WeakReference<View>> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<BSTNode> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(WeakReference weakReference) {
        return super.containsKey((Object) weakReference);
    }

    public /* bridge */ boolean containsValue(BSTNode bSTNode) {
        return super.containsValue((Object) bSTNode);
    }

    public /* bridge */ BSTNode get(WeakReference weakReference) {
        return (BSTNode) super.get((Object) weakReference);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof WeakReference) {
            return containsKey((WeakReference) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof BSTNode) {
            return containsValue((BSTNode) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ BSTNode get(Object obj) {
        if (obj instanceof WeakReference) {
            return get((WeakReference) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ BSTNode remove(Object obj) {
        if (obj instanceof WeakReference) {
            return remove((WeakReference) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<WeakReference<View>, BSTNode> entry) {
        if (size() >= 100) {
            return true;
        }
        return false;
    }

    public /* bridge */ BSTNode remove(WeakReference weakReference) {
        return (BSTNode) super.remove((Object) weakReference);
    }

    public /* bridge */ BSTNode getOrDefault(WeakReference weakReference, BSTNode bSTNode) {
        return (BSTNode) super.getOrDefault((Object) weakReference, (WeakReference) bSTNode);
    }

    public /* bridge */ boolean remove(WeakReference weakReference, BSTNode bSTNode) {
        return super.remove((Object) weakReference, (Object) bSTNode);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (obj instanceof WeakReference) {
            return getOrDefault((WeakReference) obj, (BSTNode) obj2);
        }
        return obj2;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof WeakReference) && (obj2 instanceof BSTNode)) {
            return remove((WeakReference) obj, (BSTNode) obj2);
        }
        return false;
    }
}
