package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ProductInfo")
/* loaded from: classes25.dex */
public final class ProductInfo implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<ProductInfo> CREATOR = new Parcelable.Creator<ProductInfo>() { // from class: X.0oHC
        @Override // android.os.Parcelable.Creator
        public final ProductInfo[] newArray(int i) {
            return new ProductInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProductInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ProductPriceInfo productPriceInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z = false;
            ProductJumpSetting productJumpSettingCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(ProductIntroductionInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(ProductLabelInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                productPriceInfoCreateFromParcel = null;
            } else {
                productPriceInfoCreateFromParcel = ProductPriceInfo.CREATOR.createFromParcel(parcel);
            }
            ProductPriceInfo productPriceInfo = productPriceInfoCreateFromParcel;
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() != 0) {
                productJumpSettingCreateFromParcel = ProductJumpSetting.CREATOR.createFromParcel(parcel);
            }
            return new ProductInfo(string, string2, string3, arrayList, arrayList2, productPriceInfo, string4, z, productJumpSettingCreateFromParcel);
        }
    };
    public static final C21247717yi k;

    @SerializedName("product_id")
    public final String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String b;

    @SerializedName("img_url")
    public final String c;

    @SerializedName("introduction_list")
    public final List<ProductIntroductionInfo> d;

    @SerializedName("label_list")
    public final List<ProductLabelInfo> e;

    @SerializedName("price")
    public final ProductPriceInfo f;

    @SerializedName("action_text")
    public final String g;

    @SerializedName("isShow")
    public final boolean h;

    @SerializedName("jump_setting")
    public final ProductJumpSetting i;
    public final transient ReflectiveFlexDataNode j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductInfo)) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) obj;
        return Intrinsics.areEqual(this.a, productInfo.a) && Intrinsics.areEqual(this.b, productInfo.b) && Intrinsics.areEqual(this.c, productInfo.c) && Intrinsics.areEqual(this.d, productInfo.d) && Intrinsics.areEqual(this.e, productInfo.e) && Intrinsics.areEqual(this.f, productInfo.f) && Intrinsics.areEqual(this.g, productInfo.g) && this.h == productInfo.h && Intrinsics.areEqual(this.i, productInfo.i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ProductIntroductionInfo> list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ProductLabelInfo> list2 = this.e;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ProductPriceInfo productPriceInfo = this.f;
        int iHashCode6 = (iHashCode5 + (productPriceInfo == null ? 0 : productPriceInfo.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.h ? 1231 : 1237)) * 31;
        ProductJumpSetting productJumpSetting = this.i;
        return iHashCode7 + (productJumpSetting != null ? productJumpSetting.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductInfo(productId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", imgUrl=");
        sb.append(this.c);
        sb.append(", introductionList=");
        sb.append(this.d);
        sb.append(", labelList=");
        sb.append(this.e);
        sb.append(", price=");
        sb.append(this.f);
        sb.append(", actionText=");
        sb.append(this.g);
        sb.append(", isShow=");
        sb.append(this.h);
        sb.append(", jumpSetting=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        List<ProductIntroductionInfo> list = this.d;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ProductIntroductionInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        List<ProductLabelInfo> list2 = this.e;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<ProductLabelInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        ProductPriceInfo productPriceInfo = this.f;
        if (productPriceInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productPriceInfo.writeToParcel(dest, i);
        }
        dest.writeString(this.g);
        dest.writeInt(this.h ? 1 : 0);
        ProductJumpSetting productJumpSetting = this.i;
        if (productJumpSetting == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productJumpSetting.writeToParcel(dest, i);
        }
    }

    public ProductInfo() {
        this(null, null, null, null, null, null, null, false, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("product_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("img_url", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("introduction_list", 4, new C1607280rop(new C21247617yh("webcast.data.ProductIntroductionInfo")), AFLambdaS328S0000000_30.get$arr$(308));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("label_list", 5, new C1607280rop(new C21247617yh("webcast.data.ProductLabelInfo")), AFLambdaS328S0000000_30.get$arr$(310)), new C21247917yk("action_text", 7, c260390A2g, null), c21247917yk3, new C21247917yk("price", 6, new C21247617yh("webcast.data.ProductPriceInfo"), AFLambdaS328S0000000_30.get$arr$(311)), c21247917yk, new C21247917yk("jump_setting", 9, new C21247617yh("webcast.data.JumpSetting"), AFLambdaS328S0000000_30.get$arr$(309)), c21247917yk2, c21247917yk4, new C21247917yk("isShow", 8, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(ProductInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductInfo(ProtoReader reader) {
        this(null, null, null, null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }

    public ProductInfo(String str, String str2, String str3, List<ProductIntroductionInfo> list, List<ProductLabelInfo> list2, ProductPriceInfo productPriceInfo, String str4, boolean z, ProductJumpSetting productJumpSetting) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = productPriceInfo;
        this.g = str4;
        this.h = z;
        this.i = productJumpSetting;
        this.j = new ReflectiveFlexDataNode(this);
    }
}
