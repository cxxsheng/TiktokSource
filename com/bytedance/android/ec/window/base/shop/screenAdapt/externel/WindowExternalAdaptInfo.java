package com.bytedance.android.ec.window.base.shop.screenAdapt.externel;

import X.C409810FvM;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.window.base.shop.screenAdapt.externel.WindowExternalAdaptInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class WindowExternalAdaptInfo implements Parcelable {
    public static final C409810FvM CREATOR = new Parcelable.Creator<WindowExternalAdaptInfo>() { // from class: X.0FvM
        @Override // android.os.Parcelable.Creator
        public final WindowExternalAdaptInfo[] newArray(int i) {
            return new WindowExternalAdaptInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WindowExternalAdaptInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WindowExternalAdaptInfo(parcel);
        }
    };
    public final boolean a;
    public final float b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalAdaptInfo{isBaseOnWidth=");
        sb.append(this.a);
        sb.append(",sizeInDp=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public WindowExternalAdaptInfo(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(this.a ? (byte) 1 : (byte) 0);
        dest.writeFloat(this.b);
    }
}
