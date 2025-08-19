package com.aweme.account.thirdauthapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public class ThirdPartyAuthInfo implements Parcelable {
    public static final Parcelable.Creator<ThirdPartyAuthInfo> CREATOR = new Parcelable.Creator<ThirdPartyAuthInfo>() { // from class: X.0V1y
        @Override // android.os.Parcelable.Creator
        public final ThirdPartyAuthInfo[] newArray(int i) {
            return new ThirdPartyAuthInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ThirdPartyAuthInfo createFromParcel(Parcel parcel) {
            return new ThirdPartyAuthInfo(parcel);
        }
    };
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public int g;
    public String h;
    public String i;
    public String j;
    public final String k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdPartyAuthInfo{token='");
        sb.append(this.a);
        sb.append('\'');
        sb.append("idToken='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", expires=");
        sb.append(this.c);
        sb.append(", uid='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", code='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", secret='");
        sb.append(this.f);
        sb.append('\'');
        sb.append(", verifyType=");
        sb.append(this.g);
        sb.append(", verifyTicket='");
        sb.append(this.h);
        sb.append('\'');
        sb.append(", platform='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", profileKey='");
        sb.append(this.j);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ThirdPartyAuthInfo(Parcel parcel) {
        this.g = -1;
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
    }

    public ThirdPartyAuthInfo(String str, long j, String str2, String str3, String str4, String str5) {
        this.g = -1;
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.a = str;
        this.b = "";
        this.c = j;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.k = str5;
    }
}
