package com.bytedance.android.live.broadcastgame.api.model.response;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C263320ADn;
import X.C263330ADo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MiniAppIntroPanelFinishedResponse__ProtoDecoder implements IProtoDecoder<C263330ADo> {
    public static final C263320ADn Companion;
    public static final InterfaceC21248117ym<C263330ADo> META;
    public static final InterfaceC21252217zR meta_Feedback;
    public static final InterfaceC21252217zR meta_Success;
    public final long __Kcp__timeStamp = 1754560496835L;

    static {
        C263320ADn c263320ADn = new C263320ADn();
        Companion = c263320ADn;
        C21247917yk c21247917yk = new C21247917yk("Success", 1, C260360A2d.LIZJ, null);
        meta_Success = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("Feedback", 2, C260390A2g.LIZJ, null);
        meta_Feedback = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        MiniAppIntroPanelFinishedResponse__ProtoDecoder$Companion$META$1 miniAppIntroPanelFinishedResponse__ProtoDecoder$Companion$META$1 = new MiniAppIntroPanelFinishedResponse__ProtoDecoder$Companion$META$1(c263320ADn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.IntroPanelFinishedResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C263330ADo.class, c21247617yh, arrayList, miniAppIntroPanelFinishedResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263330ADo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263320ADn.LIZ(flexDataNode);
    }
}
