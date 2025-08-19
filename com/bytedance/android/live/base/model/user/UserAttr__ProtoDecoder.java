package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C266620AQf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserAttr__ProtoDecoder implements IProtoDecoder<UserAttr> {
    public static final C266620AQf Companion;
    public static final InterfaceC21248117ym<UserAttr> META;
    public static final InterfaceC21252217zR meta_admin_privileges;
    public static final InterfaceC21252217zR meta_is_admin;
    public static final InterfaceC21252217zR meta_is_muted;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266620AQf c266620AQf = new C266620AQf();
        Companion = c266620AQf;
        C21247917yk c21247917yk = new C21247917yk("admin_privileges", 4, new C1607280rop(C260330A2a.LIZJ), null);
        meta_admin_privileges = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("is_muted", 1, c260360A2d, null);
        meta_is_muted = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_admin", 2, c260360A2d, null);
        meta_is_admin = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        UserAttr__ProtoDecoder$Companion$META$1 userAttr__ProtoDecoder$Companion$META$1 = new UserAttr__ProtoDecoder$Companion$META$1(c266620AQf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.UserAttr");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(UserAttr.class, c21247617yh, arrayList, arrayList2, userAttr__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserAttr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266620AQf.LIZ(flexDataNode);
    }
}
