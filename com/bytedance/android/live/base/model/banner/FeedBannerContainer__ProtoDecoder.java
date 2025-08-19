package com.bytedance.android.live.base.model.banner;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C264260AHd;
import X.C264270AHe;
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
public final class FeedBannerContainer__ProtoDecoder implements IProtoDecoder<C264270AHe> {
    public static final C264260AHd Companion;
    public static final InterfaceC21248117ym<C264270AHe> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_banners;
    public static final InterfaceC21252217zR meta_banners_type;
    public static final InterfaceC21252217zR meta_switch_type;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_total;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264260AHd c264260AHd = new C264260AHd();
        Companion = c264260AHd;
        C21247917yk c21247917yk = new C21247917yk("background", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(167));
        meta_background = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("switch_type", 5, c0a2z, null);
        meta_switch_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("banners_type", 6, c0a2z, null);
        meta_banners_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("banners", 1, new C1607280rop(new C21247617yh("webcast.api.feed.Banner.Item")), AFLambdaS301S0000000_5.get$arr$(168));
        meta_banners = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total", 2, c0a2z, null);
        meta_total = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, C260390A2g.LIZJ, null);
        meta_title = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk2};
        FeedBannerContainer__ProtoDecoder$Companion$META$1 feedBannerContainer__ProtoDecoder$Companion$META$1 = new FeedBannerContainer__ProtoDecoder$Companion$META$1(c264260AHd);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.Banner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C264270AHe.class, c21247617yh, arrayList, feedBannerContainer__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264270AHe decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264260AHd.LIZ(flexDataNode);
    }
}
