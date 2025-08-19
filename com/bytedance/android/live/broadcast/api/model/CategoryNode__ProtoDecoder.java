package com.bytedance.android.live.broadcast.api.model;

import X.C0A2Z;
import X.C1463600o55;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CategoryNode__ProtoDecoder implements IProtoDecoder<CategoryNode> {
    public static final C1463600o55 Companion;
    public static final InterfaceC21248117ym<CategoryNode> META;
    public static final InterfaceC21252217zR meta_can_choose;
    public static final InterfaceC21252217zR meta_category_app_android;
    public static final InterfaceC21252217zR meta_category_id;
    public static final InterfaceC21252217zR meta_challenge_id;
    public static final InterfaceC21252217zR meta_challenge_id_str;
    public static final InterfaceC21252217zR meta_challenge_name;
    public static final InterfaceC21252217zR meta_is_other_category;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_orientation;
    public static final InterfaceC21252217zR meta_sub_categorys;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_unchoose_msg;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463600o55 c1463600o55 = new C1463600o55();
        Companion = c1463600o55;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("can_choose", 8, c260360A2d, null);
        meta_can_choose = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("challenge_name", 6, c260390A2g, null);
        meta_challenge_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_other_category", 15, c260360A2d, null);
        meta_is_other_category = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sub_categorys", 4, new C1607280rop(new C21247617yh("webcast.api.room.ListCategoryResponse.CategoryNode")), AFLambdaS328S0000000_30.get$arr$(27));
        meta_sub_categorys = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("level", 3, C260330A2a.LIZJ, null);
        meta_level = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("unchoose_msg", 9, c260390A2g, null);
        meta_unchoose_msg = c21247917yk6;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("category_id", 1, c0a2z, null);
        meta_category_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("challenge_id", 5, c0a2z, null);
        meta_challenge_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("category_app_android", 11, new C1607280rop(c260390A2g), null);
        meta_category_app_android = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("orientation", 12, c0a2z, null);
        meta_orientation = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("challenge_id_str", 7, c260390A2g, null);
        meta_challenge_id_str = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk8, c21247917yk2, c21247917yk10, c21247917yk3, c21247917yk4, c21247917yk12, c21247917yk6, c21247917yk9};
        CategoryNode__ProtoDecoder$Companion$META$1 categoryNode__ProtoDecoder$Companion$META$1 = new CategoryNode__ProtoDecoder$Companion$META$1(c1463600o55);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ListCategoryResponse.CategoryNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(CategoryNode.class, c21247617yh, arrayList, categoryNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CategoryNode decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463600o55.LIZ(flexDataNode);
    }
}
