package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C956110asY;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileStyleParams__ProtoDecoder implements IProtoDecoder<ProfileStyleParams> {
    public static final C956110asY Companion;
    public static final InterfaceC21248117ym<ProfileStyleParams> META;
    public static final InterfaceC21252217zR meta_profile_head_height;
    public static final InterfaceC21252217zR meta_profile_style;
    public static final InterfaceC21252217zR meta_profile_style_smart_switch;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956110asY c956110asY = new C956110asY();
        Companion = c956110asY;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("profile_style", 1, c0a2z, null);
        meta_profile_style = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("profile_head_height", 4, c0a2z, null);
        meta_profile_head_height = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("profile_style_smart_switch", 5, c0a2z, null);
        meta_profile_style_smart_switch = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        ProfileStyleParams__ProtoDecoder$Companion$META$1 profileStyleParams__ProtoDecoder$Companion$META$1 = new ProfileStyleParams__ProtoDecoder$Companion$META$1(c956110asY);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileStyleParams");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ProfileStyleParams.class, c21247617yh, arrayList, profileStyleParams__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileStyleParams decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956110asY.LIZ(flexDataNode);
    }
}
