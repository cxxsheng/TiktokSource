package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C953770aom;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HonorWallUi__ProtoDecoder implements IProtoDecoder<HonorWallUi> {
    public static final C953770aom Companion;
    public static final InterfaceC21248117ym<HonorWallUi> META;
    public static final InterfaceC21252217zR meta_bgs;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C953770aom c953770aom = new C953770aom();
        Companion = c953770aom;
        C21247917yk c21247917yk = new C21247917yk("bgs", 1, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.api.user.HonorWallUi.Bg")), AFLambdaS320S0000000_22.get$arr$(178));
        meta_bgs = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        HonorWallUi__ProtoDecoder$Companion$META$1 honorWallUi__ProtoDecoder$Companion$META$1 = new HonorWallUi__ProtoDecoder$Companion$META$1(c953770aom);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HonorWallUi");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(HonorWallUi.class, c21247617yh, arrayList, honorWallUi__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HonorWallUi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C953770aom.LIZ(flexDataNode);
    }
}
