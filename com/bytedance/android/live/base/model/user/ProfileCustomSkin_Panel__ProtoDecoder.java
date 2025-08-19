package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260370A2e;
import X.C957080au7;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin_Panel__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.Panel> {
    public static final C957080au7 Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.Panel> META;
    public static final InterfaceC21252217zR meta_close_interval;
    public static final InterfaceC21252217zR meta_close_rate_curve;
    public static final InterfaceC21252217zR meta_open_interval;
    public static final InterfaceC21252217zR meta_open_rate_curve;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957080au7 c957080au7 = new C957080au7();
        Companion = c957080au7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("open_interval", 1, c0a2z, null);
        meta_open_interval = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("close_interval", 2, c0a2z, null);
        meta_close_interval = c21247917yk2;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("open_rate_curve", 3, new C1607280rop(c260370A2e), null);
        meta_open_rate_curve = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("close_rate_curve", 4, new C1607280rop(c260370A2e), null);
        meta_close_rate_curve = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        ProfileCustomSkin_Panel__ProtoDecoder$Companion$META$1 profileCustomSkin_Panel__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_Panel__ProtoDecoder$Companion$META$1(c957080au7);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.Panel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileCustomSkin.Panel.class, c21247617yh, arrayList, profileCustomSkin_Panel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.Panel decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957080au7.LIZ(flexDataNode);
    }
}
