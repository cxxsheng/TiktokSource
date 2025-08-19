package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2508109lU implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("default_target_score")
    public long b;

    @SerializedName("target_score_list")
    public List<Long> c;

    @SerializedName("disable_target_score_list")
    public boolean d;

    @SerializedName("anchor_involved")
    public boolean e;

    @SerializedName("disable_anchor_involved")
    public boolean f;

    @SerializedName("once_opened")
    public boolean g;

    @SerializedName("dress_id")
    public String h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2508109lU() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 100L;
        this.c = new ArrayList();
        this.h = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("default_target_score", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("target_score_list", 2, new C1607280rop(c0a2z), null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("disable_target_score_list", 3, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("anchor_involved", 4, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("disable_anchor_involved", 5, c260360A2d, null);
        C21247917yk c21247917yk6 = new C21247917yk("once_opened", 6, c260360A2d, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4, new C21247917yk("dress_id", 9, C260390A2g.LIZJ, null), c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2508109lU.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StarWishConfigContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2508109lU.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2508109lU(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 100L;
        this.c = new ArrayList();
        this.h = "";
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
