package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265340ALh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerInfo__ProtoDecoder implements IProtoDecoder<LinkerInfo> {
    public static final C265340ALh Companion;
    public static final InterfaceC21248117ym<LinkerInfo> META;
    public static final InterfaceC21252217zR meta_linked_users;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265340ALh c265340ALh = new C265340ALh();
        Companion = c265340ALh;
        C21247917yk c21247917yk = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.RivalExtraInfo.LinkerInfo.UserInfo")), AFLambdaS301S0000000_5.get$arr$(739));
        meta_linked_users = c21247917yk;
        LinkerInfo__ProtoDecoder$Companion$META$1 linkerInfo__ProtoDecoder$Companion$META$1 = new LinkerInfo__ProtoDecoder$Companion$META$1(c265340ALh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RivalExtraInfo.LinkerInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkerInfo.class, c21247617yh, arrayList, arrayList2, linkerInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265340ALh.LIZ(flexDataNode);
    }
}
