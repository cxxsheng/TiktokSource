package com.bytedance.android.live.broadcast.api;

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
import com.bytedance.android.live.broadcast.api.GameTabItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.gamelive.GameTabItem")
/* loaded from: classes51.dex */
public final class GameTabItem implements Parcelable, InterfaceC2508409lX {
    public static final Parcelable.Creator<GameTabItem> CREATOR = new Parcelable.Creator<GameTabItem>() { // from class: X.0AGI
        @Override // android.os.Parcelable.Creator
        public final GameTabItem[] newArray(int i) {
            return new GameTabItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GameTabItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GameTabItem();
        }
    };
    public static final C21247717yi e;

    @SerializedName("id_str")
    public String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("children")
    public List<GameTabItem> c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameTabItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public GameTabItem() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("children", 3, new C1607280rop(new C21247617yh("webcast.api.gamelive.GameTabItem")), AFLambdaS301S0000000_5.get$arr$(380)), new C21247917yk("id_str", 1, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameTabItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gamelive.GameTabItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GameTabItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
