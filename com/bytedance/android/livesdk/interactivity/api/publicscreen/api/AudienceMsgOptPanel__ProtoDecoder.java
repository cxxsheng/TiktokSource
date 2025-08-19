package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1583460rCP;
import X.C1583490rCS;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudienceMsgOptPanel__ProtoDecoder implements IProtoDecoder<C1583490rCS> {
    public static final C1583460rCP Companion;
    public static final InterfaceC21248117ym<C1583490rCS> META;
    public static final InterfaceC21252217zR meta_item_list;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583460rCP c1583460rCP = new C1583460rCP();
        Companion = c1583460rCP;
        C21247917yk c21247917yk = new C21247917yk("item_list", 1, new C1607280rop(new C21247617yh("webcast.data.AudienceMsgOptPanel.OptItem")), AFLambdaS330S0000000_32.get$arr$(260));
        meta_item_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AudienceMsgOptPanel__ProtoDecoder$Companion$META$1 audienceMsgOptPanel__ProtoDecoder$Companion$META$1 = new AudienceMsgOptPanel__ProtoDecoder$Companion$META$1(c1583460rCP);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MsgOptPanel");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1583490rCS.class, c21247617yh, arrayList, audienceMsgOptPanel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1583490rCS decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583460rCP.LIZ(flexDataNode);
    }
}
