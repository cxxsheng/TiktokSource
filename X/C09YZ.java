package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.BroadcastInfo")
/* renamed from: X.09YZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09YZ implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("type")
    public int a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public C09YZ() {
        this(0, "");
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("type", 1, C260330A2a.LIZJ, null), new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C09YZ.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BroadcastInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C09YZ.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C09YZ(ProtoReader reader) {
        this(0, "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C09YZ(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = i;
        this.b = content;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
