package com.bytedance.android.live.broadcastgame.api.model.response;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263310ADm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder implements IProtoDecoder<MiniAppEntrancePermissionResponse.PermissionThresholdInfo> {
    public static final C263310ADm Companion;
    public static final InterfaceC21248117ym<MiniAppEntrancePermissionResponse.PermissionThresholdInfo> META;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754560496835L;

    static {
        C263310ADm c263310ADm = new C263310ADm();
        Companion = c263310ADm;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("desc", 1, c260390A2g, null);
        meta_desc = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, c260390A2g, null);
        meta_status = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder$Companion$META$1 miniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder$Companion$META$1 = new MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder$Companion$META$1(c263310ADm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.PermissionThresholdInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MiniAppEntrancePermissionResponse.PermissionThresholdInfo.class, c21247617yh, arrayList, miniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MiniAppEntrancePermissionResponse.PermissionThresholdInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263310ADm.LIZ(flexDataNode);
    }
}
