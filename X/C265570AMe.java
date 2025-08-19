package X;

import com.bytedance.android.livesdkapi.depend.model.live.MvpListInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265570AMe {
    public static InterfaceC21248117ym LIZIZ() {
        return MvpListInfo__ProtoDecoder.META;
    }

    public static C265580AMf LIZ(FlexDataNode dataNode) {
        List<C265600AMh> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265580AMf c265580AMf = new C265580AMf();
        MvpListInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MvpListInfo__ProtoDecoder.meta_anchor_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265580AMf.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MvpListInfo__ProtoDecoder.meta_rank_list;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c265580AMf.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c265580AMf;
        }
        c265580AMf.LIZIZ = arrayList;
        return c265580AMf;
    }
}
