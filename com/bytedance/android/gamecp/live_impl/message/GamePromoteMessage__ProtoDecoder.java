package com.bytedance.android.gamecp.live_impl.message;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2474909g8;
import X.C2475009g9;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GamePromoteMessage__ProtoDecoder implements IProtoDecoder<C2475009g9> {
    public static final C2474909g8 Companion;
    public static final InterfaceC21248117ym<C2475009g9> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_show_info;
    public final long __Kcp__timeStamp = 1754645343937L;

    static {
        C2474909g8 c2474909g8 = new C2474909g8();
        Companion = c2474909g8;
        C21247917yk c21247917yk = new C21247917yk("show_info", 2, new C21247617yh("webcast.im.GameCPShowMessage"), AFLambdaS301S0000000_5.get$arr$(138));
        meta_show_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(137));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        GamePromoteMessage__ProtoDecoder$Companion$META$1 gamePromoteMessage__ProtoDecoder$Companion$META$1 = new GamePromoteMessage__ProtoDecoder$Companion$META$1(c2474909g8);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameCPBaseMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2475009g9.class, c21247617yh, arrayList, gamePromoteMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2475009g9 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2474909g8.LIZ(flexDataNode);
    }
}
