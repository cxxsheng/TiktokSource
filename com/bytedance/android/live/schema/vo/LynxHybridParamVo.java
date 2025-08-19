package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LynxHybridParamVo implements Parcelable {
    public static final Parcelable.Creator<LynxHybridParamVo> CREATOR = new Parcelable.Creator<LynxHybridParamVo>() { // from class: X.0oYU
        @Override // android.os.Parcelable.Creator
        public final LynxHybridParamVo[] newArray(int i) {
            return new LynxHybridParamVo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LynxHybridParamVo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            BaseHybridParamVo baseHybridParamVoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = parcel.readInt();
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
            if (parcel.readInt() == 0) {
                baseHybridParamVoCreateFromParcel = null;
            } else {
                baseHybridParamVoCreateFromParcel = BaseHybridParamVo.CREATOR.createFromParcel(parcel);
            }
            return new LynxHybridParamVo(string, i, z, i2, z2, z3, baseHybridParamVoCreateFromParcel);
        }
    };

    @SerializedName("fallback_url")
    public String a;

    @SerializedName("lynx_thread")
    public int b;

    @SerializedName("enable_lynx_bg")
    public boolean c;
    public final int d;

    @SerializedName("abandon_coordinate")
    public boolean e;

    @SerializedName("is_slide_center")
    public boolean f;
    public final BaseHybridParamVo g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c ? 1 : 0);
        dest.writeInt(this.d);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeInt(this.f ? 1 : 0);
        BaseHybridParamVo baseHybridParamVo = this.g;
        if (baseHybridParamVo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            baseHybridParamVo.writeToParcel(dest, i);
        }
    }

    public final boolean LIZ() {
        return this.e;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final boolean LIZJ() {
        return this.f;
    }

    public LynxHybridParamVo() {
        this("", 0, false, 0, false, false, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxHybridParamVo(fallbackSchema=");
        sb.append(this.a);
        sb.append(", lynxThreadStrategy=");
        sb.append(this.b);
        sb.append(", isEnableLynxBg=");
        sb.append(this.c);
        sb.append(", presetWidth=");
        sb.append(this.d);
        sb.append(", commonHybridParam=");
        sb.append(this.g);
        return StringBuilderCache.release(sb);
    }

    public LynxHybridParamVo(String str, int i, boolean z, int i2, boolean z2, boolean z3, BaseHybridParamVo baseHybridParamVo) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = z2;
        this.f = z3;
        this.g = baseHybridParamVo;
    }
}
