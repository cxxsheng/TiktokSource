package com.bytedance.android.anniex.container.popup;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SavedState extends AbsSavedState {
    public final int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavedState(Parcelable superState, int i) {
        super(superState);
        Intrinsics.checkNotNullParameter(superState, "superState");
        this.a = i;
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i);
        out.writeInt(this.a);
    }
}
