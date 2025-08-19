package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A1S, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1S implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_id")
    public long b;

    @SerializedName("init_source")
    public int c;

    @SerializedName(Scene.SCENE_SERVICE)
    public int d;

    @SerializedName("ui_layout")
    public int e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0A1S(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C0A1S() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkerInitChatRoomContent(roomId=");
        sb.append(this.b);
        sb.append(", initSource=");
        sb.append(this.c);
        sb.append(", scene=");
        sb.append(this.d);
        sb.append(", uiLayout=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, C0A2Z.LIZJ, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("init_source", 3, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk(Scene.SCENE_SERVICE, 2, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("ui_layout", 4, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0A1S.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerInitChatRoomContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C0A1S.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
