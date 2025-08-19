package com.bytedance.android.live.anchorlink.network.model;

import X.C0A2Z;
import X.C0AOO;
import X.C21247617yh;
import X.C21247817yj;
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

/* loaded from: classes51.dex */
public final class AnchorPermitData__ProtoDecoder implements IProtoDecoder<AnchorPermitData> {
    public static final C0AOO Companion;
    public static final InterfaceC21248117ym<AnchorPermitData> META;
    public static final InterfaceC21252217zR meta_access_key;
    public static final InterfaceC21252217zR meta_confluence_type;
    public static final InterfaceC21252217zR meta_from_room_id;
    public static final InterfaceC21252217zR meta_from_uid;
    public static final InterfaceC21252217zR meta_joinable;
    public static final InterfaceC21252217zR meta_link_mic_type;
    public static final InterfaceC21252217zR meta_rtc_app_id;
    public static final InterfaceC21252217zR meta_to_room_id;
    public static final InterfaceC21252217zR meta_to_uid;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AOO c0aoo = new C0AOO();
        Companion = c0aoo;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("access_key", 1, c260390A2g, null);
        meta_access_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("joinable", 3, C260360A2d.LIZJ, null);
        meta_joinable = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("confluence_type", 4, c260330A2a, null);
        meta_confluence_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rtc_app_id", 6, c260390A2g, null);
        meta_rtc_app_id = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("from_uid", 9, c0a2z, null);
        meta_from_uid = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("to_uid", 10, c0a2z, null);
        meta_to_uid = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("from_room_id", 11, c0a2z, null);
        meta_from_room_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("to_room_id", 12, c0a2z, null);
        meta_to_room_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("link_mic_type", 13, c260330A2a, null);
        meta_link_mic_type = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk, c21247917yk6, c21247917yk4, c21247917yk9, c21247917yk8, c21247917yk3, c21247917yk2, c21247917yk5};
        AnchorPermitData__ProtoDecoder$Companion$META$1 anchorPermitData__ProtoDecoder$Companion$META$1 = new AnchorPermitData__ProtoDecoder$Companion$META$1(c0aoo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.PermitResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(AnchorPermitData.class, c21247617yh, arrayList, arrayList2, anchorPermitData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorPermitData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOO.LIZ(flexDataNode);
    }
}
