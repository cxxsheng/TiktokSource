package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.game.api.ConfigExtraResponse.Data")
/* renamed from: X.09gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2478709gk implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("game_id")
    public long a;

    @SerializedName("config_extra")
    public String b;
    public List<String> c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2478709gk() {
        this(0L, "");
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("config_extra", 3, C260390A2g.LIZJ, null), new C21247917yk("game_id", 1, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2478709gk.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game.api.ConfigExtraResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        e = new C21247717yi(C2478709gk.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2478709gk(ProtoReader reader) {
        this(0L, "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public C2478709gk(long j, String tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.a = j;
        this.b = tags;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
