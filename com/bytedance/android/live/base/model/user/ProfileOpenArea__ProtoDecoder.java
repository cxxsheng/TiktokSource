package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C956850atk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileOpenArea__ProtoDecoder implements IProtoDecoder<ProfileOpenArea> {
    public static final C956850atk Companion;
    public static final InterfaceC21248117ym<ProfileOpenArea> META;
    public static final InterfaceC21252217zR meta_business_area_v3;
    public static final InterfaceC21252217zR meta_business_area_version;
    public static final InterfaceC21252217zR meta_ecom_card;
    public static final InterfaceC21252217zR meta_my_live_tabs;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956850atk c956850atk = new C956850atk();
        Companion = c956850atk;
        C21247917yk c21247917yk = new C21247917yk("business_area_version", 1, C0A2Z.LIZJ, null);
        meta_business_area_version = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("business_area_v3", 2, new C21247617yh("webcast.api.user.ProfileBusinessArea"), AFLambdaS320S0000000_22.get$arr$(269));
        meta_business_area_v3 = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("my_live_tabs", 5, new C21247617yh("webcast.api.user.MyLiveTabs"), AFLambdaS320S0000000_22.get$arr$(270));
        meta_my_live_tabs = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ecom_card", 4, new C21247617yh("webcast.data.DSLDetail"), AFLambdaS301S0000000_5.get$arr$(351));
        meta_ecom_card = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        ProfileOpenArea__ProtoDecoder$Companion$META$1 profileOpenArea__ProtoDecoder$Companion$META$1 = new ProfileOpenArea__ProtoDecoder$Companion$META$1(c956850atk);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileOpenArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileOpenArea.class, c21247617yh, arrayList, profileOpenArea__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileOpenArea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956850atk.LIZ(flexDataNode);
    }
}
