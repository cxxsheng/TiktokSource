package com.bytedance.android.live.broadcast.api;

import android.app.Dialog;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

@ServiceLookup("com.bytedance.android.live.broadcast.viewmodel.dialog.BroadcastDialogManager")
@ServiceDummyLookup("com.bytedance.android.live.broadcast.api.dummy.BroadcastDialogManagerDummy")
/* loaded from: classes25.dex */
public interface IBroadcastDialogManager extends IService {
    void addDialogToMananger(Dialog dialog);

    void addToShow(int i, LifecycleOwner lifecycleOwner, Observer<Integer> observer);

    void promoteTasks();
}
