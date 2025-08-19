package X;

import com.bytedance.android.livesdk.message.model.GameCPUserDownloadMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463609eJ {
    public static InterfaceC21248117ym LIZIZ() {
        return GameCPUserDownloadMessage__ProtoDecoder.META;
    }

    public static C2463709eK LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2463709eK c2463709eK = new C2463709eK();
        GameCPUserDownloadMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameCPUserDownloadMessage__ProtoDecoder.meta_user_nick_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2463709eK.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameCPUserDownloadMessage__ProtoDecoder.meta_user_download_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2463709eK.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameCPUserDownloadMessage__ProtoDecoder.meta_user_download_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2463709eK.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameCPUserDownloadMessage__ProtoDecoder.meta_download_game_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2463709eK.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GameCPUserDownloadMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2463709eK.e = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GameCPUserDownloadMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2463709eK.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2463709eK;
    }
}
