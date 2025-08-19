package com.bytedance.android.livesdk.announce;

import X.C0A2Z;
import X.C0AMI;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnnouncementVideo__ProtoDecoder implements IProtoDecoder<AnnouncementVideo> {
    public static final C0AMI Companion;
    public static final InterfaceC21248117ym<AnnouncementVideo> META;
    public static final InterfaceC21252217zR meta_cover_urls;
    public static final InterfaceC21252217zR meta_item_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMI c0ami = new C0AMI();
        Companion = c0ami;
        C21247917yk c21247917yk = new C21247917yk("item_id", 1, C0A2Z.LIZJ, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cover_urls", 2, new C1607280rop(C260390A2g.LIZJ), null);
        meta_cover_urls = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AnnouncementVideo__ProtoDecoder$Companion$META$1 announcementVideo__ProtoDecoder$Companion$META$1 = new AnnouncementVideo__ProtoDecoder$Companion$META$1(c0ami);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.AnnouncementVideoListResponse.Video");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AnnouncementVideo.class, c21247617yh, arrayList, announcementVideo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnnouncementVideo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMI.LIZ(flexDataNode);
    }
}
