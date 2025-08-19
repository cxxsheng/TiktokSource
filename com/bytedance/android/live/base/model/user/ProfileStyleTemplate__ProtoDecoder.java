package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957050au4;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileStyleTemplate__ProtoDecoder implements IProtoDecoder<ProfileStyleTemplate> {
    public static final C957050au4 Companion;
    public static final InterfaceC21248117ym<ProfileStyleTemplate> META;
    public static final InterfaceC21252217zR meta_template_description;
    public static final InterfaceC21252217zR meta_template_id;
    public static final InterfaceC21252217zR meta_template_name;
    public static final InterfaceC21252217zR meta_template_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957050au4 c957050au4 = new C957050au4();
        Companion = c957050au4;
        C21247917yk c21247917yk = new C21247917yk("template_id", 1, C0A2Z.LIZJ, null);
        meta_template_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("template_name", 2, c260390A2g, null);
        meta_template_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("template_url", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(274));
        meta_template_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("template_description", 4, c260390A2g, null);
        meta_template_description = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        ProfileStyleTemplate__ProtoDecoder$Companion$META$1 profileStyleTemplate__ProtoDecoder$Companion$META$1 = new ProfileStyleTemplate__ProtoDecoder$Companion$META$1(c957050au4);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileStyleTemplate");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileStyleTemplate.class, c21247617yh, arrayList, profileStyleTemplate__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileStyleTemplate decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957050au4.LIZ(flexDataNode);
    }
}
