package com.bytedance.android.gamecp.host_api.im;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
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
/* loaded from: classes51.dex */
public final class InteractionPlayAuthEventParam implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("game_name")
    public final String gameName;

    @SerializedName("promote_game_id")
    public final String promoteGameId;

    public final Object[] LIZ() {
        return new Object[]{this.promoteGameId, this.gameName};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InteractionPlayAuthEventParam) {
            return CheckNpe.checkEqual(((InteractionPlayAuthEventParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractionPlayAuthEventParam:%s,%s", LIZ());
    }

    public InteractionPlayAuthEventParam() {
        this("", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_name", 2, c260390A2g, null), new C21247917yk("promote_game_id", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractionPlayAuthEventParam.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractionPlayAuthEventParam");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        b = new C21247717yi(InteractionPlayAuthEventParam.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractionPlayAuthEventParam(ProtoReader reader) {
        this("", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
    }

    public InteractionPlayAuthEventParam(String promoteGameId, String gameName) {
        Intrinsics.checkNotNullParameter(promoteGameId, "promoteGameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        this.promoteGameId = promoteGameId;
        this.gameName = gameName;
        this.a = new ReflectiveFlexDataNode(this);
    }
}
