package com.bytedance.android.live.openplatform.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MemoryStatus implements Parcelable {
    public static final Parcelable.Creator<MemoryStatus> CREATOR = new Parcelable.Creator<MemoryStatus>() { // from class: X.0oHO
        @Override // android.os.Parcelable.Creator
        public final MemoryStatus[] newArray(int i) {
            return new MemoryStatus[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MemoryStatus createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MemoryStatus(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public MemoryStatus() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MemoryStatus) {
            return CheckNpe.checkEqual(((MemoryStatus) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoryStatus:%s,%s,%s,%s", LIZIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
    }

    public final boolean LIZJ() {
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    public /* synthetic */ MemoryStatus(int i) {
        this(-1, -1, 1, -1);
    }

    public MemoryStatus(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static MemoryStatus LIZ(MemoryStatus memoryStatus, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = memoryStatus.a;
        }
        if ((i5 & 2) != 0) {
            i2 = memoryStatus.b;
        }
        if ((i5 & 4) != 0) {
            i3 = memoryStatus.c;
        }
        if ((i5 & 8) != 0) {
            i4 = memoryStatus.d;
        }
        memoryStatus.getClass();
        return new MemoryStatus(i, i2, i3, i4);
    }
}
