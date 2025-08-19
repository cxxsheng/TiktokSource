package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ASS;
import X.C0AST;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TopTip__ProtoDecoder implements IProtoDecoder<C0AST> {
    public static final C0ASS Companion;
    public static final InterfaceC21248117ym<C0AST> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_top_tip_type;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASS c0ass = new C0ASS();
        Companion = c0ass;
        C21247917yk c21247917yk = new C21247917yk("top_tip_type", 3, C260330A2a.LIZJ, null);
        meta_top_tip_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("scheme_url", 4, c260390A2g, null);
        meta_scheme_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("img", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(772));
        meta_img = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4};
        TopTip__ProtoDecoder$Companion$META$1 topTip__ProtoDecoder$Companion$META$1 = new TopTip__ProtoDecoder$Companion$META$1(c0ass);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TopTip");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0AST.class, c21247617yh, arrayList, topTip__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AST decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASS.LIZ(flexDataNode);
    }
}
