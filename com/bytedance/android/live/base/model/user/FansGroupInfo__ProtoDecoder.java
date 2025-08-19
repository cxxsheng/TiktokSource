package com.bytedance.android.live.base.model.user;

import X.C0AG4;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FansGroupInfo__ProtoDecoder implements IProtoDecoder<FansGroupInfo> {
    public static final C0AG4 Companion;
    public static final InterfaceC21248117ym<FansGroupInfo> META;
    public static final InterfaceC21252217zR meta_list_fans_group_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AG4 c0ag4 = new C0AG4();
        Companion = c0ag4;
        C21247917yk c21247917yk = new C21247917yk("list_fans_group_url", 1, C260390A2g.LIZJ, null);
        meta_list_fans_group_url = c21247917yk;
        FansGroupInfo__ProtoDecoder$Companion$META$1 fansGroupInfo__ProtoDecoder$Companion$META$1 = new FansGroupInfo__ProtoDecoder$Companion$META$1(c0ag4);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.FansGroupInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(FansGroupInfo.class, c21247617yh, arrayList, arrayList2, fansGroupInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FansGroupInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AG4.LIZ(flexDataNode);
    }
}
