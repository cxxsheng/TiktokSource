package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.PcDeviceInfo")
/* renamed from: X.09mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2517009mv implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("web_id")
    public Long b;

    @SerializedName("device_name")
    public String c;

    @SerializedName("system_name")
    public String d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2517009mv() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
        this.d = "";
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        Long l = this.b;
        int iHashCode3 = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.c;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.d;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        }
        return i2 + iHashCode3;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("web_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("device_name", 2, c260390A2g, null), new C21247917yk("system_name", 3, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2517009mv.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PcDeviceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2517009mv.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2517009mv(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        this.d = "";
        reflectiveFlexDataNode.initWith(reader, e);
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
        if (!Intrinsics.areEqual(C2517009mv.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.castscreen.castscreenapi.model.PcDeviceInfo");
        C2517009mv c2517009mv = (C2517009mv) obj;
        if (Intrinsics.areEqual(this.b, c2517009mv.b) && Intrinsics.areEqual(this.c, c2517009mv.c) && Intrinsics.areEqual(this.d, c2517009mv.d)) {
            return true;
        }
        return false;
    }
}
