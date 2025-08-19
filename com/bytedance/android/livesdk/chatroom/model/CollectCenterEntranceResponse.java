package com.bytedance.android.livesdk.chatroom.model;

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
import com.bytedance.android.live.base.model.ImageModel;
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

@ProtoMessage("webcast.api.profit_open_game.CenterEntranceResponse.Data")
/* loaded from: classes51.dex */
public final class CollectCenterEntranceResponse implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("disable")
    public Boolean a;

    @SerializedName("icon")
    public ImageModel b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("url_scheme")
    public String d;

    @SerializedName("collections")
    public List<ProfitOpenGameCenterItem> e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    @ProtoMessage("webcast.data.ProfitOpenGameCenterItem")
    public static final class ProfitOpenGameCenterItem implements InterfaceC2508409lX {
        public static final C21247717yi j;

        @SerializedName("mini_app")
        public String a;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String b;

        @SerializedName("icon")
        public ImageModel c;

        @SerializedName("version")
        public String d;

        @SerializedName("config")
        public String e;

        @SerializedName("desc")
        public String f;

        @SerializedName("disabled")
        public Boolean g;

        @SerializedName("game_category")
        public String h;
        public final transient ReflectiveFlexDataNode i;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.i;
        }

        public ProfitOpenGameCenterItem() {
            this.a = "";
            this.b = "";
            this.d = "";
            this.e = "";
            this.f = "";
            this.g = Boolean.FALSE;
            this.h = "";
            this.i = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("mini_app", 1, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_category", 11, c260390A2g, null), new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(787)), new C21247917yk("disabled", 7, C260360A2d.LIZJ, null), c21247917yk2, new C21247917yk("version", 9, c260390A2g, null), new C21247917yk("config", 10, c260390A2g, null), c21247917yk, new C21247917yk("desc", 3, c260390A2g, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProfitOpenGameCenterItem.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.ProfitOpenGameCenterItem");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            j = new C21247717yi(ProfitOpenGameCenterItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ProfitOpenGameCenterItem(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.a = "";
            this.b = "";
            this.d = "";
            this.e = "";
            this.f = "";
            this.g = Boolean.FALSE;
            this.h = "";
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.i = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, j);
        }
    }

    public CollectCenterEntranceResponse() {
        this.a = Boolean.FALSE;
        this.c = "";
        this.d = "";
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("disable", 1, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(786));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("collections", 5, new C1607280rop(new C21247617yh("webcast.data.ProfitOpenGameCenterItem")), AFLambdaS301S0000000_5.get$arr$(785)), c21247917yk, c21247917yk2, new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null), new C21247917yk("url_scheme", 3, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CollectCenterEntranceResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.profit_open_game.CenterEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(CollectCenterEntranceResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectCenterEntranceResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = Boolean.FALSE;
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }
}
