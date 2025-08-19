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
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ProductIntroductionInfo")
/* loaded from: classes25.dex */
public final class ProductIntroductionInfo implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<ProductIntroductionInfo> CREATOR = new Parcelable.Creator<ProductIntroductionInfo>() { // from class: X.0oHN
        @Override // android.os.Parcelable.Creator
        public final ProductIntroductionInfo[] newArray(int i) {
            return new ProductIntroductionInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProductIntroductionInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductIntroductionInfo(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt());
        }
    };
    public static final C21247717yi f;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String a;

    @SerializedName("font_size")
    public final int b;

    @SerializedName("font_color")
    public final String c;

    @SerializedName("introduction_type")
    public final int d;
    public final transient ReflectiveFlexDataNode e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductIntroductionInfo)) {
            return false;
        }
        ProductIntroductionInfo productIntroductionInfo = (ProductIntroductionInfo) obj;
        return Intrinsics.areEqual(this.a, productIntroductionInfo.a) && this.b == productIntroductionInfo.b && Intrinsics.areEqual(this.c, productIntroductionInfo.c) && this.d == productIntroductionInfo.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31;
        String str2 = this.c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductIntroductionInfo(content=");
        sb.append(this.a);
        sb.append(", fontSize=");
        sb.append(this.b);
        sb.append(", fontColor=");
        sb.append(this.c);
        sb.append(", introductionType=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeString(this.c);
        dest.writeInt(this.d);
    }

    public ProductIntroductionInfo() {
        this(null, 0, null, 0);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("font_size", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("font_color", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("introduction_type", 4, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductIntroductionInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductIntroductionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ProductIntroductionInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductIntroductionInfo(ProtoReader reader) {
        this(null, 0, null, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public ProductIntroductionInfo(String str, int i, String str2, int i2) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
