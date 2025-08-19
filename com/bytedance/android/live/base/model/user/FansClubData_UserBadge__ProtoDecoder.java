package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C263990AGc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FansClubData_UserBadge__ProtoDecoder implements IProtoDecoder<FansClubData.UserBadge> {
    public static final C263990AGc Companion;
    public static final InterfaceC21248117ym<FansClubData.UserBadge> META;
    public static final InterfaceC21252217zR meta_icons;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263990AGc c263990AGc = new C263990AGc();
        Companion = c263990AGc;
        C21247917yk c21247917yk = new C21247917yk("icons", 1, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(336));
        meta_icons = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, C260390A2g.LIZJ, null);
        meta_title = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        FansClubData_UserBadge__ProtoDecoder$Companion$META$1 fansClubData_UserBadge__ProtoDecoder$Companion$META$1 = new FansClubData_UserBadge__ProtoDecoder$Companion$META$1(c263990AGc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.FansClub.FansClubData.UserBadge");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(FansClubData.UserBadge.class, c21247617yh, arrayList, fansClubData_UserBadge__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FansClubData.UserBadge decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263990AGc.LIZ(flexDataNode);
    }
}
