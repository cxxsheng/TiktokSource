package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C266580AQb;
import X.C266590AQc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Author__ProtoDecoder implements IProtoDecoder<C266590AQc> {
    public static final C266580AQb Companion;
    public static final InterfaceC21248117ym<C266590AQc> META;
    public static final InterfaceC21252217zR meta_variety_show_play_count;
    public static final InterfaceC21252217zR meta_video_total_count;
    public static final InterfaceC21252217zR meta_video_total_favorite_count;
    public static final InterfaceC21252217zR meta_video_total_play_count;
    public static final InterfaceC21252217zR meta_video_total_series_count;
    public static final InterfaceC21252217zR meta_video_total_share_count;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266580AQb c266580AQb = new C266580AQb();
        Companion = c266580AQb;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("video_total_play_count", 2, c0a2z, null);
        meta_video_total_play_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("video_total_count", 1, c0a2z, null);
        meta_video_total_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("video_total_share_count", 3, c0a2z, null);
        meta_video_total_share_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("variety_show_play_count", 5, c0a2z, null);
        meta_variety_show_play_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("video_total_favorite_count", 6, c0a2z, null);
        meta_video_total_favorite_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("video_total_series_count", 4, c0a2z, null);
        meta_video_total_series_count = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk5};
        Author__ProtoDecoder$Companion$META$1 author__ProtoDecoder$Companion$META$1 = new Author__ProtoDecoder$Companion$META$1(c266580AQb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.AuthorStats");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C266590AQc.class, c21247617yh, arrayList, author__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266590AQc decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266580AQb.LIZ(flexDataNode);
    }
}
