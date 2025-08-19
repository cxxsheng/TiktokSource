package com.bytedance.android.live.revlink.impl.pk.utils;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes52.dex */
public final class FixedForAppBarLayoutManager extends LinearLayoutManager {
    /* JADX WARN: Code restructure failed: missing block: B:24:0x000a, code lost:
    
        if (r6 != (-1)) goto L28;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int findLastCompletelyVisibleItemPosition() {
        /*
            r9 = this;
            int r6 = r9.getChildCount()
            r0 = 1
            int r6 = r6 - r0
            r5 = -1
            if (r5 <= r6) goto L59
            r8 = 1
        La:
            android.view.View r4 = r9.getChildAt(r6)
            r0 = 2
            int[] r7 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r4, r7)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r4.getGlobalVisibleRect(r0)
            int r1 = r0.bottom
            int r0 = r0.top
            int r1 = r1 - r0
            int r0 = r4.getHeight()
            r2 = 0
            if (r1 != r0) goto L57
            r1 = 1
        L29:
            android.view.ViewParent r0 = r4.getParent()
            android.view.View r0 = (android.view.View) r0
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r0.getGlobalVisibleRect(r3)
            int r0 = r9.getOrientation()
            if (r0 != 0) goto L51
            r2 = r7[r2]
            int r1 = r4.getWidth()
            int r1 = r1 + r2
            int r0 = r3.left
            if (r2 < r0) goto L5b
            int r0 = r3.right
            if (r1 > r0) goto L5b
        L4c:
            int r5 = r9.getPosition(r4)
        L50:
            return r5
        L51:
            r4.getHeight()
            if (r1 == 0) goto L5b
            goto L4c
        L57:
            r1 = 0
            goto L29
        L59:
            r8 = -1
            goto L5c
        L5b:
            int r6 = r6 + r8
        L5c:
            if (r6 == r5) goto L50
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.utils.FixedForAppBarLayoutManager.findLastCompletelyVisibleItemPosition():int");
    }

    public FixedForAppBarLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ut.fix2", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (Exception e) {
            int i2 = 0;
            try {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ut.fix2", "com_bytedance_android_live_revlink_impl_pk_utils_FixedForAppBarLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                i2 = 0;
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.ut.fix2", "com_bytedance_android_live_revlink_impl_pk_utils_FixedForAppBarLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ut.fix2", "com_bytedance_android_live_revlink_impl_pk_utils_FixedForAppBarLayoutManager__scrollVerticallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                i2 = 0;
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.ut.fix2", "com_bytedance_android_live_revlink_impl_pk_utils_FixedForAppBarLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                return i2;
            }
        }
    }
}
