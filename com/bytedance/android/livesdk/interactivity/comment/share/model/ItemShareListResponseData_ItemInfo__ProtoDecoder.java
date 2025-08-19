package com.bytedance.android.livesdk.interactivity.comment.share.model;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2582209xR;
import X.C2582309xS;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ItemShareListResponseData_ItemInfo__ProtoDecoder implements IProtoDecoder<C2582309xS> {
    public static final C2582209xR Companion;
    public static final InterfaceC21248117ym<C2582309xS> META;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_button_tracking_event_name;
    public static final InterfaceC21252217zR meta_close_panel_after_schema_jump;
    public static final InterfaceC21252217zR meta_default_schema;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_is_default;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_tracking_params;
    public final long __Kcp__timeStamp = 1754645393543L;

    static {
        C2582209xR c2582209xR = new C2582209xR();
        Companion = c2582209xR;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 4, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_schema", 6, c260390A2g, null);
        meta_default_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tracking_params", 10, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_tracking_params = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_id", 1, c260390A2g, null);
        meta_item_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1106));
        meta_icon = c21247917yk5;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("is_default", 9, c260360A2d, null);
        meta_is_default = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("close_panel_after_schema_jump", 8, c260360A2d, null);
        meta_close_panel_after_schema_jump = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_EXTRA, 11, c260390A2g, null);
        meta_extra = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("button_tracking_event_name", 7, c260390A2g, null);
        meta_button_tracking_event_name = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("button_text", 5, c260390A2g, null);
        meta_button_text = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk8, c21247917yk9, c21247917yk5, c21247917yk10, c21247917yk, c21247917yk11, c21247917yk6, c21247917yk7};
        ItemShareListResponseData_ItemInfo__ProtoDecoder$Companion$META$1 itemShareListResponseData_ItemInfo__ProtoDecoder$Companion$META$1 = new ItemShareListResponseData_ItemInfo__ProtoDecoder$Companion$META$1(c2582209xR);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.ItemShareListResponse.ItemInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(C2582309xS.class, c21247617yh, arrayList, itemShareListResponseData_ItemInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2582309xS decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2582209xR.LIZ(flexDataNode);
    }
}
