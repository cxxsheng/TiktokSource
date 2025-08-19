package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C954760aqN;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfilePoiInfo__ProtoDecoder implements IProtoDecoder<ProfilePoiInfo> {
    public static final C954760aqN Companion;
    public static final InterfaceC21248117ym<ProfilePoiInfo> META;
    public static final InterfaceC21252217zR meta_city;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_is_poi_enabled;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_poi_id;
    public static final InterfaceC21252217zR meta_poi_id_str;
    public static final InterfaceC21252217zR meta_poi_name;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954760aqN c954760aqN = new C954760aqN();
        Companion = c954760aqN;
        C21247917yk c21247917yk = new C21247917yk("is_poi_enabled", 1, C260360A2d.LIZJ, null);
        meta_is_poi_enabled = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("poi_id", 2, C0A2Z.LIZJ, null);
        meta_poi_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("poi_name", 3, c260390A2g, null);
        meta_poi_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("poi_id_str", 4, c260390A2g, null);
        meta_poi_id_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, c260390A2g, null);
        meta_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("city", 6, c260390A2g, null);
        meta_city = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("jump_schema", 8, c260390A2g, null);
        meta_jump_schema = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(271));
        meta_icon = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk8, c21247917yk2, c21247917yk5};
        ProfilePoiInfo__ProtoDecoder$Companion$META$1 profilePoiInfo__ProtoDecoder$Companion$META$1 = new ProfilePoiInfo__ProtoDecoder$Companion$META$1(c954760aqN);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.PoiInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(ProfilePoiInfo.class, c21247617yh, arrayList, profilePoiInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfilePoiInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954760aqN.LIZ(flexDataNode);
    }
}
