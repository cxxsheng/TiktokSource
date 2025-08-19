package com.bytedance.android.livesdk.chatroom.model;

import X.C0AS3;
import X.C21247617yh;
import X.C21247817yj;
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
public final class PrepareApplyResult__ProtoDecoder implements IProtoDecoder<PrepareApplyResult> {
    public static final C0AS3 Companion;
    public static final InterfaceC21248117ym<PrepareApplyResult> META;
    public static final InterfaceC21252217zR meta_display_text;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AS3 c0as3 = new C0AS3();
        Companion = c0as3;
        C21247917yk c21247917yk = new C21247917yk("display_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(847));
        meta_display_text = c21247917yk;
        PrepareApplyResult__ProtoDecoder$Companion$META$1 prepareApplyResult__ProtoDecoder$Companion$META$1 = new PrepareApplyResult__ProtoDecoder$Companion$META$1(c0as3);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.PrepareApplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(PrepareApplyResult.class, c21247617yh, arrayList, arrayList2, prepareApplyResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PrepareApplyResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AS3.LIZ(flexDataNode);
    }
}
