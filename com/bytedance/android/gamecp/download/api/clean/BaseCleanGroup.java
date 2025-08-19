package com.bytedance.android.gamecp.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.gamecp.download.api.clean.BaseCleanGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class BaseCleanGroup extends CleanFolder {
    public static final Parcelable.Creator<BaseCleanGroup> CREATOR = new Parcelable.Creator<BaseCleanGroup>() { // from class: X.0Fkn
        @Override // android.os.Parcelable.Creator
        public final BaseCleanGroup[] newArray(int i) {
            return new BaseCleanGroup[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BaseCleanGroup createFromParcel(Parcel parcel) {
            return new BaseCleanGroup(parcel);
        }
    };
    public List<CleanFolder> l;

    @Override // com.bytedance.android.gamecp.download.api.clean.CleanFolder, com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseCleanGroup() {
        this.l = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCleanGroup(Parcel parcel) {
        super(parcel);
        this.l = new ArrayList();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.l.add(parcel.readParcelable(CleanFolder.class.getClassLoader()));
        }
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.CleanFolder, com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        if (this.l == null) {
            this.l = new ArrayList();
        }
        parcel.writeInt(this.l.size());
        Iterator<CleanFolder> it = this.l.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), 0);
        }
    }
}
