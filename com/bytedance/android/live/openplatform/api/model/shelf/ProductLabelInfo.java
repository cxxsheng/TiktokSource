package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ProductLabelInfo")
/* loaded from: classes25.dex */
public final class ProductLabelInfo implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<ProductLabelInfo> CREATOR = new Parcelable.Creator<ProductLabelInfo>() { // from class: X.0FnF
        @Override // android.os.Parcelable.Creator
        public final ProductLabelInfo[] newArray(int i) {
            return new ProductLabelInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProductLabelInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = false;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(ProductLabelInfo.class.getClassLoader()));
                }
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i3 = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new ProductLabelInfo(arrayList, string, string2, i3, string3, string4, z, parcel.readInt());
        }
    };
    public static final C21247717yi j;

    @SerializedName("left_icon_list")
    public final List<ImageModel> a;

    @SerializedName("left_text")
    public final String b;

    @SerializedName("right_text")
    public final String c;

    @SerializedName("font_size")
    public final int d;

    @SerializedName("font_color")
    public final String e;

    @SerializedName("border_color")
    public final String f;

    @SerializedName("dividing_line")
    public final boolean g;

    @SerializedName("label_type")
    public final int h;
    public final transient ReflectiveFlexDataNode i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductLabelInfo)) {
            return false;
        }
        ProductLabelInfo productLabelInfo = (ProductLabelInfo) obj;
        return Intrinsics.areEqual(this.a, productLabelInfo.a) && Intrinsics.areEqual(this.b, productLabelInfo.b) && Intrinsics.areEqual(this.c, productLabelInfo.c) && this.d == productLabelInfo.d && Intrinsics.areEqual(this.e, productLabelInfo.e) && Intrinsics.areEqual(this.f, productLabelInfo.f) && this.g == productLabelInfo.g && this.h == productLabelInfo.h;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public final int hashCode() {
        List<ImageModel> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.g ? 1231 : 1237)) * 31) + this.h;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductLabelInfo(leftIconList=");
        sb.append(this.a);
        sb.append(", leftText=");
        sb.append(this.b);
        sb.append(", rightText=");
        sb.append(this.c);
        sb.append(", fontSize=");
        sb.append(this.d);
        sb.append(", fontColor=");
        sb.append(this.e);
        sb.append(", borderColor=");
        sb.append(this.f);
        sb.append(", dividingLine=");
        sb.append(this.g);
        sb.append(", labelType=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<ImageModel> list = this.a;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ImageModel> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeInt(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeInt(this.h);
    }

    public ProductLabelInfo() {
        this(null, null, null, 0, null, null, false, 0);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("left_icon_list", 8, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS350S0000000_52.get$arr$(91));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("left_text", 1, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("right_text", 2, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("font_size", 3, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("font_color", 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("border_color", 5, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("dividing_line", 6, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk8 = new C21247917yk("label_type", 7, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk7, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk8, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductLabelInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductLabelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(ProductLabelInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductLabelInfo(ProtoReader reader) {
        this(null, null, null, 0, null, null, false, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductLabelInfo(List<? extends ImageModel> list, String str, String str2, int i, String str3, String str4, boolean z, int i2) {
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = z;
        this.h = i2;
        this.i = new ReflectiveFlexDataNode(this);
    }
}
