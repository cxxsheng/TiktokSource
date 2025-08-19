package com.bytedance.android.live.base.model.message;

import X.C0A0A;
import X.C0A0B;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NewHotChatMessage__ProtoDecoder implements IProtoDecoder<C0A0B> {
    public static final C0A0A Companion;
    public static final InterfaceC21248117ym<C0A0B> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_highlight_area_priority_config;
    public static final InterfaceC21252217zR meta_hot_word_list;
    public static final InterfaceC21252217zR meta_switch_duration;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0A c0a0a = new C0A0A();
        Companion = c0a0a;
        C21247917yk c21247917yk = new C21247917yk("hot_word_list", 2, new C1607280rop(new C21247617yh("webcast.im.HotWord")), AFLambdaS301S0000000_5.get$arr$(296));
        meta_hot_word_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("switch_duration", 3, C0A2Z.LIZJ, null);
        meta_switch_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("highlight_area_priority_config", 4, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), AFLambdaS301S0000000_5.get$arr$(295));
        meta_highlight_area_priority_config = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(294));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        NewHotChatMessage__ProtoDecoder$Companion$META$1 newHotChatMessage__ProtoDecoder$Companion$META$1 = new NewHotChatMessage__ProtoDecoder$Companion$META$1(c0a0a);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NewHotGatherMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0A0B.class, c21247617yh, arrayList, newHotChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A0B decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0A.LIZ(flexDataNode);
    }
}
