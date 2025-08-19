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

@ProtoMessage("webcast.api.feed.RoomEnterBackendResponse.RoomEnterBackendData")
/* renamed from: X.09mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2515909mk implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("feed_slide_guide")
    public boolean b;

    @SerializedName("feed_slide_guide_display_time")
    public int c;

    @SerializedName("feed_slide_guide_text")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2515909mk(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2515909mk() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("feed_slide_guide", 1, C260360A2d.LIZJ, null), new C21247917yk("feed_slide_guide_display_time", 2, C260330A2a.LIZJ, null), new C21247917yk("feed_slide_guide_text", 5, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2515909mk.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.RoomEnterBackendResponse.RoomEnterBackendData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2515909mk.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
