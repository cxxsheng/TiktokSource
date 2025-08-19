package com.bytedance.android.live.liveinteract.plantform.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265450ALs;
import X.C265460ALt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder implements IProtoDecoder<C265450ALs> {
    public static final C265460ALt Companion;
    public static final InterfaceC21248117ym<C265450ALs> META;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265460ALt c265460ALt = new C265460ALt();
        Companion = c265460ALt;
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(629));
        meta_user = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder$Companion$META$1 pairUser_LinkmicAudiencePairUserInfo__ProtoDecoder$Companion$META$1 = new PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder$Companion$META$1(c265460ALt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudiencePairUserInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C265450ALs.class, c21247617yh, arrayList, pairUser_LinkmicAudiencePairUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265450ALs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265460ALt.LIZ(flexDataNode);
    }
}
