package X;

import com.bytedance.android.live.broadcastgame.api.model.response.EntranceInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263260ADh {
    public static C263270ADi LIZ(FlexDataNode dataNode) {
        List<C263290ADk> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263270ADi c263270ADi = new C263270ADi();
        EntranceInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EntranceInfoResponse__ProtoDecoder.meta_entrances;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c263270ADi.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c263270ADi;
        }
        c263270ADi.LIZ = arrayList;
        return c263270ADi;
    }
}
