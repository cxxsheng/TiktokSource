package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.DefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.DefinitionInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AB9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AB9 {
    public static DefinitionInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        DefinitionInfo definitionInfo = new DefinitionInfo();
        ((ReflectiveFlexDataNode) definitionInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        DefinitionInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DefinitionInfo__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            definitionInfo.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DefinitionInfo__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR2)) {
            definitionInfo.key = (String) dataNode.get(interfaceC21252217zR2);
        }
        return definitionInfo;
    }
}
