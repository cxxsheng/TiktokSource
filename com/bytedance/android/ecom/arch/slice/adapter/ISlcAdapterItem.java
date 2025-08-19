package com.bytedance.android.ecom.arch.slice.adapter;

/* loaded from: classes53.dex */
public interface ISlcAdapterItem {
    boolean areContentsTheSame(ISlcAdapterItem iSlcAdapterItem);

    boolean areItemsTheSame(ISlcAdapterItem iSlcAdapterItem);

    long getItemKey();

    <T> T getTag(Class<T> cls, String str);

    void setItemKey(long j);

    void setTag(String str, Object obj);

    void willReplace(ISlcAdapterItem iSlcAdapterItem);
}
