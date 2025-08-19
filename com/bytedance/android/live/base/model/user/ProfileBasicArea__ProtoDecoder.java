package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C956870atm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileBasicArea__ProtoDecoder implements IProtoDecoder<ProfileBasicArea> {
    public static final C956870atm Companion;
    public static final InterfaceC21248117ym<ProfileBasicArea> META;
    public static final InterfaceC21252217zR meta_grade_icon;
    public static final InterfaceC21252217zR meta_has_owned_public_groups;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956870atm c956870atm = new C956870atm();
        Companion = c956870atm;
        C21247917yk c21247917yk = new C21247917yk("grade_icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(231));
        meta_grade_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("has_owned_public_groups", 2, C260330A2a.LIZJ, null);
        meta_has_owned_public_groups = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ProfileBasicArea__ProtoDecoder$Companion$META$1 profileBasicArea__ProtoDecoder$Companion$META$1 = new ProfileBasicArea__ProtoDecoder$Companion$META$1(c956870atm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileBasicArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileBasicArea.class, c21247617yh, arrayList, profileBasicArea__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileBasicArea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956870atm.LIZ(flexDataNode);
    }
}
