package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C956950atu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileSkin__ProtoDecoder implements IProtoDecoder<ProfileSkin> {
    public static final C956950atu Companion;
    public static final InterfaceC21248117ym<ProfileSkin> META;
    public static final InterfaceC21252217zR meta_skin;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956950atu c956950atu = new C956950atu();
        Companion = c956950atu;
        C21247917yk c21247917yk = new C21247917yk("skin", 1, new C21247617yh("webcast.api.user.ProfileSkin.Skin"), AFLambdaS320S0000000_22.get$arr$(273));
        meta_skin = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ProfileSkin__ProtoDecoder$Companion$META$1 profileSkin__ProtoDecoder$Companion$META$1 = new ProfileSkin__ProtoDecoder$Companion$META$1(c956950atu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ProfileSkin.class, c21247617yh, arrayList, profileSkin__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileSkin decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956950atu.LIZ(flexDataNode);
    }
}
