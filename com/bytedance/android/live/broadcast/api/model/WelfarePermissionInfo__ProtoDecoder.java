package com.bytedance.android.live.broadcast.api.model;

import X.C1464080o5r;
import X.C21247617yh;
import X.C21247717yi;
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

/* loaded from: classes25.dex */
public final class WelfarePermissionInfo__ProtoDecoder implements IProtoDecoder<WelfarePermissionInfo> {
    public static final C1464080o5r Companion;
    public static final InterfaceC21248117ym<WelfarePermissionInfo> META;
    public static final InterfaceC21252217zR meta_available;
    public static final InterfaceC21252217zR meta_setting_page_url;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1464080o5r c1464080o5r = new C1464080o5r();
        Companion = c1464080o5r;
        C21247917yk c21247917yk = new C21247917yk("available", 1, C260360A2d.LIZJ, null);
        meta_available = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("setting_page_url", 2, C260390A2g.LIZJ, null);
        meta_setting_page_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        WelfarePermissionInfo__ProtoDecoder$Companion$META$1 welfarePermissionInfo__ProtoDecoder$Companion$META$1 = new WelfarePermissionInfo__ProtoDecoder$Companion$META$1(c1464080o5r);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.PermissionData.WelfarePermissionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(WelfarePermissionInfo.class, c21247617yh, arrayList, welfarePermissionInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WelfarePermissionInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1464080o5r.LIZ(flexDataNode);
    }
}
