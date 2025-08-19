package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.interact.PunishEffect;
import com.bytedance.android.livesdk.chatroom.model.interact.PunishEffect__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AR1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR1 {
    public static InterfaceC21248117ym LIZIZ() {
        return PunishEffect__ProtoDecoder.META;
    }

    public static PunishEffect LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PunishEffect punishEffect = new PunishEffect();
        PunishEffect__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PunishEffect__ProtoDecoder.meta_effect_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            punishEffect.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PunishEffect__ProtoDecoder.meta_effect_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            punishEffect.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PunishEffect__ProtoDecoder.meta_effect_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            punishEffect.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PunishEffect__ProtoDecoder.meta_lowest_score;
        if (dataNode.contains(interfaceC21252217zR4)) {
            punishEffect.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PunishEffect__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR5)) {
            punishEffect.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PunishEffect__ProtoDecoder.meta_need_medicine_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            punishEffect.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = PunishEffect__ProtoDecoder.meta_usable;
        if (dataNode.contains(interfaceC21252217zR7)) {
            punishEffect.LJI = ((Boolean) dataNode.get(interfaceC21252217zR7)).booleanValue();
        }
        return punishEffect;
    }
}
