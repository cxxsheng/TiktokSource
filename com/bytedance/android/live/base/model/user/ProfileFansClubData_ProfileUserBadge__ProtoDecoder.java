package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C956940att;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileFansClubData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileFansClubData_ProfileUserBadge__ProtoDecoder implements IProtoDecoder<ProfileFansClubData.ProfileUserBadge> {
    public static final C956940att Companion;
    public static final InterfaceC21248117ym<ProfileFansClubData.ProfileUserBadge> META;
    public static final InterfaceC21252217zR meta_icons;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956940att c956940att = new C956940att();
        Companion = c956940att;
        C21247917yk c21247917yk = new C21247917yk("icons", 1, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.data.Image")), AFLambdaS320S0000000_22.get$arr$(255));
        meta_icons = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, C260390A2g.LIZJ, null);
        meta_title = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ProfileFansClubData_ProfileUserBadge__ProtoDecoder$Companion$META$1 profileFansClubData_ProfileUserBadge__ProtoDecoder$Companion$META$1 = new ProfileFansClubData_ProfileUserBadge__ProtoDecoder$Companion$META$1(c956940att);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.FansClub.FansClubData.UserBadge");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileFansClubData.ProfileUserBadge.class, c21247617yh, arrayList, profileFansClubData_ProfileUserBadge__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileFansClubData.ProfileUserBadge decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956940att.LIZ(flexDataNode);
    }
}
