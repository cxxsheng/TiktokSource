package com.bytedance.android.livesdk.chatroom.event;

import androidx.fragment.app.DialogFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewLiveProfileDialogShowEvent {
    public WeakReference<DialogFragment> dialog;
    public final boolean isShow;

    public final WeakReference<DialogFragment> getDialog() {
        return this.dialog;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public NewLiveProfileDialogShowEvent() {
        this(false);
    }

    public final void setDialog(WeakReference<DialogFragment> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.dialog = weakReference;
    }

    public NewLiveProfileDialogShowEvent(boolean z) {
        this.isShow = z;
        this.dialog = new WeakReference<>(null);
    }
}
