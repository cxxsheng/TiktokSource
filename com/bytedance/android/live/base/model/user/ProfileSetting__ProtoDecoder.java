package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C957160auF;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileSetting__ProtoDecoder implements IProtoDecoder<ProfileSetting> {
    public static final C957160auF Companion;
    public static final InterfaceC21248117ym<ProfileSetting> META;
    public static final InterfaceC21252217zR meta_show_setting;
    public static final InterfaceC21252217zR meta_style_template;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957160auF c957160auF = new C957160auF();
        Companion = c957160auF;
        C21247917yk c21247917yk = new C21247917yk("show_setting", 1, C0A2Z.LIZJ, null);
        meta_show_setting = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("style_template", 2, new C1607280rop(new C21247617yh("webcast.api.user.ProfileStyleTemplate")), AFLambdaS320S0000000_22.get$arr$(272));
        meta_style_template = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ProfileSetting__ProtoDecoder$Companion$META$1 profileSetting__ProtoDecoder$Companion$META$1 = new ProfileSetting__ProtoDecoder$Companion$META$1(c957160auF);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSetting");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileSetting.class, c21247617yh, arrayList, profileSetting__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileSetting decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957160auF.LIZ(flexDataNode);
    }
}
