package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957090au8;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class WindowHeaderInfo__ProtoDecoder implements IProtoDecoder<WindowHeaderInfo> {
    public static final C957090au8 Companion;
    public static final InterfaceC21248117ym<WindowHeaderInfo> META;
    public static final InterfaceC21252217zR meta_jump_guide_info;
    public static final InterfaceC21252217zR meta_reputation;
    public static final InterfaceC21252217zR meta_window_name;
    public static final InterfaceC21252217zR meta_window_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957090au8 c957090au8 = new C957090au8();
        Companion = c957090au8;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("window_name", 1, c260390A2g, null);
        meta_window_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reputation", 2, new C21247617yh("webcast.api.user.AuthorReputation"), AFLambdaS320S0000000_22.get$arr$(299));
        meta_reputation = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("window_url", 3, c260390A2g, null);
        meta_window_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("jump_guide_info", 4, new C21247617yh("webcast.api.user.Text"), AFLambdaS320S0000000_22.get$arr$(298));
        meta_jump_guide_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        WindowHeaderInfo__ProtoDecoder$Companion$META$1 windowHeaderInfo__ProtoDecoder$Companion$META$1 = new WindowHeaderInfo__ProtoDecoder$Companion$META$1(c957090au8);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.WindowHeaderInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(WindowHeaderInfo.class, c21247617yh, arrayList, windowHeaderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WindowHeaderInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957090au8.LIZ(flexDataNode);
    }
}
