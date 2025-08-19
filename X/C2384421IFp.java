package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.AnchorLevel__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384421IFp {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorLevel__ProtoDecoder.META;
    }

    public static C2384411IFo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2384411IFo c2384411IFo = new C2384411IFo();
        AnchorLevel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLevel__ProtoDecoder.meta_task_start_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2384411IFo.LJFF = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLevel__ProtoDecoder.meta_task_decrease_experience;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2384411IFo.LJI = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorLevel__ProtoDecoder.meta_task_end_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2384411IFo.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorLevel__ProtoDecoder.meta_task_target_experience;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2384411IFo.LJII = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AnchorLevel__ProtoDecoder.meta_small_icon;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2384411IFo.LJIIL = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AnchorLevel__ProtoDecoder.meta_profile_dialog_bg;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2384411IFo.LJIIIZ = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AnchorLevel__ProtoDecoder.meta_lowest_experience_this_level;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2384411IFo.LIZJ = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = AnchorLevel__ProtoDecoder.meta_task_start_experience;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2384411IFo.LJ = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = AnchorLevel__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2384411IFo.LIZ = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = AnchorLevel__ProtoDecoder.meta_experience;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2384411IFo.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = AnchorLevel__ProtoDecoder.meta_stage_level;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c2384411IFo.LJIIJJI = (ImageModel) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = AnchorLevel__ProtoDecoder.meta_highest_experience_this_level;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c2384411IFo.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR12)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = AnchorLevel__ProtoDecoder.meta_profile_dialog_bg_back;
        if (dataNode.contains(interfaceC21252217zR13)) {
            c2384411IFo.LJIIJ = (ImageModel) dataNode.get(interfaceC21252217zR13);
        }
        return c2384411IFo;
    }
}
