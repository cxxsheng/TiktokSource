package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ASH;
import X.C0ASI;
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
public final class RivalsTipBarAction__ProtoDecoder implements IProtoDecoder<C0ASI> {
    public static final C0ASH Companion;
    public static final InterfaceC21248117ym<C0ASI> META;
    public static final InterfaceC21252217zR meta_action_content;
    public static final InterfaceC21252217zR meta_action_img;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASH c0ash = new C0ASH();
        Companion = c0ash;
        C21247917yk c21247917yk = new C21247917yk("action_content", 1, C260390A2g.LIZJ, null);
        meta_action_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_img", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(769));
        meta_action_img = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RivalsTipBarAction__ProtoDecoder$Companion$META$1 rivalsTipBarAction__ProtoDecoder$Companion$META$1 = new RivalsTipBarAction__ProtoDecoder$Companion$META$1(c0ash);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.TipBar.Action");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ASI.class, c21247617yh, arrayList, rivalsTipBarAction__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASH.LIZ(flexDataNode);
    }
}
