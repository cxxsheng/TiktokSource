package com.bytedance.android.live.base.model;

import X.C0AR5;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FansClubMember__ProtoDecoder implements IProtoDecoder<FansClubMember> {
    public static final C0AR5 Companion;
    public static final InterfaceC21248117ym<FansClubMember> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_prefer_data;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AR5 c0ar5 = new C0AR5();
        Companion = c0ar5;
        C21247917yk c21247917yk = new C21247917yk("prefer_data", 2, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.data.User.FansClub.FansClubData")), AFLambdaS301S0000000_5.get$arr$(166));
        meta_prefer_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("data", 1, new C21247617yh("webcast.data.User.FansClub.FansClubData"), AFLambdaS301S0000000_5.get$arr$(165));
        meta_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        FansClubMember__ProtoDecoder$Companion$META$1 fansClubMember__ProtoDecoder$Companion$META$1 = new FansClubMember__ProtoDecoder$Companion$META$1(c0ar5);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.FansClub");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(FansClubMember.class, c21247617yh, arrayList, fansClubMember__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FansClubMember decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AR5.LIZ(flexDataNode);
    }
}
