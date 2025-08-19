package X;

import com.bytedance.android.livesdkapi.message.PatternRef;
import com.bytedance.android.livesdkapi.message.PatternRef__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265970ANs {
    public static InterfaceC21248117ym LIZIZ() {
        return PatternRef__ProtoDecoder.META;
    }

    public static PatternRef LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PatternRef patternRef = new PatternRef();
        ((ReflectiveFlexDataNode) patternRef.getDataNode()).setupFieldValueMapFrom(dataNode);
        PatternRef__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PatternRef__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            patternRef.key = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PatternRef__ProtoDecoder.meta_default_pattern;
        if (dataNode.contains(interfaceC21252217zR2)) {
            patternRef.defaultPattern = (String) dataNode.get(interfaceC21252217zR2);
        }
        return patternRef;
    }
}
