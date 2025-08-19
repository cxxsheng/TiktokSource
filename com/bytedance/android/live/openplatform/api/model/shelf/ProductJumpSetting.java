package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C1607300ror;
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
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.JumpSetting")
/* loaded from: classes25.dex */
public final class ProductJumpSetting implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<ProductJumpSetting> CREATOR = new Parcelable.Creator<ProductJumpSetting>() { // from class: X.0oHJ
        @Override // android.os.Parcelable.Creator
        public final ProductJumpSetting[] newArray(int i) {
            return new ProductJumpSetting[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ProductJumpSetting createFromParcel(Parcel parcel) {
            boolean z;
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new ProductJumpSetting(z, string, string2, linkedHashMap);
        }
    };
    public static final C21247717yi f;

    @SerializedName("is_jump_other_page")
    public final boolean a;

    @SerializedName("jump_other_appid")
    public final String b;

    @SerializedName("jump_other_page")
    public final String c;

    @SerializedName("jump_other_query")
    public final Map<String, String> d;
    public final transient ReflectiveFlexDataNode e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductJumpSetting)) {
            return false;
        }
        ProductJumpSetting productJumpSetting = (ProductJumpSetting) obj;
        return this.a == productJumpSetting.a && Intrinsics.areEqual(this.b, productJumpSetting.b) && Intrinsics.areEqual(this.c, productJumpSetting.c) && Intrinsics.areEqual(this.d, productJumpSetting.d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.d;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductJumpSetting(isJumpToOtherPage=");
        sb.append(this.a);
        sb.append(", jumpToOtherPageAppId=");
        sb.append(this.b);
        sb.append(", jumpToOtherPagePath=");
        sb.append(this.c);
        sb.append(", jumpToOtherPageQuery=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeString(this.b);
        dest.writeString(this.c);
        Map<String, String> map = this.d;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public ProductJumpSetting() {
        this(false, null, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_jump_other_page", 1, C260360A2d.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("jump_other_appid", 2, c260390A2g, null), c21247917yk, new C21247917yk("jump_other_page", 3, c260390A2g, null), new C21247917yk("jump_other_query", 4, new C1607300ror(c260390A2g, c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductJumpSetting.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.JumpSetting");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ProductJumpSetting.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductJumpSetting(ProtoReader reader) {
        this(false, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public ProductJumpSetting(boolean z, String str, String str2, Map<String, String> map) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = map;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
