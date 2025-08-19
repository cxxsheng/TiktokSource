package com.bytedance.android.livesdk.interactivity.api.comment;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.interactivity.api.comment.CommonInputParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommonInputParams implements Parcelable {
    public static final Parcelable.Creator<CommonInputParams> CREATOR = new Parcelable.Creator<CommonInputParams>() { // from class: X.0rvx
        @Override // android.os.Parcelable.Creator
        public final CommonInputParams[] newArray(int i) {
            return new CommonInputParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommonInputParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new CommonInputParams(parcel.readInt(), parcel.readString(), parcel.readString(), z, z2);
        }
    };
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;
    public final int e;

    /* JADX WARN: Illegal instructions before constructor call */
    public CommonInputParams() {
        boolean z = false;
        String str = null;
        this(str, z, str, z, 31);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeInt(this.b ? 1 : 0);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e);
    }

    public CommonInputParams(int i, String hint, String input, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(input, "input");
        this.a = z;
        this.b = z2;
        this.c = hint;
        this.d = input;
        this.e = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CommonInputParams(String str, boolean z, String str2, boolean z2, int i) {
        String str3 = str;
        boolean z3 = z2;
        boolean z4 = (i & 1) != 0 ? false : z;
        z3 = (i & 2) != 0 ? false : z3;
        this((i & 16) != 0 ? 50 : 0, (i & 4) != 0 ? "" : str3, (i & 8) == 0 ? str2 : "", z4, z3);
    }
}
