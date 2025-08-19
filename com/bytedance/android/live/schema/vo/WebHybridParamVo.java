package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class WebHybridParamVo implements Parcelable {
    public static final Parcelable.Creator<WebHybridParamVo> CREATOR = new Parcelable.Creator<WebHybridParamVo>() { // from class: X.0oYW
        @Override // android.os.Parcelable.Creator
        public final WebHybridParamVo[] newArray(int i) {
            return new WebHybridParamVo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final WebHybridParamVo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            BaseHybridParamVo baseHybridParamVoCreateFromParcel;
            boolean z6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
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
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                baseHybridParamVoCreateFromParcel = null;
            } else {
                baseHybridParamVoCreateFromParcel = BaseHybridParamVo.CREATOR.createFromParcel(parcel);
            }
            BaseHybridParamVo baseHybridParamVo = baseHybridParamVoCreateFromParcel;
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            return new WebHybridParamVo(i, z, z2, z3, string, z4, z5, string2, baseHybridParamVo, z6);
        }
    };
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;

    @SerializedName("referer")
    public String h;
    public final BaseHybridParamVo i;
    public boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b ? 1 : 0);
        dest.writeInt(this.c ? 1 : 0);
        dest.writeInt(this.d ? 1 : 0);
        dest.writeString(this.e);
        dest.writeInt(this.f ? 1 : 0);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeString(this.h);
        BaseHybridParamVo baseHybridParamVo = this.i;
        if (baseHybridParamVo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            baseHybridParamVo.writeToParcel(dest, i);
        }
        dest.writeInt(this.j ? 1 : 0);
    }

    public final BaseHybridParamVo getCommonHybridParam() {
        return this.i;
    }

    public final boolean getUseAnnie() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebHybridParamVo(saleShowStatus=");
        sb.append(this.a);
        sb.append(", noHardwareAccelerated=");
        sb.append(this.b);
        sb.append(", enableAppCache=");
        sb.append(this.c);
        sb.append(", useReceivedTitle=");
        sb.append(this.d);
        sb.append(", headStr=");
        sb.append(this.e);
        sb.append(", loadNoCache=");
        sb.append(this.f);
        sb.append(", OfflineEnable=");
        sb.append(this.g);
        sb.append(", referer=");
        sb.append(this.h);
        sb.append(", commonHybridParam=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setUseAnnie(boolean z) {
        this.j = z;
    }

    public WebHybridParamVo(int i, boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5, String str2, BaseHybridParamVo baseHybridParamVo, boolean z6) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str;
        this.f = z4;
        this.g = z5;
        this.h = str2;
        this.i = baseHybridParamVo;
        this.j = z6;
    }
}
