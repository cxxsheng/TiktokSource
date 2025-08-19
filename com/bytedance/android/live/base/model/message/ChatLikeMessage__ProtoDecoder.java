package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2597509zu;
import X.C2597609zv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChatLikeMessage__ProtoDecoder implements IProtoDecoder<C2597609zv> {
    public static final C2597509zu Companion;
    public static final InterfaceC21248117ym<C2597609zv> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_total_msg_data;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2597509zu c2597509zu = new C2597509zu();
        Companion = c2597509zu;
        C21247917yk c21247917yk = new C21247917yk("total_msg_data", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.ChatLikeCount")), AFLambdaS301S0000000_5.get$arr$(239));
        meta_total_msg_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(238));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ChatLikeMessage__ProtoDecoder$Companion$META$1 chatLikeMessage__ProtoDecoder$Companion$META$1 = new ChatLikeMessage__ProtoDecoder$Companion$META$1(c2597509zu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChatLikeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2597609zv.class, c21247617yh, arrayList, chatLikeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2597609zv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2597509zu.LIZ(flexDataNode);
    }
}
