package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1IFP;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SubscribeInfo__ProtoDecoder implements IProtoDecoder<SubscribeInfo> {
    public static final C1IFP Companion;
    public static final InterfaceC21248117ym<SubscribeInfo> META;
    public static final InterfaceC21252217zR meta_is_member;
    public static final InterfaceC21252217zR meta_member_count;
    public static final InterfaceC21252217zR meta_member_count_str;
    public static final InterfaceC21252217zR meta_member_count_substr;
    public static final InterfaceC21252217zR meta_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C1IFP c1ifp = new C1IFP();
        Companion = c1ifp;
        C21247917yk c21247917yk = new C21247917yk("is_member", 1, C260360A2d.LIZJ, null);
        meta_is_member = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("member_count", 2, C0A2Z.LIZJ, null);
        meta_member_count = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("member_count_str", 4, c260390A2g, null);
        meta_member_count_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("member_count_substr", 5, c260390A2g, null);
        meta_member_count_substr = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk3};
        SubscribeInfo__ProtoDecoder$Companion$META$1 subscribeInfo__ProtoDecoder$Companion$META$1 = new SubscribeInfo__ProtoDecoder$Companion$META$1(c1ifp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.SubscribeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(SubscribeInfo.class, c21247617yh, arrayList, subscribeInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SubscribeInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFP.LIZ(flexDataNode);
    }
}
