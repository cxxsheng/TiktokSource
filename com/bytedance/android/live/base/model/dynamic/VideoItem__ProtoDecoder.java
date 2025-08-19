package com.bytedance.android.live.base.model.dynamic;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384471IFu;
import X.C2384481IFv;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class VideoItem__ProtoDecoder implements IProtoDecoder<C2384481IFv> {
    public static final C2384471IFu Companion;
    public static final InterfaceC21248117ym<C2384481IFv> META;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_fragment_id;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_paid_live_type;
    public static final InterfaceC21252217zR meta_play_number;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2384471IFu c2384471IFu = new C2384471IFu();
        Companion = c2384471IFu;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c0a2z, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cover", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(18));
        meta_cover = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fragment_id", 3, c0a2z, null);
        meta_fragment_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_id", 4, c0a2z, null);
        meta_item_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("play_number", 6, c0a2z, null);
        meta_play_number = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("duration", 7, c0a2z, null);
        meta_duration = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("paid_live_type", 8, C260330A2a.LIZJ, null);
        meta_paid_live_type = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk8};
        VideoItem__ProtoDecoder$Companion$META$1 videoItem__ProtoDecoder$Companion$META$1 = new VideoItem__ProtoDecoder$Companion$META$1(c2384471IFu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.moment.VideoFragment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C2384481IFv.class, c21247617yh, arrayList, videoItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2384481IFv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384471IFu.LIZ(flexDataNode);
    }
}
