package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266940ARl;
import X.C266950ARm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameGiftItem__ProtoDecoder implements IProtoDecoder<C266950ARm> {
    public static final C266940ARl Companion;
    public static final InterfaceC21248117ym<C266950ARm> META;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_rank_list_url;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266940ARl c266940ARl = new C266940ARl();
        Companion = c266940ARl;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, C0A2Z.LIZJ, null);
        meta_gift_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank_list_url", 2, C260390A2g.LIZJ, null);
        meta_rank_list_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        GameGiftItem__ProtoDecoder$Companion$META$1 gameGiftItem__ProtoDecoder$Companion$META$1 = new GameGiftItem__ProtoDecoder$Companion$META$1(c266940ARl);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GameGiftInfoItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C266950ARm.class, c21247617yh, arrayList, gameGiftItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266950ARm decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266940ARl.LIZ(flexDataNode);
    }
}
