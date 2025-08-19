package com.bytedance.android.livesdk.interactivity.api.comment.data;

import X.C0A2Z;
import X.C1583610rCe;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IntercomChangeSyncData__ProtoDecoder implements IProtoDecoder<IntercomChangeSyncData> {
    public static final C1583610rCe Companion;
    public static final InterfaceC21248117ym<IntercomChangeSyncData> META;
    public static final InterfaceC21252217zR meta_close_reason;
    public static final InterfaceC21252217zR meta_intercom_status;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583610rCe c1583610rCe = new C1583610rCe();
        Companion = c1583610rCe;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("close_reason", 2, c0a2z, null);
        meta_close_reason = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("intercom_status", 1, c0a2z, null);
        meta_intercom_status = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        IntercomChangeSyncData__ProtoDecoder$Companion$META$1 intercomChangeSyncData__ProtoDecoder$Companion$META$1 = new IntercomChangeSyncData__ProtoDecoder$Companion$META$1(c1583610rCe);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.IntercomChangeSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(IntercomChangeSyncData.class, c21247617yh, arrayList, intercomChangeSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public IntercomChangeSyncData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583610rCe.LIZ(flexDataNode);
    }
}
