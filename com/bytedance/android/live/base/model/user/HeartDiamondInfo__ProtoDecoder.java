package com.bytedance.android.live.base.model.user;

import X.C1IFM;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class HeartDiamondInfo__ProtoDecoder implements IProtoDecoder<HeartDiamondInfo> {
    public static final C1IFM Companion;
    public static final InterfaceC21248117ym<HeartDiamondInfo> META;
    public static final InterfaceC21252217zR meta_heart_diamond_icon;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_percent;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C1IFM c1ifm = new C1IFM();
        Companion = c1ifm;
        C21247917yk c21247917yk = new C21247917yk("percent", 1, C260390A2g.LIZJ, null);
        meta_percent = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("heart_diamond_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(29));
        meta_heart_diamond_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("level", 3, C260330A2a.LIZJ, null);
        meta_level = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        HeartDiamondInfo__ProtoDecoder$Companion$META$1 heartDiamondInfo__ProtoDecoder$Companion$META$1 = new HeartDiamondInfo__ProtoDecoder$Companion$META$1(c1ifm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HeartDiamondInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(HeartDiamondInfo.class, c21247617yh, arrayList, heartDiamondInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HeartDiamondInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFM.LIZ(flexDataNode);
    }
}
