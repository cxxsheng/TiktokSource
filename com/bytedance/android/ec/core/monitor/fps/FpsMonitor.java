package com.bytedance.android.ec.core.monitor.fps;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes53.dex */
public interface FpsMonitor {
    void start();

    void startRecyclerView(RecyclerView recyclerView);

    void stop();
}
