package com.bytedance.android.live.base.model.banner;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C264240AHb;
import X.C264250AHc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FeedBanner__ProtoDecoder implements IProtoDecoder<C264250AHc> {
    public static final C264240AHb Companion;
    public static final InterfaceC21248117ym<C264250AHc> META;
    public static final InterfaceC21252217zR meta_avg_color;
    public static final InterfaceC21252217zR meta_banner_type;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_schema_url;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264240AHb c264240AHb = new C264240AHb();
        Companion = c264240AHb;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("banner_type", 11, c0a2z, null);
        meta_banner_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("avg_color", 1, c260390A2g, null);
        meta_avg_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("uri", 4, c260390A2g, null);
        meta_uri = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("id", 8, c0a2z, null);
        meta_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("height", 5, c0a2z, null);
        meta_height = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("url_list", 3, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("schema_url", 9, c260390A2g, null);
        meta_schema_url = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("width", 6, c0a2z, null);
        meta_width = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk7, c21247917yk2, c21247917yk9, c21247917yk8, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk6};
        FeedBanner__ProtoDecoder$Companion$META$1 feedBanner__ProtoDecoder$Companion$META$1 = new FeedBanner__ProtoDecoder$Companion$META$1(c264240AHb);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.Banner.Item");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C264250AHc.class, c21247617yh, arrayList, feedBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264250AHc decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264240AHb.LIZ(flexDataNode);
    }
}
