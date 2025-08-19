package com.bytedance.android.live.room.discovery;

import android.content.Context;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class IAnchorPerMonitorDialog extends CommonBottomDialog {
    public abstract void switchMicStatus(int i, boolean z);

    public abstract void switchNetStatus(int i);

    public void switchStableMode(int i) {
    }

    public abstract void switchTempStatus(int i);

    public abstract void updateRecord();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorPerMonitorDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
