package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266600AQd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiInfo__ProtoDecoder implements IProtoDecoder<PoiInfo> {
    public static final C266600AQd Companion;
    public static final InterfaceC21248117ym<PoiInfo> META;
    public static final InterfaceC21252217zR meta_follower_count_permission;
    public static final InterfaceC21252217zR meta_is_poi_enabled;
    public static final InterfaceC21252217zR meta_poi_id;
    public static final InterfaceC21252217zR meta_poi_id_str;
    public static final InterfaceC21252217zR meta_poi_name;
    public static final InterfaceC21252217zR meta_white_user_permission;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266600AQd c266600AQd = new C266600AQd();
        Companion = c266600AQd;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("poi_id_str", 4, c260390A2g, null);
        meta_poi_id_str = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("white_user_permission", 6, c0a2z, null);
        meta_white_user_permission = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("poi_id", 2, c0a2z, null);
        meta_poi_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_poi_enabled", 1, C260360A2d.LIZJ, null);
        meta_is_poi_enabled = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("poi_name", 3, c260390A2g, null);
        meta_poi_name = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("follower_count_permission", 5, c0a2z, null);
        meta_follower_count_permission = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk3};
        PoiInfo__ProtoDecoder$Companion$META$1 poiInfo__ProtoDecoder$Companion$META$1 = new PoiInfo__ProtoDecoder$Companion$META$1(c266600AQd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.PoiInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(PoiInfo.class, c21247617yh, arrayList, poiInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PoiInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266600AQd.LIZ(flexDataNode);
    }
}
