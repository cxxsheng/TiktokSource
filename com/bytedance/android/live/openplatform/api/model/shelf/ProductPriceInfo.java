package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ProductPriceInfo")
/* loaded from: classes25.dex */
public final class ProductPriceInfo implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<ProductPriceInfo> CREATOR = new Parcelable.Creator<ProductPriceInfo>() { // from class: X.0oHP
        @Override // android.os.Parcelable.Creator
        public final ProductPriceInfo[] newArray(int i) {
            return new ProductPriceInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProductPriceInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductPriceInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public static final C21247717yi f;

    @SerializedName("original_price")
    public final String a;

    @SerializedName("current_price")
    public final String b;

    @SerializedName("current_prefix")
    public final String c;

    @SerializedName("current_suffix")
    public final String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPriceInfo)) {
            return false;
        }
        ProductPriceInfo productPriceInfo = (ProductPriceInfo) obj;
        return Intrinsics.areEqual(this.a, productPriceInfo.a) && Intrinsics.areEqual(this.b, productPriceInfo.b) && Intrinsics.areEqual(this.c, productPriceInfo.c) && Intrinsics.areEqual(this.d, productPriceInfo.d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductPriceInfo(originalPrice=");
        sb.append(this.a);
        sb.append(", currentPrice=");
        sb.append(this.b);
        sb.append(", currentPrefix=");
        sb.append(this.c);
        sb.append(", currentSuffix=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public ProductPriceInfo() {
        this(null, null, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("current_prefix", 3, c260390A2g, null), new C21247917yk("original_price", 1, c260390A2g, null), new C21247917yk("current_suffix", 4, c260390A2g, null), new C21247917yk("current_price", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductPriceInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductPriceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ProductPriceInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductPriceInfo(ProtoReader reader) {
        this(null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public ProductPriceInfo(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
