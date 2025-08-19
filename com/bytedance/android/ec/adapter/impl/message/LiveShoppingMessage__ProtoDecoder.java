package com.bytedance.android.ec.adapter.impl.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260160A1j;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveShoppingMessage__ProtoDecoder implements IProtoDecoder<LiveShoppingMessage> {
    public static final C260160A1j Companion;
    public static final InterfaceC21248117ym<LiveShoppingMessage> META;
    public static final InterfaceC21252217zR meta_commerce_authority_change_toast;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_ecom_notice;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_sec_target_uid;
    public static final InterfaceC21252217zR meta_target_uid;
    public static final InterfaceC21252217zR meta_trace_time_metric;
    public static final InterfaceC21252217zR meta_update_type;
    public static final InterfaceC21252217zR meta_updated_cart_info;
    public final long __Kcp__timeStamp = 1754560496236L;

    static {
        C260160A1j c260160A1j = new C260160A1j();
        Companion = c260160A1j;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("commerce_authority_change_toast", 21, c260390A2g, null);
        meta_commerce_authority_change_toast = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("msg_type", 2, c260330A2a, null);
        meta_msg_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("target_uid", 4, new C1607280rop(C0A2Z.LIZJ), null);
        meta_target_uid = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sec_target_uid", 7, new C1607280rop(c260390A2g), null);
        meta_sec_target_uid = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ecom_notice", 8, c260390A2g, null);
        meta_ecom_notice = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("trace_time_metric", 22, new C21247617yh("webcast.im.TraceTimeMetric"), AFLambdaS301S0000000_5.get$arr$(5));
        meta_trace_time_metric = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("updated_cart_info", 26, new C21247617yh("webcast.im.UpdatedCartInfo"), AFLambdaS301S0000000_5.get$arr$(6));
        meta_updated_cart_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("update_type", 10, c260330A2a, null);
        meta_update_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(4));
        meta_common = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk3, c21247917yk9, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk5};
        LiveShoppingMessage__ProtoDecoder$Companion$META$1 liveShoppingMessage__ProtoDecoder$Companion$META$1 = new LiveShoppingMessage__ProtoDecoder$Companion$META$1(c260160A1j);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LiveShoppingMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(LiveShoppingMessage.class, c21247617yh, arrayList, liveShoppingMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveShoppingMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260160A1j.LIZ(flexDataNode);
    }
}
