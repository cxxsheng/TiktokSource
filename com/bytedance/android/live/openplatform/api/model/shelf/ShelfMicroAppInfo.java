package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C1607280rop;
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
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ShelfMicroAppInfo")
/* loaded from: classes25.dex */
public final class ShelfMicroAppInfo implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<ShelfMicroAppInfo> CREATOR = new Parcelable.Creator<ShelfMicroAppInfo>() { // from class: X.0oGe
        @Override // android.os.Parcelable.Creator
        public final ShelfMicroAppInfo[] newArray(int i) {
            return new ShelfMicroAppInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShelfMicroAppInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ImageModel imageModel = (ImageModel) parcel.readParcelable(ShelfMicroAppInfo.class.getClassLoader());
            String string3 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(MicroAppLabel.CREATOR.createFromParcel(parcel));
                }
            }
            return new ShelfMicroAppInfo(string, string2, imageModel, string3, i, arrayList);
        }
    };
    public static final C21247717yi h;

    @SerializedName(Constants.APP_ID)
    public final String a;

    @SerializedName("name")
    public final String b;

    @SerializedName("icon")
    public final ImageModel c;

    @SerializedName("schema")
    public final String d;

    @IgnoreProtoFieldCheck
    @SerializedName("anchor_live_status")
    public final int e;

    @SerializedName("label")
    public final List<MicroAppLabel> f;
    public final transient ReflectiveFlexDataNode g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelfMicroAppInfo)) {
            return false;
        }
        ShelfMicroAppInfo shelfMicroAppInfo = (ShelfMicroAppInfo) obj;
        return Intrinsics.areEqual(this.a, shelfMicroAppInfo.a) && Intrinsics.areEqual(this.b, shelfMicroAppInfo.b) && Intrinsics.areEqual(this.c, shelfMicroAppInfo.c) && Intrinsics.areEqual(this.d, shelfMicroAppInfo.d) && this.e == shelfMicroAppInfo.e && Intrinsics.areEqual(this.f, shelfMicroAppInfo.f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageModel imageModel = this.c;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31;
        List<MicroAppLabel> list = this.f;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShelfMicroAppInfo(appId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", schema=");
        sb.append(this.d);
        sb.append(", anchorLiveStatus=");
        sb.append(this.e);
        sb.append(", label=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeParcelable(this.c, i);
        dest.writeString(this.d);
        dest.writeInt(this.e);
        List<MicroAppLabel> list = this.f;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<MicroAppLabel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public ShelfMicroAppInfo() {
        this(null, null, null, null, -1, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 4, c260390A2g, null), new C21247917yk("name", 2, c260390A2g, null), new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(93)), new C21247917yk("label", 5, new C1607280rop(new C21247617yh("webcast.data.MicroAppLabel")), AFLambdaS328S0000000_30.get$arr$(316)), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShelfMicroAppInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShelfMicroAppInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        h = new C21247717yi(ShelfMicroAppInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShelfMicroAppInfo(ProtoReader reader) {
        this(null, null, null, null, -1, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public static ShelfMicroAppInfo LIZ(ShelfMicroAppInfo shelfMicroAppInfo, String str, int i, int i2) {
        String str2;
        String str3;
        ImageModel imageModel;
        int i3 = i;
        String str4 = str;
        List<MicroAppLabel> list = null;
        if ((i2 & 1) != 0) {
            str2 = shelfMicroAppInfo.a;
        } else {
            str2 = null;
        }
        if ((i2 & 2) != 0) {
            str3 = shelfMicroAppInfo.b;
        } else {
            str3 = null;
        }
        if ((i2 & 4) != 0) {
            imageModel = shelfMicroAppInfo.c;
        } else {
            imageModel = null;
        }
        if ((i2 & 8) != 0) {
            str4 = shelfMicroAppInfo.d;
        }
        if ((i2 & 16) != 0) {
            i3 = shelfMicroAppInfo.e;
        }
        if ((i2 & 32) != 0) {
            list = shelfMicroAppInfo.f;
        }
        return new ShelfMicroAppInfo(str2, str3, imageModel, str4, i3, list);
    }

    public ShelfMicroAppInfo(String str, String str2, ImageModel imageModel, String str3, int i, List<MicroAppLabel> list) {
        this.a = str;
        this.b = str2;
        this.c = imageModel;
        this.d = str3;
        this.e = i;
        this.f = list;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
