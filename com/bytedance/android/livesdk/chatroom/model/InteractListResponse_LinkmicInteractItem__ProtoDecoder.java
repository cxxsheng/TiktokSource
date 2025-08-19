package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ASU;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.model.InteractListResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractListResponse_LinkmicInteractItem__ProtoDecoder implements IProtoDecoder<InteractListResponse.LinkmicInteractItem> {
    public static final C0ASU Companion;
    public static final InterfaceC21248117ym<InteractListResponse.LinkmicInteractItem> META;
    public static final InterfaceC21252217zR meta_arrival_type;
    public static final InterfaceC21252217zR meta_arrival_version;
    public static final InterfaceC21252217zR meta_data_type;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_interact_info;
    public static final InterfaceC21252217zR meta_new_arrival;
    public static final InterfaceC21252217zR meta_playmode;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASU c0asu = new C0ASU();
        Companion = c0asu;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("arrival_version", 10, c0a2z, null);
        meta_arrival_version = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("playmode", 7, c0a2z, null);
        meta_playmode = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 1, c0a2z, null);
        meta_type = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("arrival_type", 9, c260330A2a, null);
        meta_arrival_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("new_arrival", 8, C260360A2d.LIZJ, null);
        meta_new_arrival = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("data_type", 6, c260330A2a, null);
        meta_data_type = c21247917yk6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("desc", 3, c260390A2g, null);
        meta_desc = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("interact_info", 5, new C21247617yh("webcast.api.linkmic_audience.LinkmicInteractItem.OpenPlatformInteractInfo"), AFLambdaS301S0000000_5.get$arr$(812));
        meta_interact_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(811));
        meta_icon = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk9, c21247917yk, c21247917yk3, c21247917yk10, c21247917yk7};
        InteractListResponse_LinkmicInteractItem__ProtoDecoder$Companion$META$1 interactListResponse_LinkmicInteractItem__ProtoDecoder$Companion$META$1 = new InteractListResponse_LinkmicInteractItem__ProtoDecoder$Companion$META$1(c0asu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.LinkmicInteractItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(InteractListResponse.LinkmicInteractItem.class, c21247617yh, arrayList, arrayList2, interactListResponse_LinkmicInteractItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InteractListResponse.LinkmicInteractItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASU.LIZ(flexDataNode);
    }
}
