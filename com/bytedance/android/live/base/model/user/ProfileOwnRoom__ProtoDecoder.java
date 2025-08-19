package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C956900atp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileOwnRoom__ProtoDecoder implements IProtoDecoder<ProfileOwnRoom> {
    public static final C956900atp Companion;
    public static final InterfaceC21248117ym<ProfileOwnRoom> META;
    public static final InterfaceC21252217zR meta_room_ids;
    public static final InterfaceC21252217zR meta_room_ids_display;
    public static final InterfaceC21252217zR meta_room_ids_str;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956900atp c956900atp = new C956900atp();
        Companion = c956900atp;
        C21247917yk c21247917yk = new C21247917yk("room_ids", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_room_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_ids_str", 2, new C1607280rop(C260390A2g.LIZJ), null);
        meta_room_ids_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_ids_display", 3, new C1607280rop(C260330A2a.LIZJ), null);
        meta_room_ids_display = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        ProfileOwnRoom__ProtoDecoder$Companion$META$1 profileOwnRoom__ProtoDecoder$Companion$META$1 = new ProfileOwnRoom__ProtoDecoder$Companion$META$1(c956900atp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.OwnRoom");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ProfileOwnRoom.class, c21247617yh, arrayList, profileOwnRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileOwnRoom decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956900atp.LIZ(flexDataNode);
    }
}
