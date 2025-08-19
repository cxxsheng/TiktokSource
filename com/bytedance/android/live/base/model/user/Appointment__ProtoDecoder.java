package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C956910atq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Appointment__ProtoDecoder implements IProtoDecoder<Appointment> {
    public static final C956910atq Companion;
    public static final InterfaceC21248117ym<Appointment> META;
    public static final InterfaceC21252217zR meta_push_status;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956910atq c956910atq = new C956910atq();
        Companion = c956910atq;
        C21247917yk c21247917yk = new C21247917yk("push_status", 1, C260330A2a.LIZJ, null);
        meta_push_status = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        Appointment__ProtoDecoder$Companion$META$1 appointment__ProtoDecoder$Companion$META$1 = new Appointment__ProtoDecoder$Companion$META$1(c956910atq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.Appointment");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(Appointment.class, c21247617yh, arrayList, appointment__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Appointment decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956910atq.LIZ(flexDataNode);
    }
}
