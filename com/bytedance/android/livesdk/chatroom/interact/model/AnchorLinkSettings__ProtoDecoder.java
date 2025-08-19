package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ARE;
import X.C0ARH;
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
public final class AnchorLinkSettings__ProtoDecoder implements IProtoDecoder<C0ARH> {
    public static final C0ARE Companion;
    public static final InterfaceC21248117ym<C0ARH> META;
    public static final InterfaceC21252217zR meta_settings;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARE c0are = new C0ARE();
        Companion = c0are;
        C21247917yk c21247917yk = new C21247917yk("settings", 1, new C21247617yh("webcast.data.AnchorLinkmicUserSettings"), AFLambdaS301S0000000_5.get$arr$(716));
        meta_settings = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AnchorLinkSettings__ProtoDecoder$Companion$META$1 anchorLinkSettings__ProtoDecoder$Companion$META$1 = new AnchorLinkSettings__ProtoDecoder$Companion$META$1(c0are);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.GetSettingsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0ARH.class, c21247617yh, arrayList, anchorLinkSettings__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARE.LIZ(flexDataNode);
    }
}
