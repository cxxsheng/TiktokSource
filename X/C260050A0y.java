package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260050A0y implements InterfaceC2508409lX {
    public static final C21247717yi n;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("type")
    public Long b;

    @SerializedName("biz_scene")
    public String c;

    @SerializedName("display_text")
    public IText d;

    @SerializedName("scene_id")
    public Long e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> f;

    @SerializedName("area_priority_config")
    public C2430809Xr g;

    @SerializedName("show_duration_ms")
    public Long h;

    @SerializedName("triggers")
    public List<C2489709iW> i;

    @SerializedName("anim_type")
    public Long j;

    @SerializedName("same_type_pk_strategy")
    public C2445809bR k;

    @SerializedName("schema")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("operate")
    public Long f1337m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C260050A0y() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 0L;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("biz_scene", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 3, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(256));
        C21247917yk c21247917yk4 = new C21247917yk("scene_id", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk6 = new C21247917yk("area_priority_config", 6, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), new AObjectS15S0000000_5(263));
        C21247917yk c21247917yk7 = new C21247917yk("show_duration_ms", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("triggers", 8, new C1607280rop(new C21247617yh("webcast.data.HighlightAreaContainer.Trigger")), new AObjectS15S0000000_5(268));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 12, c260390A2g, null), new C21247917yk("operate", 13, c0a2z, null), c21247917yk2, c21247917yk7, c21247917yk5, c21247917yk6, new C21247917yk("anim_type", 9, c0a2z, null), c21247917yk4, c21247917yk, c21247917yk8, c21247917yk3, new C21247917yk("same_type_pk_strategy", 10, new C21247617yh("webcast.data.SameTypePKStrategy"), new AObjectS15S0000000_5(271))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C260050A0y.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.HighlightAreaContainer");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        n = new C21247717yi(C260050A0y.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C260050A0y(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 0L;
        reflectiveFlexDataNode.initWith(reader, n);
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        if (this.i == null) {
            this.i = new ArrayList();
        }
    }
}
