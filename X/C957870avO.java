package X;

import com.bytedance.android.live.base.model.user.GiftExhibitionHomeStats;
import com.bytedance.android.live.base.model.user.GiftExhibitionHomeStats__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957870avO {
    public static GiftExhibitionHomeStats LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GiftExhibitionHomeStats giftExhibitionHomeStats = new GiftExhibitionHomeStats();
        GiftExhibitionHomeStats__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftExhibitionHomeStats__ProtoDecoder.meta_lighted_num;
        if (dataNode.contains(interfaceC21252217zR)) {
            giftExhibitionHomeStats.lightedNum = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftExhibitionHomeStats__ProtoDecoder.meta_unlighted_num;
        if (dataNode.contains(interfaceC21252217zR2)) {
            giftExhibitionHomeStats.unlightedNum = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GiftExhibitionHomeStats__ProtoDecoder.meta_exhibition_entrance_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            giftExhibitionHomeStats.url = (String) dataNode.get(interfaceC21252217zR3);
        }
        return giftExhibitionHomeStats;
    }
}
