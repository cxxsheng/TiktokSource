package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C957270auQ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileFansClub__ProtoDecoder implements IProtoDecoder<ProfileFansClub> {
    public static final C957270auQ Companion;
    public static final InterfaceC21248117ym<ProfileFansClub> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_prefer_data;
    public static final InterfaceC21252217zR meta_total_fans_count;
    public static final InterfaceC21252217zR meta_total_fans_count_str;
    public static final InterfaceC21252217zR meta_total_fans_count_substr;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957270auQ c957270auQ = new C957270auQ();
        Companion = c957270auQ;
        C21247917yk c21247917yk = new C21247917yk("data", 2, new C21247617yh("webcast.api.user.FansClub.FansClubData"), AFLambdaS320S0000000_22.get$arr$(257));
        meta_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("total_fans_count", 1, C0A2Z.LIZJ, null);
        meta_total_fans_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("prefer_data", 3, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.api.user.FansClub.FansClubData")), AFLambdaS320S0000000_22.get$arr$(258));
        meta_prefer_data = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("total_fans_count_str", 4, c260390A2g, null);
        meta_total_fans_count_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total_fans_count_substr", 5, c260390A2g, null);
        meta_total_fans_count_substr = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4};
        ProfileFansClub__ProtoDecoder$Companion$META$1 profileFansClub__ProtoDecoder$Companion$META$1 = new ProfileFansClub__ProtoDecoder$Companion$META$1(c957270auQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.FansClub");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ProfileFansClub.class, c21247617yh, arrayList, profileFansClub__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileFansClub decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957270auQ.LIZ(flexDataNode);
    }
}
