package com.bytedance.android.live.openplatform.impl.base.api.response;

import X.C0A2Z;
import X.C1475180oNl;
import X.C1475200oNn;
import X.C1607300ror;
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
public final class BootConfigResponse_Ability__ProtoDecoder implements IProtoDecoder<C1475180oNl> {
    public static final C1475200oNn Companion;
    public static final InterfaceC21248117ym<C1475180oNl> META;
    public static final InterfaceC21252217zR meta_auth_info;
    public static final InterfaceC21252217zR meta_max_times;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_unit_time;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475200oNn c1475200oNn = new C1475200oNn();
        Companion = c1475200oNn;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("auth_info", 4, new C1607300ror(c260390A2g, c0a2z), null);
        meta_auth_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("unit_time", 3, c0a2z, null);
        meta_unit_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max_times", 2, c0a2z, null);
        meta_max_times = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        BootConfigResponse_Ability__ProtoDecoder$Companion$META$1 bootConfigResponse_Ability__ProtoDecoder$Companion$META$1 = new BootConfigResponse_Ability__ProtoDecoder$Companion$META$1(c1475200oNn);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetBootConfigResponse.Data.Ability");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1475180oNl.class, c21247617yh, arrayList, bootConfigResponse_Ability__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475180oNl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475200oNn.LIZ(flexDataNode);
    }
}
