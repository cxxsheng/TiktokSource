package com.bytedance.android.live.liveinteract.linkpanel.model;

import X.C0A96;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ActiveUser__ProtoDecoder implements IProtoDecoder<ActiveUser> {
    public static final C0A96 Companion;
    public static final InterfaceC21248117ym<ActiveUser> META;
    public static final InterfaceC21252217zR meta_is_active;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754640301544L;

    static {
        C0A96 c0a96 = new C0A96();
        Companion = c0a96;
        C21247917yk c21247917yk = new C21247917yk("is_active", 2, C260360A2d.LIZJ, null);
        meta_is_active = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(582));
        meta_user = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ActiveUser__ProtoDecoder$Companion$META$1 activeUser__ProtoDecoder$Companion$META$1 = new ActiveUser__ProtoDecoder$Companion$META$1(c0a96);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ListFriendsResponse.UserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ActiveUser.class, c21247617yh, arrayList, arrayList2, activeUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActiveUser decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A96.LIZ(flexDataNode);
    }
}
