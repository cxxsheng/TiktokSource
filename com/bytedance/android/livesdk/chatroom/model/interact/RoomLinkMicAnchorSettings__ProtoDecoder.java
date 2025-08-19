package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0AKS;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomLinkMicAnchorSettings__ProtoDecoder implements IProtoDecoder<RoomLinkMicAnchorSettings> {
    public static final C0AKS Companion;
    public static final InterfaceC21248117ym<RoomLinkMicAnchorSettings> META;
    public static final InterfaceC21252217zR meta_settings;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_settings$_anonymous_() {
        return C21247217yd.LIZJ(ILinkmicSetting.class);
    }

    static {
        C0AKS c0aks = new C0AKS();
        Companion = c0aks;
        C21247917yk c21247917yk = new C21247917yk("settings", 1, new C1607280rop(new C21247617yh("webcast.data.LinkmicSetting")), new AObjectS15S0000000_5(113));
        meta_settings = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RoomLinkMicAnchorSettings__ProtoDecoder$Companion$META$1 roomLinkMicAnchorSettings__ProtoDecoder$Companion$META$1 = new RoomLinkMicAnchorSettings__ProtoDecoder$Companion$META$1(c0aks);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomLinkMicAnchorSettingsSyncData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomLinkMicAnchorSettings.class, c21247617yh, arrayList, roomLinkMicAnchorSettings__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomLinkMicAnchorSettings decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AKS.LIZ(flexDataNode);
    }
}
