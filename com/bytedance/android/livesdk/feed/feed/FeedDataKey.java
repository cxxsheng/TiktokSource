package com.bytedance.android.livesdk.feed.feed;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes52.dex */
public class FeedDataKey implements Parcelable {
    public final String a;
    public final String b;
    public final long c;
    public final int d;
    public static final Integer e = 1;
    public static final Integer f = 31;
    public static final Parcelable.Creator<FeedDataKey> CREATOR = new Parcelable.Creator<FeedDataKey>() { // from class: X.0BFZ
        @Override // android.os.Parcelable.Creator
        public final FeedDataKey[] newArray(int i) {
            return new FeedDataKey[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FeedDataKey createFromParcel(Parcel parcel) {
            return new FeedDataKey(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt());
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        int iHashCode;
        Integer num = f;
        int iIntValue = num.intValue();
        String str = this.b;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int iIntValue2 = num.intValue() * (iIntValue + iHashCode);
        String str2 = this.a;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return (num.intValue() * (iIntValue2 + iHashCode2)) + Long.valueOf(this.c).hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("label: ");
        String str = this.b;
        String str2 = "null";
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append("; url: ");
        String str3 = this.a;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        sb.append("; id: ");
        sb.append(this.c);
        sb.append("; repeatCheck: ");
        sb.append(this.d);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FeedDataKey)) {
            return false;
        }
        FeedDataKey feedDataKey = (FeedDataKey) obj;
        if (!TextUtils.equals(this.b, feedDataKey.b) || !TextUtils.equals(this.a, feedDataKey.a) || this.c != feedDataKey.c) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.a);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
    }

    public static FeedDataKey LIZ(long j, String str, String str2) {
        int iIntValue = e.intValue();
        if (!TextUtils.isEmpty(str)) {
            return new FeedDataKey(str, str2, j, iIntValue);
        }
        throw new IllegalArgumentException("label must not be null or empty");
    }

    public FeedDataKey(String str, String str2, long j, int i) {
        this.a = "";
        this.b = "";
        this.c = Long.MIN_VALUE;
        this.d = e.intValue();
        this.b = str;
        this.a = str2;
        this.c = j;
        this.d = i;
    }
}
