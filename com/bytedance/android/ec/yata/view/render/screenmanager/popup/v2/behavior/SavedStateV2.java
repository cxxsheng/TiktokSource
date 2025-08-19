package com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.SavedStateV2;

/* loaded from: classes46.dex */
public class SavedStateV2 extends AbsSavedState {
    public static final Parcelable.Creator<SavedStateV2> CREATOR = new Parcelable.ClassLoaderCreator<SavedStateV2>() { // from class: X.1EBN
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SavedStateV2[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new SavedStateV2(parcel);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final SavedStateV2 createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new SavedStateV2(parcel);
        }
    };
    public final int a;

    public SavedStateV2(Parcel parcel) {
        super(parcel);
        this.a = parcel.readInt();
    }

    public SavedStateV2(Parcelable parcelable, int i) {
        super(parcelable);
        this.a = i;
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
}
