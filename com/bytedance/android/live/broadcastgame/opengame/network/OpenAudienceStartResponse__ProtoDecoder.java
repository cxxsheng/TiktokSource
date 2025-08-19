package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C0A2Z;
import X.C1465910o8o;
import X.C1466770oAC;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenAudienceStartResponse__ProtoDecoder implements IProtoDecoder<C1465910o8o> {
    public static final C1466770oAC Companion;
    public static final InterfaceC21248117ym<C1465910o8o> META;
    public static final InterfaceC21252217zR meta_is_adult;
    public static final InterfaceC21252217zR meta_need_verify;
    public static final InterfaceC21252217zR meta_start_id;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1466770oAC c1466770oAC = new C1466770oAC();
        Companion = c1466770oAC;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_adult", 3, c0a2z, null);
        meta_is_adult = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("need_verify", 2, c0a2z, null);
        meta_need_verify = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("start_id", 1, c0a2z, null);
        meta_start_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        OpenAudienceStartResponse__ProtoDecoder$Companion$META$1 openAudienceStartResponse__ProtoDecoder$Companion$META$1 = new OpenAudienceStartResponse__ProtoDecoder$Companion$META$1(c1466770oAC);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.AudienceStartAppletResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1465910o8o.class, c21247617yh, arrayList, openAudienceStartResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1465910o8o decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1466770oAC.LIZ(flexDataNode);
    }
}
