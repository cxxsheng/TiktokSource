package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.GameStageType;
import com.bytedance.android.gamecp.host_api.model.toolbar.GameUnionType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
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
/* renamed from: X.0AED, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0AED implements InterfaceC2508409lX {
    public static final C21247717yi y;
    public String a;
    public String b;

    @SerializedName("game_id")
    public String c;

    @IgnoreProtoFieldCheck
    @SerializedName("game_stage")
    public int d;

    @IgnoreProtoFieldCheck
    @SerializedName("biz_type")
    public int e;

    @IgnoreProtoFieldCheck
    @SerializedName("biz_id")
    public String f;

    @IgnoreProtoFieldCheck
    @SerializedName("biz_mode")
    public String g;

    @IgnoreProtoFieldCheck
    @SerializedName("biz_extra")
    public String h;

    @IgnoreProtoFieldCheck
    @SerializedName("game_attr")
    public String i;

    @IgnoreProtoFieldCheck
    @SerializedName("component_extra")
    public String j;

    @IgnoreProtoFieldCheck
    @SerializedName("is_introduce")
    public boolean k;

    @IgnoreProtoFieldCheck
    @SerializedName("name")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("android_package_size")
    public String f1343m;

    @SerializedName("tags")
    public List<String> n;

    @IgnoreProtoFieldCheck
    @SerializedName("promote_instance_id")
    public String o;

    @SerializedName("android_package_name")
    public String p;

    @SerializedName("game_union_type")
    public long q;

    @SerializedName("game_category_id")
    public long r;

    @SerializedName("game_tag_id")
    public long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("user_game_stats")
    public String f1344t;

    @IgnoreProtoFieldCheck
    @SerializedName("omni_cooperation_type")
    public int u;
    public final transient ReflectiveFlexDataNode v;

    @SerializedName("stage")
    public int w;

    @SerializedName("game_name")
    public String x;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.v;
    }

    public final int LIZ() {
        if (this.w >= GameStageType.NONE.getType()) {
            return this.w;
        }
        return this.d;
    }

    public final String getGameName() {
        String str = this.x;
        if (str != null && str.length() != 0) {
            return this.x;
        }
        return this.l;
    }

    public C0AED() {
        this.a = "";
        this.b = "";
        GameStageType gameStageType = GameStageType.NONE;
        this.d = gameStageType.getType();
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.l = "";
        this.f1343m = "";
        this.n = new ArrayList();
        this.o = "";
        this.p = "";
        this.q = GameUnionType.UNION_GAME.getType();
        this.v = new ReflectiveFlexDataNode(this);
        this.w = gameStageType.getType();
        this.x = "";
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
        C21247917yk c21247917yk13 = new C21247917yk("promote_instance_id", 10, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("android_package_name", 15, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk15 = new C21247917yk("game_union_type", 18, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk3, new C21247917yk("game_category_id", 16, c0a2z, null), c21247917yk15, new C21247917yk("user_game_stats", 20, c260390A2g, null), c21247917yk6, c21247917yk12, c21247917yk5, c21247917yk10, c21247917yk14, c21247917yk2, new C21247917yk("game_tag_id", 17, c0a2z, null), new C21247917yk("omni_cooperation_type", 21, c260330A2a, null), c21247917yk8, c21247917yk9, c21247917yk4, c21247917yk13, c21247917yk7, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AED.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SimpleGameInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        y = new C21247717yi(C0AED.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void LIZJ(int i) {
        this.w = i;
        this.d = i;
    }

    public final void LIZIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.x = value;
        this.l = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AED(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        GameStageType gameStageType = GameStageType.NONE;
        this.d = gameStageType.getType();
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.l = "";
        this.f1343m = "";
        this.n = new ArrayList();
        this.o = "";
        this.p = "";
        this.q = GameUnionType.UNION_GAME.getType();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.v = reflectiveFlexDataNode;
        this.w = gameStageType.getType();
        this.x = "";
        reflectiveFlexDataNode.initWith(reader, y);
        if (this.n == null) {
            this.n = new ArrayList();
        }
    }
}
