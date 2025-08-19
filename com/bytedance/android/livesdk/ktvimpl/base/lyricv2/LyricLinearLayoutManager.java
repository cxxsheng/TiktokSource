package com.bytedance.android.livesdk.ktvimpl.base.lyricv2;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public final class LyricLinearLayoutManager extends LinearLayoutManager {
    public LyricLinearLayoutManager(Context context) {
        super(context, 1, false);
        canScrollVertically();
    }
}
