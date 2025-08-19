package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.AsrContentQualityLevel;
import com.bytedance.android.live.base.model.message.SummaryShowState;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicAsrSummary")
/* renamed from: X.09w6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2573909w6 implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("summary")
    public String b;

    @SerializedName("quality_level")
    public int c;

    @SerializedName("show_state")
    public int d;

    @SerializedName("summary_id")
    public String e;

    @SerializedName("generate_time_stamp")
    public String f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2573909w6() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = AsrContentQualityLevel.AsrContentQualityLevelUnDefined.getValue();
        this.d = SummaryShowState.SummaryShowStateUnDefined.getValue();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("summary", 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("quality_level", 2, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("summary_id", 4, c260390A2g, null), new C21247917yk("show_state", 3, c260330A2a, null), new C21247917yk("generate_time_stamp", 5, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2573909w6.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicAsrSummary");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(C2573909w6.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2573909w6(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = AsrContentQualityLevel.AsrContentQualityLevelUnDefined.getValue();
        this.d = SummaryShowState.SummaryShowStateUnDefined.getValue();
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
