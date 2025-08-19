package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266850ARc;
import X.C266880ARf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RecommendTipBar__ProtoDecoder implements IProtoDecoder<C266880ARf> {
    public static final C266850ARc Companion;
    public static final InterfaceC21248117ym<C266880ARf> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_countdown;
    public static final InterfaceC21252217zR meta_info_content_tpl;
    public static final InterfaceC21252217zR meta_scheme_url;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266850ARc c266850ARc = new C266850ARc();
        Companion = c266850ARc;
        C21247917yk c21247917yk = new C21247917yk("action", 3, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TipBar.Action"), AFLambdaS301S0000000_5.get$arr$(757));
        meta_action = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("countdown", 2, C0A2Z.LIZJ, null);
        meta_countdown = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("scheme_url", 4, c260390A2g, null);
        meta_scheme_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("info_content_tpl", 1, c260390A2g, null);
        meta_info_content_tpl = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        RecommendTipBar__ProtoDecoder$Companion$META$1 recommendTipBar__ProtoDecoder$Companion$META$1 = new RecommendTipBar__ProtoDecoder$Companion$META$1(c266850ARc);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TipBar");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C266880ARf.class, c21247617yh, arrayList, recommendTipBar__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266880ARf decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266850ARc.LIZ(flexDataNode);
    }
}
