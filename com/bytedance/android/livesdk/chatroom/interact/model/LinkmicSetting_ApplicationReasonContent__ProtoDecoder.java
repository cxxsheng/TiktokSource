package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A06;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkmicSetting_ApplicationReasonContent__ProtoDecoder implements IProtoDecoder<LinkmicSetting.ApplicationReasonContent> {
    public static final C0A06 Companion;
    public static final InterfaceC21248117ym<LinkmicSetting.ApplicationReasonContent> META;
    public static final InterfaceC21252217zR meta_ApplicationReasonExample;
    public static final InterfaceC21252217zR meta_DefaultApplicationReasonExample;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0A06 c0a06 = new C0A06();
        Companion = c0a06;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ApplicationReasonExample", 1, c260390A2g, null);
        meta_ApplicationReasonExample = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("DefaultApplicationReasonExample", 2, c260390A2g, null);
        meta_DefaultApplicationReasonExample = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkmicSetting_ApplicationReasonContent__ProtoDecoder$Companion$META$1 linkmicSetting_ApplicationReasonContent__ProtoDecoder$Companion$META$1 = new LinkmicSetting_ApplicationReasonContent__ProtoDecoder$Companion$META$1(c0a06);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ApplicationReasonContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkmicSetting.ApplicationReasonContent.class, c21247617yh, arrayList, arrayList2, linkmicSetting_ApplicationReasonContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkmicSetting.ApplicationReasonContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A06.LIZ(flexDataNode);
    }
}
