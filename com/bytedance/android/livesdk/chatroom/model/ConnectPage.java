package com.bytedance.android.livesdk.chatroom.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2489909iY;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.ConnectPage")
/* loaded from: classes51.dex */
public final class ConnectPage implements InterfaceC2508409lX {
    public static final C2489909iY Companion = new C2489909iY();
    public static final InterfaceC21248117ym<ConnectPage> META;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_type;
    public transient FlexDataNode dataNode;

    @SerializedName("schema")
    public String schema;

    @SerializedName("type")
    public int type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectPage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ConnectPage() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 3, C260390A2g.LIZJ, null);
        meta_schema = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ConnectPage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ConnectPage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ConnectPage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
