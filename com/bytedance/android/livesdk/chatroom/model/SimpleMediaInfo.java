package com.bytedance.android.livesdk.chatroom.model;

import X.C19XO;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.chatroom.model.SimpleMediaInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SimpleMediaInfo implements Parcelable {
    public static final C19XO CREATOR = new Parcelable.Creator<SimpleMediaInfo>() { // from class: X.19XO
        @Override // android.os.Parcelable.Creator
        public final SimpleMediaInfo[] newArray(int i) {
            return new SimpleMediaInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SimpleMediaInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SimpleMediaInfo simpleMediaInfo = new SimpleMediaInfo();
            simpleMediaInfo.a = parcel.readString();
            simpleMediaInfo.c = parcel.readLong();
            simpleMediaInfo.d = parcel.readInt();
            simpleMediaInfo.e = parcel.readInt();
            simpleMediaInfo.f = parcel.readString();
            simpleMediaInfo.g = parcel.readLong();
            simpleMediaInfo.h = parcel.readString();
            simpleMediaInfo.i = parcel.readString();
            return simpleMediaInfo;
        }
    };
    public String a;
    public String b;
    public long c;
    public int d;
    public int e;
    public String f;
    public long g;
    public String h;
    public String i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getAbsolutePath() {
        return this.b;
    }

    public final long getDuration() {
        return this.c;
    }

    public final String getFileLocalUriPath() {
        return this.a;
    }

    public final String getFileName() {
        return this.f;
    }

    public final long getFileSize() {
        return this.g;
    }

    public final int getHeight() {
        return this.d;
    }

    public final String getMimeType() {
        return this.i;
    }

    public final int getWidth() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeLong(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
        dest.writeString(this.f);
        dest.writeLong(this.g);
        dest.writeString(this.h);
        dest.writeString(this.i);
    }
}
