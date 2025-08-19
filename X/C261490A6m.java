package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261490A6m implements InterfaceC2508409lX {
    public static final C21247717yi d;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("is_personalized")
    public Boolean b;

    @SerializedName("fold_type")
    public Long c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C261490A6m() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = Boolean.FALSE;
        this.c = 0L;
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("fold_type", 2, C0A2Z.LIZJ, null), new C21247917yk("is_personalized", 1, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C261490A6m.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PersonalizedDisplayInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C261490A6m.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C261490A6m(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = Boolean.FALSE;
        this.c = 0L;
        reflectiveFlexDataNode.initWith(reader, d);
    }
}
