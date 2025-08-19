package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C266980ARp;
import X.C266990ARq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChangeMultiPkTeamResponse__ProtoDecoder implements IProtoDecoder<C266990ARq> {
    public static final C266980ARp Companion;
    public static final InterfaceC21248117ym<C266990ARq> META;
    public static final InterfaceC21252217zR meta_multi_pk_mode_info;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266980ARp c266980ARp = new C266980ARp();
        Companion = c266980ARp;
        C21247917yk c21247917yk = new C21247917yk("multi_pk_mode_info", 1, new C21247617yh("webcast.data.MultiPKModeInfo"), AFLambdaS301S0000000_5.get$arr$(734));
        meta_multi_pk_mode_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ChangeMultiPkTeamResponse__ProtoDecoder$Companion$META$1 changeMultiPkTeamResponse__ProtoDecoder$Companion$META$1 = new ChangeMultiPkTeamResponse__ProtoDecoder$Companion$META$1(c266980ARp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ChangeMultiPKTeamResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C266990ARq.class, c21247617yh, arrayList, changeMultiPkTeamResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266990ARq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266980ARp.LIZ(flexDataNode);
    }
}
