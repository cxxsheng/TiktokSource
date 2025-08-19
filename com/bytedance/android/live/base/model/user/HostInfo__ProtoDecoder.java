package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384391IFm;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class HostInfo__ProtoDecoder implements IProtoDecoder<HostInfo> {
    public static final C2384391IFm Companion;
    public static final InterfaceC21248117ym<HostInfo> META;
    public static final InterfaceC21252217zR meta_avatar_large;
    public static final InterfaceC21252217zR meta_avatar_medium;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_follow_info;
    public static final InterfaceC21252217zR meta_gender;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_signature;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384391IFm c2384391IFm = new C2384391IFm();
        Companion = c2384391IFm;
        C21247917yk c21247917yk = new C21247917yk("follow_info", 7, new C21247617yh("webcast.data.User.FollowInfo"), AFLambdaS350S0000000_52.get$arr$(33));
        meta_follow_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_thumb", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(32));
        meta_avatar_thumb = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 100, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_medium", 5, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(31));
        meta_avatar_medium = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gender", 2, C260330A2a.LIZJ, null);
        meta_gender = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("nickname", 1, c260390A2g, null);
        meta_nickname = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("avatar_large", 6, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(30));
        meta_avatar_large = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("signature", 3, c260390A2g, null);
        meta_signature = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk8, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk};
        HostInfo__ProtoDecoder$Companion$META$1 hostInfo__ProtoDecoder$Companion$META$1 = new HostInfo__ProtoDecoder$Companion$META$1(c2384391IFm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OpenHostInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(HostInfo.class, c21247617yh, arrayList, hostInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HostInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384391IFm.LIZ(flexDataNode);
    }
}
