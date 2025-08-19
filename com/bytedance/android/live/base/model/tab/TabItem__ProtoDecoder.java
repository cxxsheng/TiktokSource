package com.bytedance.android.live.base.model.tab;

import X.C0A2Z;
import X.C0APG;
import X.C0APH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TabItem__ProtoDecoder implements IProtoDecoder<C0APH> {
    public static final C0APG Companion;
    public static final InterfaceC21248117ym<C0APH> META;
    public static final InterfaceC21252217zR meta_enable_dislike;
    public static final InterfaceC21252217zR meta_enable_draw_stream;
    public static final InterfaceC21252217zR meta_event;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_inter_url;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_umeng_event;
    public static final InterfaceC21252217zR meta_umeng_source;
    public static final InterfaceC21252217zR meta_url;
    public static final InterfaceC21252217zR meta_xigua_old_tab_data;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0APG c0apg = new C0APG();
        Companion = c0apg;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("inter_url", 11, c260390A2g, null);
        meta_inter_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("event", 16, c260390A2g, null);
        meta_event = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("url", 2, c260390A2g, null);
        meta_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("enable_draw_stream", 10, c0a2z, null);
        meta_enable_draw_stream = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("name", 3, c260390A2g, null);
        meta_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("icon", 21, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(327));
        meta_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("umeng_event", 7, c260390A2g, null);
        meta_umeng_event = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("style", 4, c0a2z, null);
        meta_style = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("xigua_old_tab_data", CameraPositionSearchWaitTime.DEFAULT, c260390A2g, null);
        meta_xigua_old_tab_data = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("enable_dislike", 9, c0a2z, null);
        meta_enable_dislike = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("umeng_source", 8, c0a2z, null);
        meta_umeng_source = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk10, c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk9, c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk11, c21247917yk12};
        TabItem__ProtoDecoder$Companion$META$1 tabItem__ProtoDecoder$Companion$META$1 = new TabItem__ProtoDecoder$Companion$META$1(c0apg);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.setting.TabItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C0APH.class, c21247617yh, arrayList, tabItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0APH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APG.LIZ(flexDataNode);
    }
}
