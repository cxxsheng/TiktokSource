package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384381IFl;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ProfileFollowInfo__ProtoDecoder implements IProtoDecoder<ProfileFollowInfo> {
    public static final C2384381IFl Companion;
    public static final InterfaceC21248117ym<ProfileFollowInfo> META;
    public static final InterfaceC21252217zR meta_accounts;
    public static final InterfaceC21252217zR meta_follow_status;
    public static final InterfaceC21252217zR meta_follower_count;
    public static final InterfaceC21252217zR meta_follower_count_enable;
    public static final InterfaceC21252217zR meta_follower_count_str;
    public static final InterfaceC21252217zR meta_follower_list_enable;
    public static final InterfaceC21252217zR meta_following_count;
    public static final InterfaceC21252217zR meta_following_count_str;
    public static final InterfaceC21252217zR meta_invalid_follow_status;
    public static final InterfaceC21252217zR meta_mutual_follow_count;
    public static final InterfaceC21252217zR meta_remark_name;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C2384381IFl c2384381IFl = new C2384381IFl();
        Companion = c2384381IFl;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("following_count", 1, c0a2z, null);
        meta_following_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("follower_count", 3, c0a2z, null);
        meta_follower_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("follow_status", 6, c0a2z, null);
        meta_follow_status = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("follower_count_enable", 4, c260360A2d, null);
        meta_follower_count_enable = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("follower_list_enable", 5, c260360A2d, null);
        meta_follower_list_enable = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("accounts", 7, new C1607280rop(new C21247617yh("webcast.api.user.MutualFollowUser")), AFLambdaS320S0000000_22.get$arr$(259));
        meta_accounts = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("mutual_follow_count", 8, c0a2z, null);
        meta_mutual_follow_count = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("remark_name", 9, c260390A2g, null);
        meta_remark_name = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("invalid_follow_status", 12, c260360A2d, null);
        meta_invalid_follow_status = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("follower_count_str", 10, c260390A2g, null);
        meta_follower_count_str = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("following_count_str", 11, c260390A2g, null);
        meta_following_count_str = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk11, c21247917yk, c21247917yk9, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk10, c21247917yk6, c21247917yk8, c21247917yk2};
        ProfileFollowInfo__ProtoDecoder$Companion$META$1 profileFollowInfo__ProtoDecoder$Companion$META$1 = new ProfileFollowInfo__ProtoDecoder$Companion$META$1(c2384381IFl);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.FollowInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(ProfileFollowInfo.class, c21247617yh, arrayList, profileFollowInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileFollowInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384381IFl.LIZ(flexDataNode);
    }
}
