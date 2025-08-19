package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C0AON;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Appointment_LiveFragments__ProtoDecoder implements IProtoDecoder<Appointment.LiveFragments> {
    public static final C0AON Companion;
    public static final InterfaceC21248117ym<Appointment.LiveFragments> META;
    public static final InterfaceC21252217zR meta_item_ids;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AON c0aon = new C0AON();
        Companion = c0aon;
        C21247917yk c21247917yk = new C21247917yk("item_ids", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_item_ids = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        Appointment_LiveFragments__ProtoDecoder$Companion$META$1 appointment_LiveFragments__ProtoDecoder$Companion$META$1 = new Appointment_LiveFragments__ProtoDecoder$Companion$META$1(c0aon);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LiveFragments");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(Appointment.LiveFragments.class, c21247617yh, arrayList, appointment_LiveFragments__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Appointment.LiveFragments decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AON.LIZ(flexDataNode);
    }
}
