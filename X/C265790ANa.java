package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.easteregg.EasterEggData;
import com.bytedance.android.livesdkapi.depend.model.live.easteregg.EasterEggData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265790ANa {
    public static InterfaceC21248117ym LIZIZ() {
        return EasterEggData__ProtoDecoder.META;
    }

    public static EasterEggData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EasterEggData easterEggData = new EasterEggData();
        EasterEggData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EasterEggData__ProtoDecoder.meta_entrance_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            easterEggData.entranceIcon = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EasterEggData__ProtoDecoder.meta_effects_num;
        if (dataNode.contains(interfaceC21252217zR2)) {
            easterEggData.effectsNum = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EasterEggData__ProtoDecoder.meta_start_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            easterEggData.startCount = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EasterEggData__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            easterEggData.count = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = EasterEggData__ProtoDecoder.meta_has_easter_egg;
        if (dataNode.contains(interfaceC21252217zR5)) {
            easterEggData.hasEasterEgg = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = EasterEggData__ProtoDecoder.meta_total_stage;
        if (dataNode.contains(interfaceC21252217zR6)) {
            easterEggData.totalStage = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = EasterEggData__ProtoDecoder.meta_panel_url;
        if (dataNode.contains(interfaceC21252217zR7)) {
            easterEggData.panelUrl = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = EasterEggData__ProtoDecoder.meta_end_count;
        if (dataNode.contains(interfaceC21252217zR8)) {
            easterEggData.endCount = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = EasterEggData__ProtoDecoder.meta_stage;
        if (dataNode.contains(interfaceC21252217zR9)) {
            easterEggData.stage = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        return easterEggData;
    }
}
