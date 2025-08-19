package com.bytedance.android.live.base.model.user;

import X.C1IFN;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AdminInfo__ProtoDecoder implements IProtoDecoder<AdminInfo> {
    public static final C1IFN Companion;
    public static final InterfaceC21248117ym<AdminInfo> META;
    public static final InterfaceC21252217zR meta_admin_badge;
    public static final InterfaceC21252217zR meta_is_admin;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C1IFN c1ifn = new C1IFN();
        Companion = c1ifn;
        C21247917yk c21247917yk = new C21247917yk("admin_badge", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(20));
        meta_admin_badge = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_admin", 1, C260360A2d.LIZJ, null);
        meta_is_admin = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AdminInfo__ProtoDecoder$Companion$META$1 adminInfo__ProtoDecoder$Companion$META$1 = new AdminInfo__ProtoDecoder$Companion$META$1(c1ifn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.AdminInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AdminInfo.class, c21247617yh, arrayList, adminInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdminInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFN.LIZ(flexDataNode);
    }
}
