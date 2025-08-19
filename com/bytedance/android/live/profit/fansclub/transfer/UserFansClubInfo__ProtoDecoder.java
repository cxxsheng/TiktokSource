package com.bytedance.android.live.profit.fansclub.transfer;

import X.C0A2Z;
import X.C17XK;
import X.C17XW;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UserFansClubInfo__ProtoDecoder implements IProtoDecoder<C17XK> {
    public static final C17XW Companion;
    public static final InterfaceC21248117ym<C17XK> META;
    public static final InterfaceC21252217zR meta_club_name;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754645358937L;

    static {
        C17XW c17xw = new C17XW();
        Companion = c17xw;
        C21247917yk c21247917yk = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("club_name", 7, C260390A2g.LIZJ, null);
        meta_club_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("level", 2, C0A2Z.LIZJ, null);
        meta_level = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        UserFansClubInfo__ProtoDecoder$Companion$META$1 userFansClubInfo__ProtoDecoder$Companion$META$1 = new UserFansClubInfo__ProtoDecoder$Companion$META$1(c17xw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UserFansclubInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C17XK.class, c21247617yh, arrayList, userFansClubInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C17XK decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C17XW.LIZ(flexDataNode);
    }
}
