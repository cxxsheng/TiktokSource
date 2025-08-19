package com.bytedance.android.live.broadcast.api.model;

import X.C0A2Z;
import X.C1445510nbu;
import X.C1463610o56;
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

/* loaded from: classes25.dex */
public final class ObsAuditStatusInfo__ProtoDecoder implements IProtoDecoder<C1445510nbu> {
    public static final C1463610o56 Companion;
    public static final InterfaceC21248117ym<C1445510nbu> META;
    public static final InterfaceC21252217zR meta_live_partner_download_uri;
    public static final InterfaceC21252217zR meta_obs_apply_uri;
    public static final InterfaceC21252217zR meta_obs_audit_status;
    public static final InterfaceC21252217zR meta_obs_hover_text;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463610o56 c1463610o56 = new C1463610o56();
        Companion = c1463610o56;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_partner_download_uri", 4, c260390A2g, null);
        meta_live_partner_download_uri = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("obs_audit_status", 1, C0A2Z.LIZJ, null);
        meta_obs_audit_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("obs_hover_text", 3, c260390A2g, null);
        meta_obs_hover_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("obs_apply_uri", 2, c260390A2g, null);
        meta_obs_apply_uri = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        ObsAuditStatusInfo__ProtoDecoder$Companion$META$1 obsAuditStatusInfo__ProtoDecoder$Companion$META$1 = new ObsAuditStatusInfo__ProtoDecoder$Companion$META$1(c1463610o56);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.GetObsAuditStatusResponse.AuditStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1445510nbu.class, c21247617yh, arrayList, obsAuditStatusInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1445510nbu decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463610o56.LIZ(flexDataNode);
    }
}
