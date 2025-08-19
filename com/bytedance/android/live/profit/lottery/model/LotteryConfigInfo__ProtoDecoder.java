package com.bytedance.android.live.profit.lottery.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21090417Yl;
import X.C21090517Ym;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryConfigInfo__ProtoDecoder implements IProtoDecoder<C21090517Ym> {
    public static final C21090417Yl Companion;
    public static final InterfaceC21248117ym<C21090517Ym> META;
    public static final InterfaceC21252217zR meta_count_downs;
    public final long __Kcp__timeStamp = 1754540400008L;

    static {
        C21090417Yl c21090417Yl = new C21090417Yl();
        Companion = c21090417Yl;
        C21247917yk c21247917yk = new C21247917yk("count_downs", 3, new C1607280rop(C0A2Z.LIZJ), null);
        meta_count_downs = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        LotteryConfigInfo__ProtoDecoder$Companion$META$1 lotteryConfigInfo__ProtoDecoder$Companion$META$1 = new LotteryConfigInfo__ProtoDecoder$Companion$META$1(c21090417Yl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LotteryConfig");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C21090517Ym.class, c21247617yh, arrayList, lotteryConfigInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21090517Ym decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21090417Yl.LIZ(flexDataNode);
    }
}
