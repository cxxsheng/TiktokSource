package X;

import com.bytedance.android.livesdk.message.model.RemindMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481440oXr {
    public static InterfaceC21248117ym LIZIZ() {
        return RemindMessage__ProtoDecoder.META;
    }

    public static C1481430oXq LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1481430oXq c1481430oXq = new C1481430oXq();
        RemindMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RemindMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1481430oXq.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RemindMessage__ProtoDecoder.meta_notice_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1481430oXq.b = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RemindMessage__ProtoDecoder.meta_version;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1481430oXq.c = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RemindMessage__ProtoDecoder.meta_popup_window_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1481430oXq.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RemindMessage__ProtoDecoder.meta_popup_window_extra;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1481430oXq.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RemindMessage__ProtoDecoder.meta_style;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c1481430oXq.f = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RemindMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c1481430oXq.g = (Text) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RemindMessage__ProtoDecoder.meta_top_icon_url;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c1481430oXq.h = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RemindMessage__ProtoDecoder.meta_violation_reason;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c1481430oXq.i = (Text) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = RemindMessage__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c1481430oXq.j = (Text) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = RemindMessage__ProtoDecoder.meta_tips_title;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c1481430oXq.k = (Text) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = RemindMessage__ProtoDecoder.meta_tips_url;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c1481430oXq.l = (String) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = RemindMessage__ProtoDecoder.meta_notice_title;
        if (dataNode.contains(interfaceC21252217zR13)) {
            c1481430oXq.f3393m = (Text) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = RemindMessage__ProtoDecoder.meta_notice_content;
        if (dataNode.contains(interfaceC21252217zR14)) {
            c1481430oXq.n = (Text) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = RemindMessage__ProtoDecoder.meta_notice_time;
        if (dataNode.contains(interfaceC21252217zR15)) {
            c1481430oXq.o = ((Long) dataNode.get(interfaceC21252217zR15)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = RemindMessage__ProtoDecoder.meta_limit_notice_key;
        if (dataNode.contains(interfaceC21252217zR16)) {
            c1481430oXq.p = (String) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = RemindMessage__ProtoDecoder.meta_button_confirm;
        if (dataNode.contains(interfaceC21252217zR17)) {
            c1481430oXq.q = (Text) dataNode.get(interfaceC21252217zR17);
        }
        InterfaceC21252217zR interfaceC21252217zR18 = RemindMessage__ProtoDecoder.meta_button_cancel;
        if (dataNode.contains(interfaceC21252217zR18)) {
            c1481430oXq.r = (Text) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = RemindMessage__ProtoDecoder.meta_event_name;
        if (dataNode.contains(interfaceC21252217zR19)) {
            c1481430oXq.s = (String) dataNode.get(interfaceC21252217zR19);
        }
        InterfaceC21252217zR interfaceC21252217zR20 = RemindMessage__ProtoDecoder.meta_decoration_audited_content;
        if (dataNode.contains(interfaceC21252217zR20)) {
            c1481430oXq.f3394t = (String) dataNode.get(interfaceC21252217zR20);
        }
        InterfaceC21252217zR interfaceC21252217zR21 = RemindMessage__ProtoDecoder.meta_punish_time;
        if (dataNode.contains(interfaceC21252217zR21)) {
            c1481430oXq.u = ((Long) dataNode.get(interfaceC21252217zR21)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR22 = RemindMessage__ProtoDecoder.meta_countdown_time;
        if (dataNode.contains(interfaceC21252217zR22)) {
            c1481430oXq.v = ((Long) dataNode.get(interfaceC21252217zR22)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR23 = RemindMessage__ProtoDecoder.meta_education_url;
        if (dataNode.contains(interfaceC21252217zR23)) {
            c1481430oXq.w = (String) dataNode.get(interfaceC21252217zR23);
        }
        InterfaceC21252217zR interfaceC21252217zR24 = RemindMessage__ProtoDecoder.meta_education_task_record_id;
        if (dataNode.contains(interfaceC21252217zR24)) {
            c1481430oXq.x = ((Long) dataNode.get(interfaceC21252217zR24)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR25 = RemindMessage__ProtoDecoder.meta_log_extra;
        if (dataNode.contains(interfaceC21252217zR25)) {
            c1481430oXq.y = (String) dataNode.get(interfaceC21252217zR25);
        }
        InterfaceC21252217zR interfaceC21252217zR26 = RemindMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR26)) {
            c1481430oXq.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR26);
        }
        return c1481430oXq;
    }
}
