package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265920ANn {
    public static InterfaceC21248117ym LIZIZ() {
        return MatchEffect__ProtoDecoder.META;
    }

    public static MatchEffect LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MatchEffect matchEffect = new MatchEffect();
        ((ReflectiveFlexDataNode) matchEffect.getDataNode()).setupFieldValueMapFrom(dataNode);
        MatchEffect__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MatchEffect__ProtoDecoder.meta_show_effect;
        if (dataNode.contains(interfaceC21252217zR)) {
            matchEffect.showEffect = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MatchEffect__ProtoDecoder.meta_effect_resource;
        if (dataNode.contains(interfaceC21252217zR2)) {
            matchEffect.matchEffect = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return matchEffect;
    }
}
