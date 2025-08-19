package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1583590rCc;
import X.C1583600rCd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FrequentChatInfo__ProtoDecoder implements IProtoDecoder<C1583600rCd> {
    public static final C1583590rCc Companion;
    public static final InterfaceC21248117ym<C1583600rCd> META;
    public static final InterfaceC21252217zR meta_describe_text;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583590rCc c1583590rCc = new C1583590rCc();
        Companion = c1583590rCc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("describe_text", 2, c260390A2g, null);
        meta_describe_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        FrequentChatInfo__ProtoDecoder$Companion$META$1 frequentChatInfo__ProtoDecoder$Companion$META$1 = new FrequentChatInfo__ProtoDecoder$Companion$META$1(c1583590rCc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FrequentlyChatInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1583600rCd.class, c21247617yh, arrayList, frequentChatInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1583600rCd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583590rCc.LIZ(flexDataNode);
    }
}
