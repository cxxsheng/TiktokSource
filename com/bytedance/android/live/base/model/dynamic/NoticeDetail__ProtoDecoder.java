package com.bytedance.android.live.base.model.dynamic;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265660AMn;
import X.C265670AMo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NoticeDetail__ProtoDecoder implements IProtoDecoder<C265670AMo> {
    public static final C265660AMn Companion;
    public static final InterfaceC21248117ym<C265670AMo> META;
    public static final InterfaceC21252217zR meta_cover_urls;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_play_number;
    public static final InterfaceC21252217zR meta_release_time;
    public static final InterfaceC21252217zR meta_scheduled_time;
    public static final InterfaceC21252217zR meta_video_title;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265660AMn c265660AMn = new C265660AMn();
        Companion = c265660AMn;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("release_time", 1, c0a2z, null);
        meta_release_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("scheduled_time", 2, c0a2z, null);
        meta_scheduled_time = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("video_title", 3, c260390A2g, null);
        meta_video_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("cover_urls", 4, new C1607280rop(c260390A2g), null);
        meta_cover_urls = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("play_number", 5, c0a2z, null);
        meta_play_number = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("item_id", 6, c0a2z, null);
        meta_item_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk};
        NoticeDetail__ProtoDecoder$Companion$META$1 noticeDetail__ProtoDecoder$Companion$META$1 = new NoticeDetail__ProtoDecoder$Companion$META$1(c265660AMn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.moment.PreviewDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C265670AMo.class, c21247617yh, arrayList, noticeDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265670AMo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265660AMn.LIZ(flexDataNode);
    }
}
