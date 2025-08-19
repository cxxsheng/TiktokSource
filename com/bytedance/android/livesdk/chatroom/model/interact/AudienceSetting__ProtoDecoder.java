package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0ASN;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AudienceSetting__ProtoDecoder implements IProtoDecoder<AudienceSetting> {
    public static final C0ASN Companion;
    public static final InterfaceC21248117ym<AudienceSetting> META;
    public static final InterfaceC21252217zR meta_audio_chat_accept_need_verified;
    public static final InterfaceC21252217zR meta_audio_chat_only_accept_follower_apply;
    public static final InterfaceC21252217zR meta_big_party_accept_need_verified;
    public static final InterfaceC21252217zR meta_big_party_only_accept_follower_apply;
    public static final InterfaceC21252217zR meta_intimate_chat_accept_need_verified;
    public static final InterfaceC21252217zR meta_intimate_chat_only_accept_follower_apply;
    public static final InterfaceC21252217zR meta_intimate_chat_only_join_through_invitation;
    public static final InterfaceC21252217zR meta_is_turn_on;
    public static final InterfaceC21252217zR meta_settings;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASN c0asn = new C0ASN();
        Companion = c0asn;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("big_party_accept_need_verified", 2, c260360A2d, null);
        meta_big_party_accept_need_verified = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("big_party_only_accept_follower_apply", 3, c260360A2d, null);
        meta_big_party_only_accept_follower_apply = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("audio_chat_accept_need_verified", 100, c260360A2d, null);
        meta_audio_chat_accept_need_verified = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audio_chat_only_accept_follower_apply", 101, c260360A2d, null);
        meta_audio_chat_only_accept_follower_apply = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_turn_on", 1, C260330A2a.LIZJ, null);
        meta_is_turn_on = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("intimate_chat_only_join_through_invitation", 7, c260360A2d, null);
        meta_intimate_chat_only_join_through_invitation = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("settings", CameraPositionSearchWaitTime.DEFAULT, new C1607280rop(new C21247617yh("webcast.data.LinkmicSetting")), AFLambdaS301S0000000_5.get$arr$(877));
        meta_settings = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("intimate_chat_only_accept_follower_apply", 4, c260360A2d, null);
        meta_intimate_chat_only_accept_follower_apply = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("intimate_chat_accept_need_verified", 8, c260360A2d, null);
        meta_intimate_chat_accept_need_verified = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk2, c21247917yk8, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk9};
        AudienceSetting__ProtoDecoder$Companion$META$1 audienceSetting__ProtoDecoder$Companion$META$1 = new AudienceSetting__ProtoDecoder$Companion$META$1(c0asn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetSettingsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(AudienceSetting.class, c21247617yh, arrayList, arrayList2, audienceSetting__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AudienceSetting decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASN.LIZ(flexDataNode);
    }
}
