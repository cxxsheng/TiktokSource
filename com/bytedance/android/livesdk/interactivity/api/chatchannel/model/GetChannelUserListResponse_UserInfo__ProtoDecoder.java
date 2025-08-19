package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C1580130r72;
import X.C1580140r73;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GetChannelUserListResponse_UserInfo__ProtoDecoder implements IProtoDecoder<C1580140r73> {
    public static final C1580130r72 Companion;
    public static final InterfaceC21248117ym<C1580140r73> META;
    public static final InterfaceC21252217zR meta_invited_by;
    public static final InterfaceC21252217zR meta_invited_by_nick_name;
    public static final InterfaceC21252217zR meta_is_owner;
    public static final InterfaceC21252217zR meta_need_permit;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1580130r72 c1580130r72 = new C1580130r72();
        Companion = c1580130r72;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_owner", 2, c260360A2d, null);
        meta_is_owner = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("invited_by", 3, c260360A2d, null);
        meta_invited_by = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(140));
        meta_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("need_permit", 5, c260360A2d, null);
        meta_need_permit = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("invited_by_nick_name", 4, C260390A2g.LIZJ, null);
        meta_invited_by_nick_name = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk3};
        GetChannelUserListResponse_UserInfo__ProtoDecoder$Companion$META$1 getChannelUserListResponse_UserInfo__ProtoDecoder$Companion$META$1 = new GetChannelUserListResponse_UserInfo__ProtoDecoder$Companion$META$1(c1580130r72);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room_channel.GetChannelUserListResponse.UserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C1580140r73.class, c21247617yh, arrayList, getChannelUserListResponse_UserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580140r73 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1580130r72.LIZ(flexDataNode);
    }
}
