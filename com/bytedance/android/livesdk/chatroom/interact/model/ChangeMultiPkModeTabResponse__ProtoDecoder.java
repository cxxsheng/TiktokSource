package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C266960ARn;
import X.C266970ARo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChangeMultiPkModeTabResponse__ProtoDecoder implements IProtoDecoder<C266970ARo> {
    public static final C266960ARn Companion;
    public static final InterfaceC21248117ym<C266970ARo> META;
    public static final InterfaceC21252217zR meta_multi_pk_mode_info;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266960ARn c266960ARn = new C266960ARn();
        Companion = c266960ARn;
        C21247917yk c21247917yk = new C21247917yk("multi_pk_mode_info", 1, new C21247617yh("webcast.data.MultiPKModeInfo"), AFLambdaS301S0000000_5.get$arr$(733));
        meta_multi_pk_mode_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ChangeMultiPkModeTabResponse__ProtoDecoder$Companion$META$1 changeMultiPkModeTabResponse__ProtoDecoder$Companion$META$1 = new ChangeMultiPkModeTabResponse__ProtoDecoder$Companion$META$1(c266960ARn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ChangeMultiPKModeTabResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C266970ARo.class, c21247617yh, arrayList, changeMultiPkModeTabResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266970ARo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266960ARn.LIZ(flexDataNode);
    }
}
