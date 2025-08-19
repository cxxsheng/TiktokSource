package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.UserGameStats")
/* renamed from: X.09rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2544109rI implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("user_active_status")
    public final int a;

    @SerializedName("user_history_pkg_status")
    public final int b;

    @SerializedName("is_should_install_activation_package")
    public final int c;
    public final transient ReflectiveFlexDataNode d;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2544109rI) {
            return CheckNpe.checkEqual(((C2544109rI) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserGameStats:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final int LIZJ() {
        return this.b;
    }

    public final int LIZLLL() {
        return this.c;
    }

    public C2544109rI() {
        this(0, 0, 0);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_active_status", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("user_history_pkg_status", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("is_should_install_activation_package", 3, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2544109rI.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.UserGameStats");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2544109rI.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2544109rI(ProtoReader reader) {
        this(0, 0, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public C2544109rI(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
