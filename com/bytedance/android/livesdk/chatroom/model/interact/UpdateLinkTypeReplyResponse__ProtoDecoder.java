package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0AK6;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdateLinkTypeReplyResponse__ProtoDecoder implements IProtoDecoder<UpdateLinkTypeReplyResponse> {
    public static final C0AK6 Companion;
    public static final InterfaceC21248117ym<UpdateLinkTypeReplyResponse> META;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AK6 c0ak6 = new C0AK6();
        Companion = c0ak6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_core_ext_info", 2, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        UpdateLinkTypeReplyResponse__ProtoDecoder$Companion$META$1 updateLinkTypeReplyResponse__ProtoDecoder$Companion$META$1 = new UpdateLinkTypeReplyResponse__ProtoDecoder$Companion$META$1(c0ak6);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UpdateLinkTypeReplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(UpdateLinkTypeReplyResponse.class, c21247617yh, arrayList, updateLinkTypeReplyResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UpdateLinkTypeReplyResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AK6.LIZ(flexDataNode);
    }
}
