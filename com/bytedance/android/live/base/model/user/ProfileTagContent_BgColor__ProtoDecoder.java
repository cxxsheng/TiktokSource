package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C956930ats;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTagContent_BgColor__ProtoDecoder implements IProtoDecoder<ProfileTagContent.BgColor> {
    public static final C956930ats Companion;
    public static final InterfaceC21248117ym<ProfileTagContent.BgColor> META;
    public static final InterfaceC21252217zR meta_bg_color_end;
    public static final InterfaceC21252217zR meta_bg_color_start;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956930ats c956930ats = new C956930ats();
        Companion = c956930ats;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("bg_color_start", 1, c260390A2g, null);
        meta_bg_color_start = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_color_end", 2, c260390A2g, null);
        meta_bg_color_end = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ProfileTagContent_BgColor__ProtoDecoder$Companion$META$1 profileTagContent_BgColor__ProtoDecoder$Companion$META$1 = new ProfileTagContent_BgColor__ProtoDecoder$Companion$META$1(c956930ats);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.BgColor");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileTagContent.BgColor.class, c21247617yh, arrayList, profileTagContent_BgColor__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileTagContent.BgColor decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956930ats.LIZ(flexDataNode);
    }
}
