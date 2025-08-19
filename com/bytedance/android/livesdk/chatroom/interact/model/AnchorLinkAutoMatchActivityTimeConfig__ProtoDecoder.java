package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ARK;
import X.C0ARL;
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
public final class AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder implements IProtoDecoder<C0ARL> {
    public static final C0ARK Companion;
    public static final InterfaceC21248117ym<C0ARL> META;
    public static final InterfaceC21252217zR meta_activity_time_today;
    public static final InterfaceC21252217zR meta_activity_time_tomorrow;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARK c0ark = new C0ARK();
        Companion = c0ark;
        C21247917yk c21247917yk = new C21247917yk("activity_time_tomorrow", 2, new C21247617yh("webcast.api.linkmic.RivalsResponse.ActivityTime"), AFLambdaS301S0000000_5.get$arr$(712));
        meta_activity_time_tomorrow = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("activity_time_today", 1, new C21247617yh("webcast.api.linkmic.RivalsResponse.ActivityTime"), AFLambdaS301S0000000_5.get$arr$(711));
        meta_activity_time_today = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder$Companion$META$1 anchorLinkAutoMatchActivityTimeConfig__ProtoDecoder$Companion$META$1 = new AnchorLinkAutoMatchActivityTimeConfig__ProtoDecoder$Companion$META$1(c0ark);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.ActivityTimeConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ARL.class, c21247617yh, arrayList, anchorLinkAutoMatchActivityTimeConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARL decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARK.LIZ(flexDataNode);
    }
}
