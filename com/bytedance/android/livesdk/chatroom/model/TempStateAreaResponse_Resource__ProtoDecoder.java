package com.bytedance.android.livesdk.chatroom.model;

import X.C07A8;
import X.C0AS2;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TempStateAreaResponse_Resource__ProtoDecoder implements IProtoDecoder<C07A8> {
    public static final C0AS2 Companion;
    public static final InterfaceC21248117ym<C07A8> META;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AS2 c0as2 = new C0AS2();
        Companion = c0as2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("icon", 2, c260390A2g, null);
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, c260390A2g, null);
        meta_extra = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_DESC, 3, c260390A2g, null);
        meta_description = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        TempStateAreaResponse_Resource__ProtoDecoder$Companion$META$1 tempStateAreaResponse_Resource__ProtoDecoder$Companion$META$1 = new TempStateAreaResponse_Resource__ProtoDecoder$Companion$META$1(c0as2);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TempStateAreaResponse.Resource");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C07A8.class, c21247617yh, arrayList, tempStateAreaResponse_Resource__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07A8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AS2.LIZ(flexDataNode);
    }
}
