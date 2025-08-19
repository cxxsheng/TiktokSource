package X;

import com.bytedance.android.livesdk.gift.platform.core.model.GiftExtraParam__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644510sms {
    public static C1643810slk LIZ(FlexDataNode dataNode) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1643810slk c1643810slk = new C1643810slk();
        GiftExtraParam__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftExtraParam__ProtoDecoder.meta_predict_dict;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1643810slk.LIZ == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return c1643810slk;
        }
        c1643810slk.LIZ = linkedHashMap;
        return c1643810slk;
    }
}
