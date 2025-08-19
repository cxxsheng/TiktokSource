package com.bytedance.android.live.base.model.follow;

import X.C0AFU;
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
public final class ScheduledLive__ProtoDecoder implements IProtoDecoder<ScheduledLive> {
    public static final C0AFU Companion;
    public static final InterfaceC21248117ym<ScheduledLive> META;
    public static final InterfaceC21252217zR meta_list;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AFU c0afu = new C0AFU();
        Companion = c0afu;
        C21247917yk c21247917yk = new C21247917yk("list", 1, new C1607280rop(new C21247617yh("webcast.api.feed.ScheduledItem")), AFLambdaS301S0000000_5.get$arr$(220));
        meta_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ScheduledLive__ProtoDecoder$Companion$META$1 scheduledLive__ProtoDecoder$Companion$META$1 = new ScheduledLive__ProtoDecoder$Companion$META$1(c0afu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.ScheduledLive");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ScheduledLive.class, c21247617yh, arrayList, scheduledLive__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ScheduledLive decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AFU.LIZ(flexDataNode);
    }
}
