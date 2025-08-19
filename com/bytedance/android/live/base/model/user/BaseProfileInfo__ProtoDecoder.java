package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384341IFh;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class BaseProfileInfo__ProtoDecoder implements IProtoDecoder<BaseProfileInfo> {
    public static final C2384341IFh Companion;
    public static final InterfaceC21248117ym<BaseProfileInfo> META;
    public static final InterfaceC21252217zR meta_age;
    public static final InterfaceC21252217zR meta_avatar_large;
    public static final InterfaceC21252217zR meta_avatar_medium;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_city;
    public static final InterfaceC21252217zR meta_display_id;
    public static final InterfaceC21252217zR meta_gender;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_location_city;
    public static final InterfaceC21252217zR meta_mystery_man;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_poi_info;
    public static final InterfaceC21252217zR meta_remark_name;
    public static final InterfaceC21252217zR meta_saas_base_info;
    public static final InterfaceC21252217zR meta_school;
    public static final InterfaceC21252217zR meta_sec_uid;
    public static final InterfaceC21252217zR meta_secret;
    public static final InterfaceC21252217zR meta_signature;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C2384341IFh c2384341IFh = new C2384341IFh();
        Companion = c2384341IFh;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("nickname", 5, c260390A2g, null);
        meta_nickname = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("poi_info", 12, new C21247617yh("webcast.api.user.PoiInfo"), AFLambdaS320S0000000_22.get$arr$(161));
        meta_poi_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("signature", 7, c260390A2g, null);
        meta_signature = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sec_uid", 3, c260390A2g, null);
        meta_sec_uid = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("city", 11, c260390A2g, null);
        meta_city = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("location_city", 17, c260390A2g, null);
        meta_location_city = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("age", 15, c260330A2a, null);
        meta_age = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("school", 16, c260390A2g, null);
        meta_school = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("gender", 6, c260330A2a, null);
        meta_gender = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("display_id", 4, c260390A2g, null);
        meta_display_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("avatar_thumb", 8, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(27));
        meta_avatar_thumb = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("avatar_medium", 9, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(26));
        meta_avatar_medium = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("avatar_large", 10, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(25));
        meta_avatar_large = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("id_str", 2, c260390A2g, null);
        meta_id_str = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("secret", 13, c260330A2a, null);
        meta_secret = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("remark_name", 14, c260390A2g, null);
        meta_remark_name = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("mystery_man", 18, c260330A2a, null);
        meta_mystery_man = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("saas_base_info", 20, new C21247617yh("webcast.api.user.SaasBaseInfo"), AFLambdaS320S0000000_22.get$arr$(162));
        meta_saas_base_info = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk12, c21247917yk4, c21247917yk9, c21247917yk3, c21247917yk5, c21247917yk10, c21247917yk11, c21247917yk17, c21247917yk15, c21247917yk13, c21247917yk2, c21247917yk8, c21247917yk6, c21247917yk14, c21247917yk18, c21247917yk, c21247917yk16, c21247917yk7};
        BaseProfileInfo__ProtoDecoder$Companion$META$1 baseProfileInfo__ProtoDecoder$Companion$META$1 = new BaseProfileInfo__ProtoDecoder$Companion$META$1(c2384341IFh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.BaseInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        META = new C21247817yj(BaseProfileInfo.class, c21247617yh, arrayList, arrayList2, baseProfileInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BaseProfileInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384341IFh.LIZ(flexDataNode);
    }
}
