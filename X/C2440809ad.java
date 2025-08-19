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

@ProtoMessage("webcast.im.InteractionPlayAuthEventParam")
/* renamed from: X.09ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2440809ad implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("promote_game_id")
    public final String a;

    @SerializedName("game_name")
    public final String b;
    public final transient ReflectiveFlexDataNode c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2440809ad) {
            return CheckNpe.checkEqual(((C2440809ad) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractionPlayAuthEventParam:%s,%s", LIZ());
    }

    public C2440809ad() {
        this("", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_name", 2, c260390A2g, null), new C21247917yk("promote_game_id", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2440809ad.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractionPlayAuthEventParam");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2440809ad.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2440809ad(ProtoReader reader) {
        this("", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C2440809ad(String promoteGameId, String gameName) {
        Intrinsics.checkNotNullParameter(promoteGameId, "promoteGameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        this.a = promoteGameId;
        this.b = gameName;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
