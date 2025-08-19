package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0APM;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UnSilenceResponse__ProtoDecoder implements IProtoDecoder<UnSilenceResponse> {
    public static final C0APM Companion;
    public static final InterfaceC21248117ym<UnSilenceResponse> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0APM c0apm = new C0APM();
        Companion = c0apm;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 3, c0a2z, null);
        meta_version = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linker_content_map", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(985));
        meta_linker_content_map = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("client_ui_info", 5, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(983));
        meta_client_ui_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linked_users", 2, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(984));
        meta_linked_users = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        UnSilenceResponse__ProtoDecoder$Companion$META$1 unSilenceResponse__ProtoDecoder$Companion$META$1 = new UnSilenceResponse__ProtoDecoder$Companion$META$1(c0apm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UnSilenceResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(UnSilenceResponse.class, c21247617yh, arrayList, arrayList2, unSilenceResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UnSilenceResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APM.LIZ(flexDataNode);
    }
}
