package com.bytedance.android.live.broadcast.api.dummy;

import android.app.Dialog;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastDialogManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes34.dex */
public final class BroadcastDialogManagerDummy implements IBroadcastDialogManager {
    @Override // com.bytedance.android.live.broadcast.api.IBroadcastDialogManager
    public void addDialogToMananger(Dialog dialog) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastDialogManager
    public void addToShow(int i, LifecycleOwner lifecycleOwner, Observer<Integer> observer) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastDialogManager
    public void promoteTasks() {
    }

    public BroadcastDialogManagerDummy() {
        ServiceManager.registerService(IBroadcastDialogManager.class, this);
    }
}
