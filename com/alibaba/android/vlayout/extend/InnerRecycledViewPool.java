package com.alibaba.android.vlayout.extend;

import android.util.SparseIntArray;
import android.view.KeyEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class InnerRecycledViewPool extends RecyclerView.RecycledViewPool {
    public static int DEFAULT_MAX_SIZE = 20;
    public RecyclerView.RecycledViewPool mInnerPool;
    public SparseIntArray mMaxScrap;
    public SparseIntArray mScrapLength;

    public InnerRecycledViewPool() {
        this(new RecyclerView.RecycledViewPool());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public int size() {
        int size = this.mScrapLength.size();
        int iValueAt = 0;
        for (int i = 0; i < size; i++) {
            iValueAt += this.mScrapLength.valueAt(i);
        }
        return iValueAt;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public void clear() throws IOException {
        int size = this.mScrapLength.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.mScrapLength.keyAt(i);
            RecyclerView.ViewHolder recycledView = this.mInnerPool.getRecycledView(iKeyAt);
            while (recycledView != null) {
                destroyViewHolder(recycledView);
                recycledView = this.mInnerPool.getRecycledView(iKeyAt);
            }
        }
        this.mScrapLength.clear();
        super.clear();
    }

    public void setDefaultMaxSize(int i) {
        DEFAULT_MAX_SIZE = i;
    }

    public InnerRecycledViewPool(RecyclerView.RecycledViewPool recycledViewPool) {
        this.mScrapLength = new SparseIntArray();
        this.mMaxScrap = new SparseIntArray();
        this.mInnerPool = recycledViewPool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void destroyViewHolder(RecyclerView.ViewHolder viewHolder) throws IOException {
        KeyEvent.Callback callback = viewHolder.itemView;
        if (callback instanceof Closeable) {
            try {
                ((Closeable) callback).close();
            } catch (Exception unused) {
            }
        }
        if (viewHolder instanceof Closeable) {
            try {
                ((Closeable) viewHolder).close();
            } catch (Exception unused2) {
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public RecyclerView.ViewHolder getRecycledView(int i) {
        int i2;
        RecyclerView.ViewHolder recycledView = this.mInnerPool.getRecycledView(i);
        if (recycledView != null && this.mScrapLength.indexOfKey(i) >= 0 && (i2 = this.mScrapLength.get(i)) > 0) {
            this.mScrapLength.put(i, i2 - 1);
        }
        return recycledView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public void putRecycledView(RecyclerView.ViewHolder viewHolder) throws IOException {
        int i;
        int itemViewType = viewHolder.getItemViewType();
        if (this.mMaxScrap.indexOfKey(itemViewType) < 0) {
            this.mMaxScrap.put(itemViewType, DEFAULT_MAX_SIZE);
            setMaxRecycledViews(itemViewType, DEFAULT_MAX_SIZE);
        }
        if (this.mScrapLength.indexOfKey(itemViewType) >= 0) {
            i = this.mScrapLength.get(itemViewType);
        } else {
            i = 0;
        }
        if (this.mMaxScrap.get(itemViewType) > i) {
            this.mInnerPool.putRecycledView(viewHolder);
            this.mScrapLength.put(itemViewType, i + 1);
        } else {
            destroyViewHolder(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public void setMaxRecycledViews(int i, int i2) throws IOException {
        RecyclerView.ViewHolder recycledView = this.mInnerPool.getRecycledView(i);
        while (recycledView != null) {
            destroyViewHolder(recycledView);
            recycledView = this.mInnerPool.getRecycledView(i);
        }
        this.mMaxScrap.put(i, i2);
        this.mScrapLength.put(i, 0);
        this.mInnerPool.setMaxRecycledViews(i, i2);
    }
}
