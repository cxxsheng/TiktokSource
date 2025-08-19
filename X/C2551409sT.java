package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import com.bytedance.android.live.broadcast.model.AnchorChallengeStatus;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.interact.InteractChallenge")
/* renamed from: X.09sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2551409sT implements InterfaceC2508409lX {
    public static final C21247717yi l;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id")
    public Long b;

    @SerializedName("challenge_name")
    public String c;

    @SerializedName("challenge_icon")
    public String d;

    @SerializedName("challenge_desc")
    public String e;

    @SerializedName("challenging_count")
    public long f;

    @SerializedName("challenge_status")
    public int g;

    @SerializedName("heat_value")
    public long h;

    @SerializedName("resource_id")
    public String i;

    @SerializedName("interaction_plugin_type")
    public int j;

    @SerializedName("effect_id")
    public String k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public C2551409sT() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
        this.d = "";
        this.e = "";
        this.g = AnchorChallengeStatus.Unknown.ordinal();
        this.i = "";
        this.j = InteractTool.InteractionPluginType.Unknown.ordinal();
        this.k = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("challenge_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("challenge_icon", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("challenge_desc", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("challenging_count", 5, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("challenge_status", 6, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("heat_value", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("resource_id", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("interaction_plugin_type", 9, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("effect_id", 10, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk2, c21247917yk8, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk9, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2551409sT.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interact.InteractChallenge");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(C2551409sT.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2551409sT(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        this.d = "";
        this.e = "";
        this.g = AnchorChallengeStatus.Unknown.ordinal();
        this.i = "";
        this.j = InteractTool.InteractionPluginType.Unknown.ordinal();
        this.k = "";
        reflectiveFlexDataNode.initWith(reader, l);
    }
}
