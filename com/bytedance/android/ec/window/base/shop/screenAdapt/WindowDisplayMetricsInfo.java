package com.bytedance.android.ec.window.base.shop.screenAdapt;

import X.C2267681Did;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.window.base.shop.screenAdapt.WindowDisplayMetricsInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class WindowDisplayMetricsInfo implements Parcelable {
    public static final C2267681Did CREATOR = new Parcelable.Creator<WindowDisplayMetricsInfo>() { // from class: X.1Did
        @Override // android.os.Parcelable.Creator
        public final WindowDisplayMetricsInfo[] newArray(int i) {
            return new WindowDisplayMetricsInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WindowDisplayMetricsInfo createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new WindowDisplayMetricsInfo(source);
        }
    };
    public final float a;
    public final int b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayMetricsInfo{density=");
        sb.append(this.a);
        sb.append(",densityDpi=");
        sb.append(this.b);
        sb.append(",scaledDensity=");
        sb.append(this.c);
        sb.append(",xdpi=");
        sb.append(this.d);
        sb.append(",screenWidthDp=");
        sb.append(this.e);
        sb.append(",screenHeightDp=");
        sb.append(this.f);
        return StringBuilderCache.release(sb);
    }

    public WindowDisplayMetricsInfo(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.a = parcel.readFloat();
        this.b = parcel.readInt();
        this.c = parcel.readFloat();
        this.d = parcel.readFloat();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.a);
        dest.writeInt(this.b);
        dest.writeFloat(this.c);
        dest.writeFloat(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
    }

    public WindowDisplayMetricsInfo(float f, float f2, float f3, int i, int i2, int i3) {
        this.a = f;
        this.b = i;
        this.c = f2;
        this.d = f3;
        this.e = i2;
        this.f = i3;
    }
}
