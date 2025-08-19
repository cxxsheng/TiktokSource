package com.bytedance.android.livesdk.feed.drawerfeed.utils;

import X.C292160BQl;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes52.dex */
public final class WrapperLinearLayoutManager extends LinearLayoutManager {
    public WrapperLinearLayoutManager(Context context) {
        super(context, 0, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.f.dra5.ut.wra3", "olaychi", "java/lang/Throwable", ProfileManager.VERSION);
            C292160BQl.LIZ("onLayoutChildren", th);
        }
    }
}
