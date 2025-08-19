package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.PriceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PriceInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262440AAd {
    public static PriceInfo LIZ(FlexDataNode dataNode) {
        List<PriceInfo.StandardMoney> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PriceInfo priceInfo = new PriceInfo();
        ((ReflectiveFlexDataNode) priceInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        PriceInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PriceInfo__ProtoDecoder.meta_priceList;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (priceInfo.priceList == null) {
                arrayList = new ArrayList<>();
            }
            return priceInfo;
        }
        priceInfo.priceList = arrayList;
        return priceInfo;
    }
}
