package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0AL8;
import X.C0AL9;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ProfileStyleParamsInUser__ProtoDecoder implements IProtoDecoder<C0AL9> {
    public static final C0AL8 Companion;
    public static final InterfaceC21248117ym<C0AL9> META;
    public static final InterfaceC21252217zR meta_profile_style;
    public static final InterfaceC21252217zR meta_smart_switch;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AL8 c0al8 = new C0AL8();
        Companion = c0al8;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("smart_switch", 2, c0a2z, null);
        meta_smart_switch = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("profile_style", 1, c0a2z, null);
        meta_profile_style = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ProfileStyleParamsInUser__ProtoDecoder$Companion$META$1 profileStyleParamsInUser__ProtoDecoder$Companion$META$1 = new ProfileStyleParamsInUser__ProtoDecoder$Companion$META$1(c0al8);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.ProfileStyleParams");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AL9.class, c21247617yh, arrayList, profileStyleParamsInUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AL9 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AL8.LIZ(flexDataNode);
    }
}
