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

@ProtoMessage("webcast.im.VenueInfo")
/* renamed from: X.09hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2483509hW implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("stage")
    public int a;

    @SerializedName("target_time")
    public long b;

    @SerializedName("current_time")
    public long c;

    @SerializedName("room_id")
    public String d;

    @SerializedName("polling_interval")
    public long e;

    @SerializedName("update_time")
    public long f;

    @SerializedName("distribute_time")
    public long g;
    public final transient ReflectiveFlexDataNode h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2483509hW(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C2483509hW() {
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("stage", 1, C260330A2a.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("target_time", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("current_time", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("room_id", 4, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("polling_interval", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("update_time", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("distribute_time", 7, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2483509hW.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VenueInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2483509hW.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
