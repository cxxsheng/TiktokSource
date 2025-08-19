package X;

import com.bytedance.android.live.broadcast.api.model.ObsAuditStatusInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463610o56 {
    public static C1445510nbu LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1445510nbu c1445510nbu = new C1445510nbu();
        ObsAuditStatusInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ObsAuditStatusInfo__ProtoDecoder.meta_live_partner_download_uri;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1445510nbu.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ObsAuditStatusInfo__ProtoDecoder.meta_obs_audit_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1445510nbu.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ObsAuditStatusInfo__ProtoDecoder.meta_obs_hover_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1445510nbu.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ObsAuditStatusInfo__ProtoDecoder.meta_obs_apply_uri;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1445510nbu.LIZIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c1445510nbu;
    }
}
