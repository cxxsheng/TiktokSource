package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C957260auP;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ActionConfigs__ProtoDecoder implements IProtoDecoder<ActionConfigs> {
    public static final C957260auP Companion;
    public static final InterfaceC21248117ym<ActionConfigs> META;
    public static final InterfaceC21252217zR meta_entrances;
    public static final InterfaceC21252217zR meta_flash_shopping;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957260auP c957260auP = new C957260auP();
        Companion = c957260auP;
        C21247917yk c21247917yk = new C21247917yk("entrances", 1, new C1607280rop(new C21247617yh("webcast.api.user.ActionConfig")), AFLambdaS320S0000000_22.get$arr$(155));
        meta_entrances = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("flash_shopping", 2, new C21247617yh("webcast.api.user.ActionConfig"), AFLambdaS320S0000000_22.get$arr$(156));
        meta_flash_shopping = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ActionConfigs__ProtoDecoder$Companion$META$1 actionConfigs__ProtoDecoder$Companion$META$1 = new ActionConfigs__ProtoDecoder$Companion$META$1(c957260auP);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ActionConfigs");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ActionConfigs.class, c21247617yh, arrayList, actionConfigs__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActionConfigs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957260auP.LIZ(flexDataNode);
    }
}
