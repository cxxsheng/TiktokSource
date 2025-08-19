package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C957870avO;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GiftExhibitionHomeStats__ProtoDecoder implements IProtoDecoder<GiftExhibitionHomeStats> {
    public static final C957870avO Companion;
    public static final InterfaceC21248117ym<GiftExhibitionHomeStats> META;
    public static final InterfaceC21252217zR meta_exhibition_entrance_url;
    public static final InterfaceC21252217zR meta_lighted_num;
    public static final InterfaceC21252217zR meta_unlighted_num;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957870avO c957870avO = new C957870avO();
        Companion = c957870avO;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("lighted_num", 1, c260330A2a, null);
        meta_lighted_num = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("unlighted_num", 2, c260330A2a, null);
        meta_unlighted_num = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("exhibition_entrance_url", 3, C260390A2g.LIZJ, null);
        meta_exhibition_entrance_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        GiftExhibitionHomeStats__ProtoDecoder$Companion$META$1 giftExhibitionHomeStats__ProtoDecoder$Companion$META$1 = new GiftExhibitionHomeStats__ProtoDecoder$Companion$META$1(c957870avO);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GiftExhibitionHomeStats");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(GiftExhibitionHomeStats.class, c21247617yh, arrayList, giftExhibitionHomeStats__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftExhibitionHomeStats decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957870avO.LIZ(flexDataNode);
    }
}
