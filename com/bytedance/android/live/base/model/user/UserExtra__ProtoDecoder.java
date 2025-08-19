package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265060AKf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserExtra__ProtoDecoder implements IProtoDecoder<UserExtra> {
    public static final C265060AKf Companion;
    public static final InterfaceC21248117ym<UserExtra> META;
    public static final InterfaceC21252217zR meta_anonymous_is_silence;
    public static final InterfaceC21252217zR meta_mystery_detail_jump_schema;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265060AKf c265060AKf = new C265060AKf();
        Companion = c265060AKf;
        C21247917yk c21247917yk = new C21247917yk("anonymous_is_silence", 1, C260360A2d.LIZJ, null);
        meta_anonymous_is_silence = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("mystery_detail_jump_schema", 2, C260390A2g.LIZJ, null);
        meta_mystery_detail_jump_schema = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        UserExtra__ProtoDecoder$Companion$META$1 userExtra__ProtoDecoder$Companion$META$1 = new UserExtra__ProtoDecoder$Companion$META$1(c265060AKf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.UserExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(UserExtra.class, c21247617yh, arrayList, userExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265060AKf.LIZ(flexDataNode);
    }
}
