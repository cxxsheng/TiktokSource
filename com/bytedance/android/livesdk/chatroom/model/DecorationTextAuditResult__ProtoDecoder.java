package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0AGH;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DecorationTextAuditResult__ProtoDecoder implements IProtoDecoder<DecorationTextAuditResult> {
    public static final C0AGH Companion;
    public static final InterfaceC21248117ym<DecorationTextAuditResult> META;
    public static final InterfaceC21252217zR meta_audit_nopass_warn;
    public static final InterfaceC21252217zR meta_audit_status;
    public static final InterfaceC21252217zR meta_can_edit;
    public static final InterfaceC21252217zR meta_prompt;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGH c0agh = new C0AGH();
        Companion = c0agh;
        C21247917yk c21247917yk = new C21247917yk("can_edit", 3, C260360A2d.LIZJ, null);
        meta_can_edit = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("prompt", 4, c260390A2g, null);
        meta_prompt = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("audit_nopass_warn", 2, c260390A2g, null);
        meta_audit_nopass_warn = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audit_status", 1, C0A2Z.LIZJ, null);
        meta_audit_status = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        DecorationTextAuditResult__ProtoDecoder$Companion$META$1 decorationTextAuditResult__ProtoDecoder$Companion$META$1 = new DecorationTextAuditResult__ProtoDecoder$Companion$META$1(c0agh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.AuditTextV2Response.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(DecorationTextAuditResult.class, c21247617yh, arrayList, arrayList2, decorationTextAuditResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DecorationTextAuditResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGH.LIZ(flexDataNode);
    }
}
