package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C954550aq2;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ExtraInfo__ProtoDecoder implements IProtoDecoder<ExtraInfo> {
    public static final C954550aq2 Companion;
    public static final InterfaceC21248117ym<ExtraInfo> META;
    public static final InterfaceC21252217zR meta_click_event;
    public static final InterfaceC21252217zR meta_click_event_params;
    public static final InterfaceC21252217zR meta_disappear_after_tap;
    public static final InterfaceC21252217zR meta_enable_tap;
    public static final InterfaceC21252217zR meta_extra_message;
    public static final InterfaceC21252217zR meta_global_click_event_params;
    public static final InterfaceC21252217zR meta_global_show_event_params;
    public static final InterfaceC21252217zR meta_scheme;
    public static final InterfaceC21252217zR meta_show_event;
    public static final InterfaceC21252217zR meta_show_event_params;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954550aq2 c954550aq2 = new C954550aq2();
        Companion = c954550aq2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("enable_tap", 1, c260360A2d, null);
        meta_enable_tap = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("scheme", 2, c260390A2g, null);
        meta_scheme = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_event", 3, c260390A2g, null);
        meta_show_event = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_event_params", 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_show_event_params = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("click_event", 5, c260390A2g, null);
        meta_click_event = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("click_event_params", 6, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_click_event_params = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("global_show_event_params", 7, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_global_show_event_params = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("global_click_event_params", 8, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_global_click_event_params = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("extra_message", 9, c260390A2g, null);
        meta_extra_message = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("disappear_after_tap", 10, c260360A2d, null);
        meta_disappear_after_tap = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk8, c21247917yk6, c21247917yk10, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk9, c21247917yk7};
        ExtraInfo__ProtoDecoder$Companion$META$1 extraInfo__ProtoDecoder$Companion$META$1 = new ExtraInfo__ProtoDecoder$Companion$META$1(c954550aq2);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ExtraInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(ExtraInfo.class, c21247617yh, arrayList, extraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ExtraInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954550aq2.LIZ(flexDataNode);
    }
}
