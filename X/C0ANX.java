package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANX {
    public static InterfaceC21248117ym LIZIZ() {
        return MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.META;
    }

    public static C0ANY LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANY c0any = new C0ANY();
        MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_refresh_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0any.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_emoji_displayd_dynamic_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0any.LIZLLL = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0any.LIZ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_trigger_reason;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0any.LJI = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_emoji_status_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0any.LIZJ = (IImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0any.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.meta_random_num;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0any.LJ = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        return c0any;
    }
}
