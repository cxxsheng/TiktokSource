package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1583500rCT;
import X.C1607280rop;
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

/* loaded from: classes27.dex */
public final class FusionEmojiBanList__ProtoDecoder implements IProtoDecoder<FusionEmojiBanList> {
    public static final C1583500rCT Companion;
    public static final InterfaceC21248117ym<FusionEmojiBanList> META;
    public static final InterfaceC21252217zR meta_ban_list;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583500rCT c1583500rCT = new C1583500rCT();
        Companion = c1583500rCT;
        C21247917yk c21247917yk = new C21247917yk("ban_list", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_ban_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        FusionEmojiBanList__ProtoDecoder$Companion$META$1 fusionEmojiBanList__ProtoDecoder$Companion$META$1 = new FusionEmojiBanList__ProtoDecoder$Companion$META$1(c1583500rCT);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FusionEmojiBanList");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(FusionEmojiBanList.class, c21247617yh, arrayList, fusionEmojiBanList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FusionEmojiBanList decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583500rCT.LIZ(flexDataNode);
    }
}
