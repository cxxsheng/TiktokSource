package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C954420app;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HonorWallContent__ProtoDecoder implements IProtoDecoder<HonorWallContent> {
    public static final C954420app Companion;
    public static final InterfaceC21248117ym<HonorWallContent> META;
    public static final InterfaceC21252217zR meta_honor_wall_bg;
    public static final InterfaceC21252217zR meta_honor_wall_bottom_display;
    public static final InterfaceC21252217zR meta_honor_wall_top_display;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954420app c954420app = new C954420app();
        Companion = c954420app;
        C21247917yk c21247917yk = new C21247917yk("honor_wall_bg", 1, new C21247617yh("webcast.api.user.HonorWallBg"), AFLambdaS320S0000000_22.get$arr$(172));
        meta_honor_wall_bg = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("honor_wall_top_display", 2, new C21247617yh("webcast.api.user.Text"), AFLambdaS320S0000000_22.get$arr$(174));
        meta_honor_wall_top_display = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("honor_wall_bottom_display", 3, new C21247617yh("webcast.api.user.Text"), AFLambdaS320S0000000_22.get$arr$(173));
        meta_honor_wall_bottom_display = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        HonorWallContent__ProtoDecoder$Companion$META$1 honorWallContent__ProtoDecoder$Companion$META$1 = new HonorWallContent__ProtoDecoder$Companion$META$1(c954420app);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HonorWallContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(HonorWallContent.class, c21247617yh, arrayList, honorWallContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HonorWallContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954420app.LIZ(flexDataNode);
    }
}
