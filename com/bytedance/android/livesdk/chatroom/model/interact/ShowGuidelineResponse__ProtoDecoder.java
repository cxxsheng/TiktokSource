package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C267020ARt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShowGuidelineResponse__ProtoDecoder implements IProtoDecoder<ShowGuidelineResponse> {
    public static final C267020ARt Companion;
    public static final InterfaceC21248117ym<ShowGuidelineResponse> META;
    public static final InterfaceC21252217zR meta_show_guideline_count;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267020ARt c267020ARt = new C267020ARt();
        Companion = c267020ARt;
        C21247917yk c21247917yk = new C21247917yk("show_guideline_count", 1, C0A2Z.LIZJ, null);
        meta_show_guideline_count = c21247917yk;
        ShowGuidelineResponse__ProtoDecoder$Companion$META$1 showGuidelineResponse__ProtoDecoder$Companion$META$1 = new ShowGuidelineResponse__ProtoDecoder$Companion$META$1(c267020ARt);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ShowGuidelineResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(ShowGuidelineResponse.class, c21247617yh, arrayList, arrayList2, showGuidelineResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShowGuidelineResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267020ARt.LIZ(flexDataNode);
    }
}
