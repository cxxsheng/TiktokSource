package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MicroAppLabel")
/* loaded from: classes25.dex */
public final class MicroAppLabel implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<MicroAppLabel> CREATOR = new Parcelable.Creator<MicroAppLabel>() { // from class: X.0oHv
        @Override // android.os.Parcelable.Creator
        public final MicroAppLabel[] newArray(int i) {
            return new MicroAppLabel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MicroAppLabel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MicroAppLabel(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public static final C21247717yi h;

    @SerializedName("name")
    public final String a;

    @SerializedName("font_size")
    public final int b;

    @SerializedName("font_color")
    public final String c;

    @SerializedName("background_begin_color")
    public final String d;

    @SerializedName("background_end_color")
    public final String e;

    @SerializedName("url")
    public final String f;
    public final transient ReflectiveFlexDataNode g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MicroAppLabel)) {
            return false;
        }
        MicroAppLabel microAppLabel = (MicroAppLabel) obj;
        return Intrinsics.areEqual(this.a, microAppLabel.a) && this.b == microAppLabel.b && Intrinsics.areEqual(this.c, microAppLabel.c) && Intrinsics.areEqual(this.d, microAppLabel.d) && Intrinsics.areEqual(this.e, microAppLabel.e) && Intrinsics.areEqual(this.f, microAppLabel.f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppLabel(name=");
        sb.append(this.a);
        sb.append(", fontSize=");
        sb.append(this.b);
        sb.append(", fontColor=");
        sb.append(this.c);
        sb.append(", backgroundBeginColor=");
        sb.append(this.d);
        sb.append(", backgroundEndColor=");
        sb.append(this.e);
        sb.append(", url=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
    }

    public MicroAppLabel() {
        this(null, 0, null, null, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("background_end_color", 5, c260390A2g, null), new C21247917yk("font_color", 3, c260390A2g, null), new C21247917yk("font_size", 2, C260330A2a.LIZJ, null), c21247917yk, new C21247917yk("url", 6, c260390A2g, null), new C21247917yk("background_begin_color", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MicroAppLabel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MicroAppLabel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(MicroAppLabel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MicroAppLabel(ProtoReader reader) {
        this(null, 0, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public MicroAppLabel(String str, int i, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
