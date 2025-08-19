package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2597809zx;
import X.C2597909zy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RealtimeChatLikeMessage__ProtoDecoder implements IProtoDecoder<C2597809zx> {
    public static final C2597909zy Companion;
    public static final InterfaceC21248117ym<C2597809zx> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_need_refresh;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2597909zy c2597909zy = new C2597909zy();
        Companion = c2597909zy;
        C21247917yk c21247917yk = new C21247917yk("need_refresh", 2, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.ChatLikeCount")), AFLambdaS301S0000000_5.get$arr$(298));
        meta_need_refresh = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(297));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RealtimeChatLikeMessage__ProtoDecoder$Companion$META$1 realtimeChatLikeMessage__ProtoDecoder$Companion$META$1 = new RealtimeChatLikeMessage__ProtoDecoder$Companion$META$1(c2597909zy);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RealTimeChatLikeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2597809zx.class, c21247617yh, arrayList, realtimeChatLikeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2597809zx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2597909zy.LIZ(flexDataNode);
    }
}
