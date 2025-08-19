package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C267030ARu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ApplyResult__ProtoDecoder implements IProtoDecoder<ApplyResult> {
    public static final C267030ARu Companion;
    public static final InterfaceC21248117ym<ApplyResult> META;
    public static final InterfaceC21252217zR meta_auto_join;
    public static final InterfaceC21252217zR meta_auto_join_full;
    public static final InterfaceC21252217zR meta_early_init_rtc_engine_data;
    public static final InterfaceC21252217zR meta_fast_match_display_text;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_linker_session_id;
    public static final InterfaceC21252217zR meta_linkmic_id;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_mic_pos_tag_info;
    public static final InterfaceC21252217zR meta_prompts;
    public static final InterfaceC21252217zR meta_silence_status;
    public static final InterfaceC21252217zR meta_sub_rtc_ext_info;
    public static final InterfaceC21252217zR meta_vendor;
    public static final InterfaceC21252217zR meta_waiting_list_offset;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267030ARu c267030ARu = new C267030ARu();
        Companion = c267030ARu;
        C21247917yk c21247917yk = new C21247917yk("mic_pos_tag_info", 12, new C21247617yh("webcast.data.MicPosTagInfo"), AFLambdaS301S0000000_5.get$arr$(778));
        meta_mic_pos_tag_info = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("vendor", 2, c260330A2a, null);
        meta_vendor = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("sub_rtc_ext_info", 15, c260390A2g, null);
        meta_sub_rtc_ext_info = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("waiting_list_offset", 8, c0a2z, null);
        meta_waiting_list_offset = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("silence_status", 9, c260330A2a, null);
        meta_silence_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("early_init_rtc_engine_data", 13, new C21247617yh("webcast.data.EarlyInitRtcEnginelData"), AFLambdaS301S0000000_5.get$arr$(776));
        meta_early_init_rtc_engine_data = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("linker_session_id", 14, c260390A2g, null);
        meta_linker_session_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("fast_match_display_text", 10, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(777));
        meta_fast_match_display_text = c21247917yk8;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("auto_join_full", 7, c260360A2d, null);
        meta_auto_join_full = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("prompts", 3, c260390A2g, null);
        meta_prompts = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("linkmic_id_str", 4, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("link_type", 11, c260330A2a, null);
        meta_link_type = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("linkmic_id", 1, c0a2z, null);
        meta_linkmic_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("auto_join", 5, c260360A2d, null);
        meta_auto_join = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk8, c21247917yk7, c21247917yk9, c21247917yk11, c21247917yk12, c21247917yk13, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk14, c21247917yk10};
        ApplyResult__ProtoDecoder$Companion$META$1 applyResult__ProtoDecoder$Companion$META$1 = new ApplyResult__ProtoDecoder$Companion$META$1(c267030ARu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ApplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247817yj(ApplyResult.class, c21247617yh, arrayList, arrayList2, applyResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ApplyResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267030ARu.LIZ(flexDataNode);
    }
}
