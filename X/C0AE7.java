package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AE7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AE7 implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("domain")
    public Integer a;

    @SerializedName("type")
    public Integer b;

    @SerializedName("priority")
    public Integer c;

    @SerializedName("combine_type")
    public C0AE5 d;

    @SerializedName("card_display_info")
    public C263000ACh e;

    @SerializedName("mock_type")
    public Integer f;

    @SerializedName("anim_config")
    public C0A8N g;

    @SerializedName("is_preloading")
    public Boolean h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public C0AE7() {
        this.a = 0;
        this.b = 0;
        this.g = new C0A8N();
        this.h = Boolean.FALSE;
        this.i = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        String dslData;
        LiveDSLModel liveDSLModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonCardArea(type=");
        sb.append(this.b);
        sb.append(", priority=");
        sb.append(this.c);
        sb.append(", content=");
        C263000ACh c263000ACh = this.e;
        if (c263000ACh != null && (liveDSLModel = c263000ACh.b) != null) {
            dslData = liveDSLModel.getDslData();
        } else {
            dslData = null;
        }
        sb.append(dslData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("domain", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("priority", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("combine_type", 5, new C21247617yh("webcast.data.CombineType"), new AObjectS15S0000000_5(255));
        C21247917yk c21247917yk5 = new C21247917yk("card_display_info", 10, new C21247617yh("webcast.data.CommonCardDisplayInfo"), new AObjectS15S0000000_5(262));
        C21247917yk c21247917yk6 = new C21247917yk("mock_type", 6, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, new C21247917yk("is_preloading", 62, C260360A2d.LIZJ, null), c21247917yk, new C21247917yk("anim_config", 61, new C21247617yh("webcast.data.AnimConfig"), new AObjectS15S0000000_5(267)), c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AE7.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommonCardArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C0AE7.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AE7(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0;
        this.b = 0;
        this.g = new C0A8N();
        this.h = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
