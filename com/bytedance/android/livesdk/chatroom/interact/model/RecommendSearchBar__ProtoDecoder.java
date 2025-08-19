package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0AS8;
import X.C0AS9;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RecommendSearchBar__ProtoDecoder implements IProtoDecoder<C0AS8> {
    public static final C0AS9 Companion;
    public static final InterfaceC21248117ym<C0AS8> META;
    public static final InterfaceC21252217zR meta_bg_image;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_tab_name;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AS9 c0as9 = new C0AS9();
        Companion = c0as9;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("tab_name", 3, c260390A2g, null);
        meta_tab_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(756));
        meta_bg_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        RecommendSearchBar__ProtoDecoder$Companion$META$1 recommendSearchBar__ProtoDecoder$Companion$META$1 = new RecommendSearchBar__ProtoDecoder$Companion$META$1(c0as9);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.SearchBar");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AS8.class, c21247617yh, arrayList, recommendSearchBar__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AS8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AS9.LIZ(flexDataNode);
    }
}
