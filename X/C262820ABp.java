package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSPremiereToast;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSPremiereToast__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262820ABp {
    public static VSPremiereToast LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSPremiereToast vSPremiereToast = new VSPremiereToast();
        VSPremiereToast__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSPremiereToast__ProtoDecoder.meta_player_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSPremiereToast.playerToastText = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSPremiereToast__ProtoDecoder.meta_player_top_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSPremiereToast.playerTopText = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSPremiereToast__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            vSPremiereToast.icon = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VSPremiereToast__ProtoDecoder.meta_left_top_toast;
        if (dataNode.contains(interfaceC21252217zR4)) {
            vSPremiereToast.leftTopText = (String) dataNode.get(interfaceC21252217zR4);
        }
        return vSPremiereToast;
    }
}
