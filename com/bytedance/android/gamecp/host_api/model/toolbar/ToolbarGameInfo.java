package com.bytedance.android.gamecp.host_api.model.toolbar;

import X.C0A2Z;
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
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.SimpleGameInfo")
/* loaded from: classes51.dex */
public final class ToolbarGameInfo implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("biz_type")
    public int a;

    @SerializedName("android_package_name")
    public String androidPackageName;

    @SerializedName("android_package_size")
    public String androidPackageSize;

    @SerializedName("biz_id")
    public String b;

    @SerializedName("biz_mode")
    public String c;

    @SerializedName("biz_extra")
    public String d;

    @SerializedName("game_attr")
    public String e;

    @SerializedName("component_extra")
    public String f;

    @SerializedName("is_introduce")
    public boolean g;

    @SerializedName("game_category_id")
    public long gameCategoryId;

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("game_name")
    public String gameName;

    @SerializedName("game_tag_id")
    public long gameTagId;

    @SerializedName("game_union_type")
    public long gameUnionType;
    public final transient ReflectiveFlexDataNode h;

    @SerializedName("stage")
    public int stage;

    @SerializedName("tags")
    public List<String> tags;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public ToolbarGameInfo() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.gameName = "";
        this.androidPackageSize = "";
        this.tags = new ArrayList();
        this.androidPackageName = "";
        this.gameUnionType = GameUnionType.UNION_GAME.getType();
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("stage", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("biz_type", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("biz_id", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("biz_mode", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("biz_extra", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("game_attr", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("component_extra", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("is_introduce", 9, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk10 = new C21247917yk("game_name", 11, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("android_package_size", 14, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("tags", 12, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk13 = new C21247917yk("android_package_name", 15, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk3, new C21247917yk("game_category_id", 16, c0a2z, null), new C21247917yk("game_union_type", 18, c0a2z, null), c21247917yk6, c21247917yk12, c21247917yk5, c21247917yk10, c21247917yk13, c21247917yk2, new C21247917yk("game_tag_id", 17, c0a2z, null), c21247917yk8, c21247917yk9, c21247917yk4, c21247917yk7, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolbarGameInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SimpleGameInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 16);
        i = new C21247717yi(ToolbarGameInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolbarGameInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.gameName = "";
        this.androidPackageSize = "";
        this.tags = new ArrayList();
        this.androidPackageName = "";
        this.gameUnionType = GameUnionType.UNION_GAME.getType();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.tags == null) {
            this.tags = new ArrayList();
        }
    }
}
