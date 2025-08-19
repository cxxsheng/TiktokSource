package X;

import com.bytedance.android.live.profit.lottery.model.LotteryGetConfigResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21090217Yj {
    public static C21090317Yk LIZ(FlexDataNode dataNode) {
        List<C21090517Ym> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21090317Yk c21090317Yk = new C21090317Yk();
        LotteryGetConfigResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LotteryGetConfigResult__ProtoDecoder.meta_lottery_config_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c21090317Yk.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c21090317Yk;
        }
        c21090317Yk.LIZ = arrayList;
        return c21090317Yk;
    }
}
