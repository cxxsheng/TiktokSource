package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C263930AFw;
import X.C263940AFx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserExtraInfo__ProtoDecoder implements IProtoDecoder<C263940AFx> {
    public static final C263930AFw Companion;
    public static final InterfaceC21248117ym<C263940AFx> META;
    public static final InterfaceC21252217zR meta_is_contract;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263930AFw c263930AFw = new C263930AFw();
        Companion = c263930AFw;
        C21247917yk c21247917yk = new C21247917yk("is_contract", 1, C260360A2d.LIZJ, null);
        meta_is_contract = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        UserExtraInfo__ProtoDecoder$Companion$META$1 userExtraInfo__ProtoDecoder$Companion$META$1 = new UserExtraInfo__ProtoDecoder$Companion$META$1(c263930AFw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.ExtraInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C263940AFx.class, c21247617yh, arrayList, userExtraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263940AFx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263930AFw.LIZ(flexDataNode);
    }
}
