package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384371IFk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FollowInfo__ProtoDecoder implements IProtoDecoder<FollowInfo> {
    public static final C2384371IFk Companion;
    public static final InterfaceC21248117ym<FollowInfo> META;
    public static final InterfaceC21252217zR meta_follow_status;
    public static final InterfaceC21252217zR meta_follower_count;
    public static final InterfaceC21252217zR meta_follower_count_str;
    public static final InterfaceC21252217zR meta_following_count;
    public static final InterfaceC21252217zR meta_following_count_str;
    public static final InterfaceC21252217zR meta_invalid_follow_status;
    public static final InterfaceC21252217zR meta_push_status;
    public static final InterfaceC21252217zR meta_remark_name;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C2384371IFk c2384371IFk = new C2384371IFk();
        Companion = c2384371IFk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("follower_count_str", 6, c260390A2g, null);
        meta_follower_count_str = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("follower_count", 2, c0a2z, null);
        meta_follower_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invalid_follow_status", 8, C260360A2d.LIZJ, null);
        meta_invalid_follow_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("remark_name", 5, c260390A2g, null);
        meta_remark_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("following_count_str", 7, c260390A2g, null);
        meta_following_count_str = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("push_status", 4, c0a2z, null);
        meta_push_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("follow_status", 3, c0a2z, null);
        meta_follow_status = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("following_count", 1, c0a2z, null);
        meta_following_count = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk4, c21247917yk2};
        FollowInfo__ProtoDecoder$Companion$META$1 followInfo__ProtoDecoder$Companion$META$1 = new FollowInfo__ProtoDecoder$Companion$META$1(c2384371IFk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.FollowInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(FollowInfo.class, c21247617yh, arrayList, arrayList2, followInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FollowInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384371IFk.LIZ(flexDataNode);
    }
}
