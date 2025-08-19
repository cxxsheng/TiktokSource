package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ReplaySetting")
/* renamed from: X.0o54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463590o54 implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("replay_enabled")
    public boolean a;

    @SerializedName("replay_auto_post")
    public boolean b;

    @SerializedName("replay_sync_xitou")
    public boolean c;

    @IgnoreProtoFieldCheck
    @SerializedName("replay_sync_product")
    public boolean d;

    @IgnoreProtoFieldCheck
    @SerializedName("replay_product_exposit")
    public boolean e;

    @IgnoreProtoFieldCheck
    @SerializedName("realtime_replay_enabled")
    public boolean f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1463590o54(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public C1463590o54() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("replay_enabled", 1, c260360A2d, null);
        C21247917yk c21247917yk2 = new C21247917yk("replay_auto_post", 2, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("replay_product_exposit", 5, c260360A2d, null), new C21247917yk("realtime_replay_enabled", 6, c260360A2d, null), new C21247917yk("replay_sync_xitou", 3, c260360A2d, null), c21247917yk2, new C21247917yk("replay_sync_product", 4, c260360A2d, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C1463590o54.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ReplaySetting");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(C1463590o54.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
