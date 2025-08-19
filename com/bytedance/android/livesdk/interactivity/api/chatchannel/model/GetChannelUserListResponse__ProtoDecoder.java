package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C0A2Z;
import X.C1580080r6x;
import X.C1580090r6y;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GetChannelUserListResponse__ProtoDecoder implements IProtoDecoder<C1580090r6y> {
    public static final C1580080r6x Companion;
    public static final InterfaceC21248117ym<C1580090r6y> META;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_is_full;
    public static final InterfaceC21252217zR meta_max_member_count;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_user_list;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1580080r6x c1580080r6x = new C1580080r6x();
        Companion = c1580080r6x;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("has_more", 3, c260360A2d, null);
        meta_has_more = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("total", 2, c0a2z, null);
        meta_total = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max_member_count", 5, c0a2z, null);
        meta_max_member_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_full", 4, c260360A2d, null);
        meta_is_full = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_list", 1, new C1607280rop(new C21247617yh("webcast.api.room_channel.GetChannelUserListResponse.UserInfo")), AFLambdaS330S0000000_32.get$arr$(238));
        meta_user_list = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk3};
        GetChannelUserListResponse__ProtoDecoder$Companion$META$1 getChannelUserListResponse__ProtoDecoder$Companion$META$1 = new GetChannelUserListResponse__ProtoDecoder$Companion$META$1(c1580080r6x);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room_channel.GetChannelUserListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C1580090r6y.class, c21247617yh, arrayList, getChannelUserListResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580090r6y decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1580080r6x.LIZ(flexDataNode);
    }
}
