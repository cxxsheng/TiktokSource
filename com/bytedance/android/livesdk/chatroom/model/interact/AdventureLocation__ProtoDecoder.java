package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AM5;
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

/* loaded from: classes51.dex */
public final class AdventureLocation__ProtoDecoder implements IProtoDecoder<AdventureLocation> {
    public static final C0AM5 Companion;
    public static final InterfaceC21248117ym<AdventureLocation> META;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM5 c0am5 = new C0AM5();
        Companion = c0am5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("x", 1, c0a2z, null);
        meta_x = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("y", 2, c0a2z, null);
        meta_y = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AdventureLocation__ProtoDecoder$Companion$META$1 adventureLocation__ProtoDecoder$Companion$META$1 = new AdventureLocation__ProtoDecoder$Companion$META$1(c0am5);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventureLocation");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AdventureLocation.class, c21247617yh, arrayList, adventureLocation__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventureLocation decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM5.LIZ(flexDataNode);
    }
}
