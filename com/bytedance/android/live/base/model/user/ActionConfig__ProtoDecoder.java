package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C957960avX;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ActionConfig__ProtoDecoder implements IProtoDecoder<ActionConfig> {
    public static final C957960avX Companion;
    public static final InterfaceC21248117ym<ActionConfig> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_action_name;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_click_text;
    public static final InterfaceC21252217zR meta_enable;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_scheme;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957960avX c957960avX = new C957960avX();
        Companion = c957960avX;
        C21247917yk c21247917yk = new C21247917yk("action_type", 4, C0A2Z.LIZJ, null);
        meta_action_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action", 1, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(3));
        meta_action = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable", 2, C260360A2d.LIZJ, null);
        meta_enable = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("click_text", 3, c260390A2g, null);
        meta_click_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 5, c260390A2g, null);
        meta_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scheme", 6, c260390A2g, null);
        meta_scheme = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("extra_info", 7, c260390A2g, null);
        meta_extra_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("action_name", 8, c260390A2g, null);
        meta_action_name = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk8, c21247917yk2, c21247917yk5};
        ActionConfig__ProtoDecoder$Companion$META$1 actionConfig__ProtoDecoder$Companion$META$1 = new ActionConfig__ProtoDecoder$Companion$META$1(c957960avX);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ActionConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(ActionConfig.class, c21247617yh, arrayList, actionConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActionConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957960avX.LIZ(flexDataNode);
    }
}
