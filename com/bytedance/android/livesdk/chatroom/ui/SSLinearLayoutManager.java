package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;

/* loaded from: classes27.dex */
public class SSLinearLayoutManager extends LinearLayoutManager {
    public SSLinearLayoutManager(Context context) {
        super(context);
    }

    public SSLinearLayoutManager(Context context, int i) {
        super(context, i, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssl", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "SSLinearLayoutManager onLayoutChildren error");
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (Exception e) {
            int i2 = 0;
            try {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssl", "com_bytedance_android_livesdk_chatroom_ui_SSLinearLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                ALogService.LIZJ("SSLinearLayoutManager", e);
                i2 = 0;
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.ssl", "com_bytedance_android_livesdk_chatroom_ui_SSLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                return i2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (Exception e) {
            int i2 = 0;
            try {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ssl", "com_bytedance_android_livesdk_chatroom_ui_SSLinearLayoutManager__scrollVerticallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                ALogService.LIZJ("SSLinearLayoutManager", e);
                i2 = 0;
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.ssl", "com_bytedance_android_livesdk_chatroom_ui_SSLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                return i2;
            }
        }
    }

    public SSLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
