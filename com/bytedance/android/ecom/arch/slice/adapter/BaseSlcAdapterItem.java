package com.bytedance.android.ecom.arch.slice.adapter;

import X.C326570CkO;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes53.dex */
public class BaseSlcAdapterItem implements ISlcAdapterItem, Cloneable {
    public transient long a;
    public ConcurrentHashMap<String, Object> tags;

    public BaseSlcAdapterItem() {
        this(0L, 1, null);
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public boolean areContentsTheSame(ISlcAdapterItem iSlcAdapterItem) {
        return this == iSlcAdapterItem;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public long getItemKey() {
        return this.a;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BaseSlcAdapterItem m265clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        if (objClone != null) {
            BaseSlcAdapterItem baseSlcAdapterItem = (BaseSlcAdapterItem) objClone;
            baseSlcAdapterItem.tags = new ConcurrentHashMap<>(this.tags);
            return baseSlcAdapterItem;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem");
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public void setItemKey(long j) {
        this.a = j;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public void willReplace(ISlcAdapterItem iSlcAdapterItem) {
        setItemKey(iSlcAdapterItem.getItemKey());
    }

    public BaseSlcAdapterItem(long j) {
        this.a = j;
        this.tags = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public boolean areItemsTheSame(ISlcAdapterItem iSlcAdapterItem) {
        if (getItemKey() == iSlcAdapterItem.getItemKey()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public void setTag(String str, Object obj) {
        if (obj != null) {
            this.tags.put(str, obj);
        } else {
            this.tags.remove(str);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public <T> T getTag(Class<T> cls, String str) {
        if (cls.isInstance(this.tags.get(str))) {
            T t2 = (T) this.tags.get(str);
            if (t2 instanceof Object) {
                return t2;
            }
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseSlcAdapterItem(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            C326570CkO.LIZIZ.getClass();
            j = C326570CkO.LIZ.addAndGet(1L);
        }
        this(j);
    }
}
