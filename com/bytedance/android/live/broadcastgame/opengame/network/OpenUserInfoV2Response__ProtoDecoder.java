package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1473980oLp;
import X.C1473990oLq;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenUserInfoV2Response__ProtoDecoder implements IProtoDecoder<C1473990oLq> {
    public static final C1473980oLp Companion;
    public static final InterfaceC21248117ym<C1473990oLq> META;
    public static final InterfaceC21252217zR meta_user_unencrypted_info;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1473980oLp c1473980oLp = new C1473980oLp();
        Companion = c1473980oLp;
        C21247917yk c21247917yk = new C21247917yk("user_unencrypted_info", 1, new C21247617yh("webcast.open.api.GetMineUnencryptedInfoResponse.Data.UserUnencryptedInfo"), AFLambdaS328S0000000_30.get$arr$(220));
        meta_user_unencrypted_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        OpenUserInfoV2Response__ProtoDecoder$Companion$META$1 openUserInfoV2Response__ProtoDecoder$Companion$META$1 = new OpenUserInfoV2Response__ProtoDecoder$Companion$META$1(c1473980oLp);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetMineUnencryptedInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1473990oLq.class, c21247617yh, arrayList, openUserInfoV2Response__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1473990oLq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1473980oLp.LIZ(flexDataNode);
    }
}
