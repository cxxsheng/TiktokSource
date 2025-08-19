package X;

import com.bytedance.android.livesdkapi.depend.model.live.AdaptionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269000AZj {
    public static InterfaceC21248117ym LIZIZ() {
        return StreamUrlExtra__ProtoDecoder.META;
    }

    public static StreamUrlExtra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        StreamUrlExtra streamUrlExtra = new StreamUrlExtra();
        ((ReflectiveFlexDataNode) streamUrlExtra.getDataNode()).setupFieldValueMapFrom(dataNode);
        StreamUrlExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = StreamUrlExtra__ProtoDecoder.meta_fps;
        if (dataNode.contains(interfaceC21252217zR)) {
            streamUrlExtra.fps = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = StreamUrlExtra__ProtoDecoder.meta_sw_roi;
        if (dataNode.contains(interfaceC21252217zR2)) {
            streamUrlExtra.isSwRoi = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = StreamUrlExtra__ProtoDecoder.meta_max_bitrate;
        if (dataNode.contains(interfaceC21252217zR3)) {
            streamUrlExtra.maxBitrate = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = StreamUrlExtra__ProtoDecoder.meta_bitrate_adapt_strategy;
        if (dataNode.contains(interfaceC21252217zR4)) {
            streamUrlExtra.bitrateAdaptStrategy = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = StreamUrlExtra__ProtoDecoder.meta_h265_enable;
        if (dataNode.contains(interfaceC21252217zR5)) {
            streamUrlExtra.enableH265 = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = StreamUrlExtra__ProtoDecoder.meta_gop_sec;
        if (dataNode.contains(interfaceC21252217zR6)) {
            streamUrlExtra.gopSec = ((Long) dataNode.get(interfaceC21252217zR6)).floatValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = StreamUrlExtra__ProtoDecoder.meta_default_bitrate;
        if (dataNode.contains(interfaceC21252217zR7)) {
            streamUrlExtra.defaultBitrate = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = StreamUrlExtra__ProtoDecoder.meta_video_profile;
        if (dataNode.contains(interfaceC21252217zR8)) {
            streamUrlExtra.profile = ((Long) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = StreamUrlExtra__ProtoDecoder.meta_anchor_interact_profile;
        if (dataNode.contains(interfaceC21252217zR9)) {
            streamUrlExtra.anchorInteractProfile = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = StreamUrlExtra__ProtoDecoder.meta_roi;
        if (dataNode.contains(interfaceC21252217zR10)) {
            streamUrlExtra.isRoi = ((Boolean) dataNode.get(interfaceC21252217zR10)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = StreamUrlExtra__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR11)) {
            streamUrlExtra.height = ((Long) dataNode.get(interfaceC21252217zR11)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = StreamUrlExtra__ProtoDecoder.meta_hardware_encode;
        if (dataNode.contains(interfaceC21252217zR12)) {
            streamUrlExtra.hardwareEncode = ((Boolean) dataNode.get(interfaceC21252217zR12)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = StreamUrlExtra__ProtoDecoder.meta_audience_interact_profile;
        if (dataNode.contains(interfaceC21252217zR13)) {
            streamUrlExtra.audienceInteractProfile = ((Long) dataNode.get(interfaceC21252217zR13)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR14 = StreamUrlExtra__ProtoDecoder.meta_min_bitrate;
        if (dataNode.contains(interfaceC21252217zR14)) {
            streamUrlExtra.minBitrate = ((Long) dataNode.get(interfaceC21252217zR14)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = StreamUrlExtra__ProtoDecoder.meta_bframe_enable;
        if (dataNode.contains(interfaceC21252217zR15)) {
            streamUrlExtra.enableBFrame = ((Boolean) dataNode.get(interfaceC21252217zR15)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = StreamUrlExtra__ProtoDecoder.meta_super_resolution;
        if (dataNode.contains(interfaceC21252217zR16)) {
            streamUrlExtra.srConfig = (StreamUrlExtra.SrConfig) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = StreamUrlExtra__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR17)) {
            streamUrlExtra.width = ((Long) dataNode.get(interfaceC21252217zR17)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = StreamUrlExtra__ProtoDecoder.meta_adaption_info;
        if (dataNode.contains(interfaceC21252217zR18)) {
            streamUrlExtra.adaptionInfo = (AdaptionInfo) dataNode.get(interfaceC21252217zR18);
        }
        return streamUrlExtra;
    }
}
