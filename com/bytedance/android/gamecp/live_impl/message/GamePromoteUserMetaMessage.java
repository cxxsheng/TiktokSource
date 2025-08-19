package com.bytedance.android.gamecp.live_impl.message;

import X.AbstractC2572609vt;
import X.C09WA;
import X.C09YQ;
import X.C09YR;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GameCPUserRoomMetaMessage")
/* loaded from: classes51.dex */
public final class GamePromoteUserMetaMessage extends AbstractC2572609vt implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("oper")
    public long a;

    @SerializedName("user_introduce_card_status")
    public final C09WA b;

    @SerializedName("user_gift_status")
    public final List<C09YR> c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 6003;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_GAME_PROMOTE;
    }

    public GamePromoteUserMetaMessage() {
        this.b = new C09WA();
        this.c = new ArrayList();
        this.d = new ReflectiveFlexDataNode(this);
    }

    public final Map<String, C09YQ> LJIILJJIL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int size = this.c.size() - 1; -1 < size; size--) {
            C09YR c09yr = this.c.get(size);
            String str = c09yr.b;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put(str, c09yr);
        }
        return linkedHashMap;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("oper", 2, C0A2Z.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("user_gift_status", 4, new C1607280rop(new C21247617yh("webcast.im.UserGiftStatus")), AFLambdaS301S0000000_5.get$arr$(140)), new C21247917yk("user_introduce_card_status", 3, new C21247617yh("webcast.im.UserIntroduceCardStatus"), AFLambdaS301S0000000_5.get$arr$(141)), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(139)), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePromoteUserMetaMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameCPUserRoomMetaMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        e = new C21247717yi(GamePromoteUserMetaMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePromoteUserMetaMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = new C09WA();
        this.c = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
