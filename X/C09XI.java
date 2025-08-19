package X;

import com.bytedance.android.livesdk.message.model.ag.LinkInfo;
import com.bytedance.android.livesdk.message.model.ag.News;
import com.bytedance.android.livesdk.message.model.ag.News__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XI {
    public static InterfaceC21248117ym LIZIZ() {
        return News__ProtoDecoder.META;
    }

    public static News LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        News news = new News();
        News__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = News__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            news.title = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = News__ProtoDecoder.meta_update_time_ms;
        if (dataNode.contains(interfaceC21252217zR2)) {
            news.update_time_ms = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = News__ProtoDecoder.meta_link_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            news.link_info = (LinkInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = News__ProtoDecoder.meta_unique_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            news.unique_id = (String) dataNode.get(interfaceC21252217zR4);
        }
        return news;
    }
}
