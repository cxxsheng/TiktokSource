package X;

import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationRequest;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationRequest__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583570rCa {
    public static WordAssociationRequest LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        WordAssociationRequest wordAssociationRequest = new WordAssociationRequest();
        WordAssociationRequest__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WordAssociationRequest__ProtoDecoder.meta_spelling_content_encode;
        if (dataNode.contains(interfaceC21252217zR)) {
            wordAssociationRequest.LIZJ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WordAssociationRequest__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            wordAssociationRequest.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WordAssociationRequest__ProtoDecoder.meta_content_encode;
        if (dataNode.contains(interfaceC21252217zR3)) {
            wordAssociationRequest.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return wordAssociationRequest;
    }
}
