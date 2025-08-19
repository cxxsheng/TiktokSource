package X;

import com.bytedance.android.livesdk.message.model.TextEffect;
import com.bytedance.android.livesdk.message.model.TextEffect__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQL {
    public static InterfaceC21248117ym LIZIZ() {
        return TextEffect__ProtoDecoder.META;
    }

    public static TextEffect LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextEffect textEffect = new TextEffect();
        ((ReflectiveFlexDataNode) textEffect.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextEffect__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextEffect__ProtoDecoder.meta_portrait;
        if (dataNode.contains(interfaceC21252217zR)) {
            textEffect.portraitDetail = (TextEffect.Detail) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextEffect__ProtoDecoder.meta_landscape;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textEffect.landscapeDetail = (TextEffect.Detail) dataNode.get(interfaceC21252217zR2);
        }
        return textEffect;
    }
}
