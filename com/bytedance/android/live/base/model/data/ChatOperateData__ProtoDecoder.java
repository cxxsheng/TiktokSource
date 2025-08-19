package com.bytedance.android.live.base.model.data;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2587409yH;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChatOperateData__ProtoDecoder implements IProtoDecoder<ChatOperateData> {
    public static final C2587409yH Companion;
    public static final InterfaceC21248117ym<ChatOperateData> META;
    public static final InterfaceC21252217zR meta_like_status;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2587409yH c2587409yH = new C2587409yH();
        Companion = c2587409yH;
        C21247917yk c21247917yk = new C21247917yk("like_status", 1, C0A2Z.LIZJ, null);
        meta_like_status = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ChatOperateData__ProtoDecoder$Companion$META$1 chatOperateData__ProtoDecoder$Companion$META$1 = new ChatOperateData__ProtoDecoder$Companion$META$1(c2587409yH);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.GetChatOperateResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ChatOperateData.class, c21247617yh, arrayList, chatOperateData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ChatOperateData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2587409yH.LIZ(flexDataNode);
    }
}
