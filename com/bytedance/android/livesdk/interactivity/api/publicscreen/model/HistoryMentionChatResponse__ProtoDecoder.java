package com.bytedance.android.livesdk.interactivity.api.publicscreen.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260290A1w;
import X.C260300A1x;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HistoryMentionChatResponse__ProtoDecoder implements IProtoDecoder<C260300A1x> {
    public static final C260290A1w Companion;
    public static final InterfaceC21248117ym<C260300A1x> META;
    public static final InterfaceC21252217zR meta_messages;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C260290A1w c260290A1w = new C260290A1w();
        Companion = c260290A1w;
        C21247917yk c21247917yk = new C21247917yk("messages", 1, new C1607280rop(new C21247617yh("webcast.im.Message")), AFLambdaS301S0000000_5.get$arr$(1098));
        meta_messages = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        HistoryMentionChatResponse__ProtoDecoder$Companion$META$1 historyMentionChatResponse__ProtoDecoder$Companion$META$1 = new HistoryMentionChatResponse__ProtoDecoder$Companion$META$1(c260290A1w);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.GetChatMentionMsgResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C260300A1x.class, c21247617yh, arrayList, historyMentionChatResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C260300A1x decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260290A1w.LIZ(flexDataNode);
    }
}
