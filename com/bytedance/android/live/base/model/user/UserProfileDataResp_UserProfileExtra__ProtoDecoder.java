package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C957830avK;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class UserProfileDataResp_UserProfileExtra__ProtoDecoder implements IProtoDecoder<UserProfileDataResp.UserProfileExtra> {
    public static final C957830avK Companion;
    public static final InterfaceC21248117ym<UserProfileDataResp.UserProfileExtra> META;
    public static final InterfaceC21252217zR meta_anonymous_is_silence;
    public static final InterfaceC21252217zR meta_biz_extra;
    public static final InterfaceC21252217zR meta_mystery_detail_jump_schema;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957830avK c957830avK = new C957830avK();
        Companion = c957830avK;
        C21247917yk c21247917yk = new C21247917yk("anonymous_is_silence", 1, C260360A2d.LIZJ, null);
        meta_anonymous_is_silence = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("mystery_detail_jump_schema", 2, c260390A2g, null);
        meta_mystery_detail_jump_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("biz_extra", 9, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_biz_extra = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        UserProfileDataResp_UserProfileExtra__ProtoDecoder$Companion$META$1 userProfileDataResp_UserProfileExtra__ProtoDecoder$Companion$META$1 = new UserProfileDataResp_UserProfileExtra__ProtoDecoder$Companion$META$1(c957830avK);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.UserProfileExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(UserProfileDataResp.UserProfileExtra.class, c21247617yh, arrayList, userProfileDataResp_UserProfileExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserProfileDataResp.UserProfileExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957830avK.LIZ(flexDataNode);
    }
}
