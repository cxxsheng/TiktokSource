package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AE9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AE9 implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("type")
    public Integer a;

    @SerializedName("priority")
    public Integer b;

    @SerializedName("combine_type")
    public C0AE5 c;

    @SerializedName("card_display_info")
    public C263020ACj d;

    @SerializedName("mock_type")
    public Integer e;

    @SerializedName("anim_config")
    public C0A8N f;

    @SerializedName("is_preloading")
    public Boolean g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C0AE9() {
        this.a = 0;
        this.f = new C0A8N();
        this.g = Boolean.FALSE;
        this.h = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomRightCardArea(type=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", content=");
        C263020ACj c263020ACj = this.d;
        if (c263020ACj != null) {
            str = c263020ACj.j;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("priority", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("combine_type", 4, new C21247617yh("webcast.data.CombineType"), new AObjectS15S0000000_5(303));
        C21247917yk c21247917yk4 = new C21247917yk("card_display_info", 5, new C21247617yh("webcast.data.CardDisplayInfo"), new AObjectS15S0000000_5(307));
        C21247917yk c21247917yk5 = new C21247917yk("mock_type", 6, c260330A2a, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, new C21247917yk("is_preloading", 62, C260360A2d.LIZJ, null), new C21247917yk("anim_config", 61, new C21247617yh("webcast.data.AnimConfig"), new AObjectS15S0000000_5(309)), c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AE9.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BottomRightCardArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C0AE9.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AE9(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0;
        this.f = new C0A8N();
        this.g = Boolean.FALSE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
