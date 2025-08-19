package X;

import com.bytedance.android.live.profit.lottery.model.LotteryConfigInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21090417Yl {
    public static C21090517Ym LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21090517Ym c21090517Ym = new C21090517Ym();
        LotteryConfigInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LotteryConfigInfo__ProtoDecoder.meta_count_downs;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c21090517Ym.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c21090517Ym;
        }
        c21090517Ym.LIZ = arrayList;
        return c21090517Ym;
    }
}
