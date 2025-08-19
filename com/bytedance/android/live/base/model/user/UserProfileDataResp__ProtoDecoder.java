package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C957070au6;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class UserProfileDataResp__ProtoDecoder implements IProtoDecoder<UserProfileDataResp> {
    public static final C957070au6 Companion;
    public static final InterfaceC21248117ym<UserProfileDataResp> META;
    public static final InterfaceC21252217zR meta_user_data;
    public static final InterfaceC21252217zR meta_user_profile;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957070au6 c957070au6 = new C957070au6();
        Companion = c957070au6;
        C21247917yk c21247917yk = new C21247917yk("user_profile", 1, new C21247617yh("webcast.api.user.UserProfile"), AFLambdaS320S0000000_22.get$arr$(291));
        meta_user_profile = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_data", 2, new C21247617yh("webcast.data.User"), AFLambdaS320S0000000_22.get$arr$(290));
        meta_user_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        UserProfileDataResp__ProtoDecoder$Companion$META$1 userProfileDataResp__ProtoDecoder$Companion$META$1 = new UserProfileDataResp__ProtoDecoder$Companion$META$1(c957070au6);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.UserProfileData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(UserProfileDataResp.class, c21247617yh, arrayList, userProfileDataResp__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserProfileDataResp decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957070au6.LIZ(flexDataNode);
    }
}
