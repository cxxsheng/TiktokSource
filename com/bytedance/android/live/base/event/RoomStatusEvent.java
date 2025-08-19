package com.bytedance.android.live.base.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public class RoomStatusEvent implements Parcelable {
    public static final Parcelable.Creator<RoomStatusEvent> CREATOR = new Parcelable.Creator<RoomStatusEvent>() { // from class: X.0aDt
        @Override // android.os.Parcelable.Creator
        public final RoomStatusEvent[] newArray(int i) {
            return new RoomStatusEvent[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RoomStatusEvent createFromParcel(Parcel parcel) {
            return new RoomStatusEvent(parcel);
        }
    };
    public long a;
    public long b;
    public final String c;
    public boolean d;
    public int e;
    public List<Long> f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public RoomStatusEvent() {
    }

    public RoomStatusEvent(Parcel parcel) {
        boolean z;
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        parcel.readList(arrayList, List.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.e);
        parcel.writeList(this.f);
    }
}
