package com.bytedance.android.live.broadcastgame.api.model.response;

import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C263360ADr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MiniAppEntrancePermissionResponse__ProtoDecoder implements IProtoDecoder<MiniAppEntrancePermissionResponse> {
    public static final C263360ADr Companion;
    public static final InterfaceC21248117ym<MiniAppEntrancePermissionResponse> META;
    public static final InterfaceC21252217zR meta_intro_img_url;
    public static final InterfaceC21252217zR meta_permission_status;
    public static final InterfaceC21252217zR meta_permit;
    public static final InterfaceC21252217zR meta_permit_status;
    public static final InterfaceC21252217zR meta_show_intro_panel;
    public static final InterfaceC21252217zR meta_show_new_panel;
    public static final InterfaceC21252217zR meta_show_yellow_point;
    public static final InterfaceC21252217zR meta_url_list;
    public final long __Kcp__timeStamp = 1754560496835L;

    static {
        C263360ADr c263360ADr = new C263360ADr();
        Companion = c263360ADr;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("permit", 1, c260360A2d, null);
        meta_permit = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_intro_panel", 2, c260360A2d, null);
        meta_show_intro_panel = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_yellow_point", 3, c260360A2d, null);
        meta_show_yellow_point = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("intro_img_url", 4, c260390A2g, null);
        meta_intro_img_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("permission_status", 5, new C1607280rop(new C21247617yh("webcast.api.stamp.PermissionThresholdInfo")), AFLambdaS301S0000000_5.get$arr$(466));
        meta_permission_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("permit_status", 6, C260330A2a.LIZJ, null);
        meta_permit_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("show_new_panel", 7, c260360A2d, null);
        meta_show_new_panel = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("url_list", 8, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_url_list = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk, c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk3};
        MiniAppEntrancePermissionResponse__ProtoDecoder$Companion$META$1 miniAppEntrancePermissionResponse__ProtoDecoder$Companion$META$1 = new MiniAppEntrancePermissionResponse__ProtoDecoder$Companion$META$1(c263360ADr);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MicroAppEntrancePermissionResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(MiniAppEntrancePermissionResponse.class, c21247617yh, arrayList, miniAppEntrancePermissionResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MiniAppEntrancePermissionResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263360ADr.LIZ(flexDataNode);
    }
}
