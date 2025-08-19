package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage_ImageInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2525509oI {
    public static InterfaceC21248117ym LIZIZ() {
        return PrizeNoticeMessage_ImageInfo__ProtoDecoder.META;
    }

    public static PrizeNoticeMessage.ImageInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PrizeNoticeMessage.ImageInfo imageInfo = new PrizeNoticeMessage.ImageInfo();
        ((ReflectiveFlexDataNode) imageInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        PrizeNoticeMessage_ImageInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_img;
        if (dataNode.contains(interfaceC21252217zR)) {
            imageInfo.img = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_start;
        if (dataNode.contains(interfaceC21252217zR2)) {
            imageInfo.start = ((Integer) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            imageInfo.duration = ((Integer) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR4)) {
            imageInfo.x = ((Integer) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR5)) {
            imageInfo.y = ((Integer) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR6)) {
            imageInfo.width = ((Integer) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR7)) {
            imageInfo.height = ((Integer) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = PrizeNoticeMessage_ImageInfo__ProtoDecoder.meta_need_circle;
        if (dataNode.contains(interfaceC21252217zR8)) {
            imageInfo.needCircle = ((Boolean) dataNode.get(interfaceC21252217zR8)).booleanValue();
        }
        return imageInfo;
    }
}
