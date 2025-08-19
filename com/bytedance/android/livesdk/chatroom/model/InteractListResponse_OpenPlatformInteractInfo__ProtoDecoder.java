package com.bytedance.android.livesdk.chatroom.model;

import X.C0AS4;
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
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder implements IProtoDecoder<InteractListResponse.OpenPlatformInteractInfo> {
    public static final C0AS4 Companion;
    public static final InterfaceC21248117ym<InteractListResponse.OpenPlatformInteractInfo> META;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_interact_type;
    public static final InterfaceC21252217zR meta_interactive_screen_cast;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AS4 c0as4 = new C0AS4();
        Companion = c0as4;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 2, C260390A2g.LIZJ, null);
        meta_app_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("interactive_screen_cast", 3, C260360A2d.LIZJ, null);
        meta_interactive_screen_cast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("interact_type", 1, C260330A2a.LIZJ, null);
        meta_interact_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder$Companion$META$1 interactListResponse_OpenPlatformInteractInfo__ProtoDecoder$Companion$META$1 = new InteractListResponse_OpenPlatformInteractInfo__ProtoDecoder$Companion$META$1(c0as4);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.LinkmicInteractItem.OpenPlatformInteractInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(InteractListResponse.OpenPlatformInteractInfo.class, c21247617yh, arrayList, arrayList2, interactListResponse_OpenPlatformInteractInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InteractListResponse.OpenPlatformInteractInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AS4.LIZ(flexDataNode);
    }
}
