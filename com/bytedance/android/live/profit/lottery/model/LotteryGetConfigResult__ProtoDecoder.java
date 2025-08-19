package com.bytedance.android.live.profit.lottery.model;

import X.C1607280rop;
import X.C21090217Yj;
import X.C21090317Yk;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryGetConfigResult__ProtoDecoder implements IProtoDecoder<C21090317Yk> {
    public static final C21090217Yj Companion;
    public static final InterfaceC21248117ym<C21090317Yk> META;
    public static final InterfaceC21252217zR meta_lottery_config_list;
    public final long __Kcp__timeStamp = 1754540400008L;

    public static final Type meta_lottery_config_list$_anonymous_() {
        LotteryConfigInfo__ProtoDecoder.Companion.getClass();
        return LotteryConfigInfo__ProtoDecoder.META;
    }

    static {
        C21090217Yj c21090217Yj = new C21090217Yj();
        Companion = c21090217Yj;
        C21247917yk c21247917yk = new C21247917yk("lottery_config_list", 2, new C1607280rop(new C21247617yh("webcast.data.LotteryConfig")), new AObjectS46S0000000_43(143));
        meta_lottery_config_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        LotteryGetConfigResult__ProtoDecoder$Companion$META$1 lotteryGetConfigResult__ProtoDecoder$Companion$META$1 = new LotteryGetConfigResult__ProtoDecoder$Companion$META$1(c21090217Yj);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.lottery.GetLotteryConfigResult.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C21090317Yk.class, c21247617yh, arrayList, lotteryGetConfigResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21090317Yk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21090217Yj.LIZ(flexDataNode);
    }
}
