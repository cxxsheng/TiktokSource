package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265130AKm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdateLinkTypeApplyResponse__ProtoDecoder implements IProtoDecoder<UpdateLinkTypeApplyResponse> {
    public static final C265130AKm Companion;
    public static final InterfaceC21248117ym<UpdateLinkTypeApplyResponse> META;
    public static final InterfaceC21252217zR meta_ack_message;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265130AKm c265130AKm = new C265130AKm();
        Companion = c265130AKm;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ack_message", 4, c260390A2g, null);
        meta_ack_message = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_core_ext_info", 2, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        UpdateLinkTypeApplyResponse__ProtoDecoder$Companion$META$1 updateLinkTypeApplyResponse__ProtoDecoder$Companion$META$1 = new UpdateLinkTypeApplyResponse__ProtoDecoder$Companion$META$1(c265130AKm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UpdateLinkTypeApplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(UpdateLinkTypeApplyResponse.class, c21247617yh, arrayList, updateLinkTypeApplyResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UpdateLinkTypeApplyResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265130AKm.LIZ(flexDataNode);
    }
}
