package X;

import com.bytedance.android.live.base.model.user.ProfileHighScoreSong;
import com.bytedance.android.live.base.model.user.ProfileHighScoreSong__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ako, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951310ako {
    public static ProfileHighScoreSong LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileHighScoreSong profileHighScoreSong = new ProfileHighScoreSong();
        ProfileHighScoreSong__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileHighScoreSong__ProtoDecoder.meta_song_list_schema;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileHighScoreSong.songListSchema = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileHighScoreSong__ProtoDecoder.meta_count_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileHighScoreSong.countStr = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileHighScoreSong__ProtoDecoder.meta_count_substr;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileHighScoreSong.countSubStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        return profileHighScoreSong;
    }
}
