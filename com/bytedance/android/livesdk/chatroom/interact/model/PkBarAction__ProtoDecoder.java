package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ASF;
import X.C0ASG;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PkBarAction__ProtoDecoder implements IProtoDecoder<C0ASG> {
    public static final C0ASF Companion;
    public static final InterfaceC21248117ym<C0ASG> META;
    public static final InterfaceC21252217zR meta_action_content;
    public static final InterfaceC21252217zR meta_action_img;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASF c0asf = new C0ASF();
        Companion = c0asf;
        C21247917yk c21247917yk = new C21247917yk("action_content", 1, C260390A2g.LIZJ, null);
        meta_action_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_img", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(755));
        meta_action_img = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        PkBarAction__ProtoDecoder$Companion$META$1 pkBarAction__ProtoDecoder$Companion$META$1 = new PkBarAction__ProtoDecoder$Companion$META$1(c0asf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TipBar.Action");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ASG.class, c21247617yh, arrayList, pkBarAction__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASG decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASF.LIZ(flexDataNode);
    }
}
