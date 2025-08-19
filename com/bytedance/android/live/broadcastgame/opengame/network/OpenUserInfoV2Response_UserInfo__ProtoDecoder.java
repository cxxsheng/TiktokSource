package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1473840oLb;
import X.C1473930oLk;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenUserInfoV2Response_UserInfo__ProtoDecoder implements IProtoDecoder<C1473840oLb> {
    public static final C1473930oLk Companion;
    public static final InterfaceC21248117ym<C1473840oLb> META;
    public static final InterfaceC21252217zR meta_avatar_url;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_role;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1473930oLk c1473930oLk = new C1473930oLk();
        Companion = c1473930oLk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("open_id", 1, c260390A2g, null);
        meta_open_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("role", 4, c260390A2g, null);
        meta_role = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("avatar_url", 3, c260390A2g, null);
        meta_avatar_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("nick_name", 2, c260390A2g, null);
        meta_nick_name = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        OpenUserInfoV2Response_UserInfo__ProtoDecoder$Companion$META$1 openUserInfoV2Response_UserInfo__ProtoDecoder$Companion$META$1 = new OpenUserInfoV2Response_UserInfo__ProtoDecoder$Companion$META$1(c1473930oLk);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetMineUnencryptedInfoResponse.Data.UserUnencryptedInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1473840oLb.class, c21247617yh, arrayList, openUserInfoV2Response_UserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1473840oLb decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1473930oLk.LIZ(flexDataNode);
    }
}
