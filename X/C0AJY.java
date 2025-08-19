package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AJY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJY implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("red")
    public int a;

    @SerializedName("green")
    public int b;

    @SerializedName("blue")
    public int c;
    public final transient ReflectiveFlexDataNode d;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AJY) {
            return CheckNpe.checkEqual(((C0AJY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoColor:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.c;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public final int LIZLLL() {
        return this.a;
    }

    public C0AJY() {
        this(0, 0, 0);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("red", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("green", 2, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("blue", 3, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AJY.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvAtmosphereVideoFrameColorData.Color");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C0AJY.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AJY(ProtoReader reader) {
        this(0, 0, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public C0AJY(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
