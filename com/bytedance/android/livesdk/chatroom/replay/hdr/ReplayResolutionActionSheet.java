package com.bytedance.android.livesdk.chatroom.replay.hdr;

import X.C1735606kB;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayResolutionActionSheet extends ReplayActionSheet {
    public Integer mViewHolderPadding;

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet
    public Integer getMViewHolderPadding() {
        return this.mViewHolderPadding;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet
    public C1735606kB getAdapter() {
        return new ReplayResolutionActionSheetAdapter(this);
    }

    public ReplayResolutionActionSheet() {
        super(1);
        this.mViewHolderPadding = 38;
    }

    public final void refresh() {
        RecyclerView.Adapter adapter;
        RecyclerView mActionSheetListView = getMActionSheetListView();
        if (mActionSheetListView != null && (adapter = mActionSheetListView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet
    public void setMViewHolderPadding(Integer num) {
        this.mViewHolderPadding = num;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
