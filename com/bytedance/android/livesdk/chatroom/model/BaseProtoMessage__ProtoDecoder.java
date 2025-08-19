package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Y;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260260A1t;
import X.C260270A1u;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BaseProtoMessage__ProtoDecoder implements IProtoDecoder<C260270A1u> {
    public static final C260260A1t Companion;
    public static final InterfaceC21248117ym<C260270A1u> META;
    public static final InterfaceC21252217zR meta_message_extra;
    public static final InterfaceC21252217zR meta_method;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_offset;
    public static final InterfaceC21252217zR meta_payload;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C260260A1t c260260A1t = new C260260A1t();
        Companion = c260260A1t;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("method", 1, c260390A2g, null);
        meta_method = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("payload", 2, C0A2Y.LIZJ, null);
        meta_payload = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("msg_id", 3, c0a2z, null);
        meta_msg_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("msg_type", 4, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("offset", 5, c0a2z, null);
        meta_offset = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("message_extra", 9, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_message_extra = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk3};
        BaseProtoMessage__ProtoDecoder$Companion$META$1 baseProtoMessage__ProtoDecoder$Companion$META$1 = new BaseProtoMessage__ProtoDecoder$Companion$META$1(c260260A1t);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Message");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C260270A1u.class, c21247617yh, arrayList, baseProtoMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C260270A1u decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260260A1t.LIZ(flexDataNode);
    }
}
