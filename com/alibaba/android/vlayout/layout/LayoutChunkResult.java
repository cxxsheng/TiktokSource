package com.alibaba.android.vlayout.layout;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class LayoutChunkResult {
    public int mConsumed;
    public boolean mFinished;
    public boolean mFocusable;
    public boolean mIgnoreConsumed;

    public void resetInternal() {
        this.mConsumed = 0;
        this.mFinished = false;
        this.mIgnoreConsumed = false;
        this.mFocusable = false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutChunkResult{mConsumed=");
        sb.append(this.mConsumed);
        sb.append(", mFinished=");
        sb.append(this.mFinished);
        sb.append(", mIgnoreConsumed=");
        sb.append(this.mIgnoreConsumed);
        sb.append(", mFocusable=");
        sb.append(this.mFocusable);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
