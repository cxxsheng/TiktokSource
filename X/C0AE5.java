package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AE5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AE5 implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("area_type")
    public Integer a;

    @SerializedName("area_sub_type")
    public Integer b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public C0AE5() {
        this.a = 0;
        this.b = 0;
        this.c = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int iIntValue;
        Integer num = this.a;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue * 31;
        Integer num2 = this.b;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        return i + iIntValue2;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("area_sub_type", 2, c260330A2a, null), new C21247917yk("area_type", 1, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AE5.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CombineType");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C0AE5.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AE5(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 0;
        this.b = 0;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0AE5.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.CombineType");
        C0AE5 c0ae5 = (C0AE5) obj;
        if (Intrinsics.areEqual(this.a, c0ae5.a) && Intrinsics.areEqual(this.b, c0ae5.b)) {
            return true;
        }
        return false;
    }
}
