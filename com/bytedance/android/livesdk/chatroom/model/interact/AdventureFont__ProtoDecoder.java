package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0ALO;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdventureFont__ProtoDecoder implements IProtoDecoder<AdventureFont> {
    public static final C0ALO Companion;
    public static final InterfaceC21248117ym<AdventureFont> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALO c0alo = new C0ALO();
        Companion = c0alo;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("color", 2, c260390A2g, null);
        meta_color = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AdventureFont__ProtoDecoder$Companion$META$1 adventureFont__ProtoDecoder$Companion$META$1 = new AdventureFont__ProtoDecoder$Companion$META$1(c0alo);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventurFont");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(AdventureFont.class, c21247617yh, arrayList, arrayList2, adventureFont__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventureFont decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALO.LIZ(flexDataNode);
    }
}
