package com.bytedance.android.live.broadcast.viewmodel.dialog;

import X.C1451610nlk;
import android.app.Dialog;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastDialogManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BroadcastDialogManager implements IBroadcastDialogManager {
    public C1451610nlk mDispatcher;

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastDialogManager
    public void promoteTasks() {
        C1451610nlk c1451610nlk = this.mDispatcher;
        if (c1451610nlk != null) {
            c1451610nlk.Zk1();
        }
    }

    public BroadcastDialogManager() {
        ServiceManager.registerService(IBroadcastDialogManager.class, this);
    }

    public void setBroadcastDialgoDispatcher(C1451610nlk c1451610nlk) {
        this.mDispatcher = c1451610nlk;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastDialogManager
    public void addDialogToMananger(Dialog dialog) {
        C1451610nlk c1451610nlk = this.mDispatcher;
        if (c1451610nlk != null) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            c1451610nlk.f.add(dialog);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastDialogManager
    public void addToShow(int i, LifecycleOwner lifecycleOwner, Observer<Integer> observer) {
        C1451610nlk c1451610nlk = this.mDispatcher;
        if (c1451610nlk != null) {
            c1451610nlk.Yk1(i, lifecycleOwner, observer);
        }
    }
}
