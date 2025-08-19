package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter;

import X.C21223317um;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class GiftGridLayoutManager extends SSGridLayoutManager {
    public final Function4<Integer, RecyclerView.Recycler, RecyclerView.State, Boolean, Unit> a;

    @Override // com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) throws JSONException {
        System.currentTimeMillis();
        super.onLayoutChildren(recycler, state);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftGridLayoutManager(Context context, Function4 scrollVerticalCallback) {
        super(context, 4, 1);
        Intrinsics.checkNotNullParameter(scrollVerticalCallback, "scrollVerticalCallback");
        this.a = scrollVerticalCallback;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIJI(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.GiftGridLayoutManager", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_adapter_GiftGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIJI(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z;
        System.currentTimeMillis();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dy ");
        sb.append(i);
        sb.append(", scroll ");
        sb.append(iScrollVerticallyBy);
        C21223317um.LIZ("yz-debug-SSGridLayoutManager", StringBuilderCache.release(sb));
        Function4<Integer, RecyclerView.Recycler, RecyclerView.State, Boolean, Unit> function4 = this.a;
        Integer numValueOf = Integer.valueOf(i);
        if (i == iScrollVerticallyBy) {
            z = true;
        } else {
            z = false;
        }
        function4.invoke(numValueOf, recycler, state, Boolean.valueOf(z));
        return iScrollVerticallyBy;
    }
}
