package X;

import com.bytedance.android.livesdk.chatroom.model.ConnectPage;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09iZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2490009iZ {
    public static InterfaceC21248117ym LIZIZ() {
        return EnterRoomExtra__ProtoDecoder.META;
    }

    public static EnterRoomExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EnterRoomExtra enterRoomExtra = new EnterRoomExtra();
        EnterRoomExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EnterRoomExtra__ProtoDecoder.meta_digg_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            enterRoomExtra.diggColor = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EnterRoomExtra__ProtoDecoder.meta_pay_scores;
        if (dataNode.contains(interfaceC21252217zR2)) {
            enterRoomExtra.payScores = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EnterRoomExtra__ProtoDecoder.meta_enter_msg;
        if (dataNode.contains(interfaceC21252217zR3)) {
            enterRoomExtra.memberMessage = (C1621690sC4) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EnterRoomExtra__ProtoDecoder.meta_is_official_channel;
        if (dataNode.contains(interfaceC21252217zR4)) {
            enterRoomExtra.isOfficialChannel = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = EnterRoomExtra__ProtoDecoder.meta_connect_page;
        if (dataNode.contains(interfaceC21252217zR5)) {
            enterRoomExtra.mConnectPage = (ConnectPage) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = EnterRoomExtra__ProtoDecoder.meta_city_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            enterRoomExtra.cityName = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = EnterRoomExtra__ProtoDecoder.meta_signature;
        if (dataNode.contains(interfaceC21252217zR7)) {
            enterRoomExtra.rSignature = (String) dataNode.get(interfaceC21252217zR7);
        }
        return enterRoomExtra;
    }
}
