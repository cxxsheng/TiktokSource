package com.bytedance.android.livesdk.interactivity.api.quickcomment;

import X.C1576720r1X;
import X.C1579730r6O;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class QuickChatSyncData__ProtoDecoder implements IProtoDecoder<C1576720r1X> {
    public static final C1579730r6O Companion;
    public static final InterfaceC21248117ym<C1576720r1X> META;
    public static final InterfaceC21252217zR meta_chat_support_type;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_fast_chat;
    public static final InterfaceC21252217zR meta_fast_chat_switch;
    public static final InterfaceC21252217zR meta_hint;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1579730r6O c1579730r6O = new C1579730r6O();
        Companion = c1579730r6O;
        C21247917yk c21247917yk = new C21247917yk("fast_chat_switch", 6, C260360A2d.LIZJ, null);
        meta_fast_chat_switch = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("chat_support_type", 1, C260330A2a.LIZJ, null);
        meta_chat_support_type = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("hint", 4, c260390A2g, null);
        meta_hint = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("fast_chat", 3, new C1607280rop(c260390A2g), null);
        meta_fast_chat = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("toast", 2, c260390A2g, null);
        meta_toast = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("color", 5, c260390A2g, null);
        meta_color = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        QuickChatSyncData__ProtoDecoder$Companion$META$1 quickChatSyncData__ProtoDecoder$Companion$META$1 = new QuickChatSyncData__ProtoDecoder$Companion$META$1(c1579730r6O);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FastChatSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C1576720r1X.class, c21247617yh, arrayList, quickChatSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1576720r1X decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579730r6O.LIZ(flexDataNode);
    }
}
