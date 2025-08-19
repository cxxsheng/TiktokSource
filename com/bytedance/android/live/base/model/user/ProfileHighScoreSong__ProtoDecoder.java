package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C951310ako;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileHighScoreSong__ProtoDecoder implements IProtoDecoder<ProfileHighScoreSong> {
    public static final C951310ako Companion;
    public static final InterfaceC21248117ym<ProfileHighScoreSong> META;
    public static final InterfaceC21252217zR meta_count_str;
    public static final InterfaceC21252217zR meta_count_substr;
    public static final InterfaceC21252217zR meta_song_list_schema;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C951310ako c951310ako = new C951310ako();
        Companion = c951310ako;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("song_list_schema", 1, c260390A2g, null);
        meta_song_list_schema = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("count_str", 2, c260390A2g, null);
        meta_count_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("count_substr", 3, c260390A2g, null);
        meta_count_substr = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ProfileHighScoreSong__ProtoDecoder$Companion$META$1 profileHighScoreSong__ProtoDecoder$Companion$META$1 = new ProfileHighScoreSong__ProtoDecoder$Companion$META$1(c951310ako);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HighScoreSongInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ProfileHighScoreSong.class, c21247617yh, arrayList, profileHighScoreSong__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileHighScoreSong decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C951310ako.LIZ(flexDataNode);
    }
}
