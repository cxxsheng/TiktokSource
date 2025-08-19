package X;

import com.bytedance.android.livesdk.message.model.UserHighScoreSongTag;
import com.bytedance.android.livesdk.message.model.UserHighScoreSongTag__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AO1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO1 {
    public static InterfaceC21248117ym LIZIZ() {
        return UserHighScoreSongTag__ProtoDecoder.META;
    }

    public static UserHighScoreSongTag LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UserHighScoreSongTag userHighScoreSongTag = new UserHighScoreSongTag();
        ((ReflectiveFlexDataNode) userHighScoreSongTag.getDataNode()).setupFieldValueMapFrom(dataNode);
        UserHighScoreSongTag__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserHighScoreSongTag__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            userHighScoreSongTag.icon = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserHighScoreSongTag__ProtoDecoder.meta_high_score_song_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userHighScoreSongTag.highScoreSongCount = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserHighScoreSongTag__ProtoDecoder.meta_bg_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (userHighScoreSongTag.bgColor == null) {
                arrayList = new ArrayList<>();
            }
            return userHighScoreSongTag;
        }
        userHighScoreSongTag.bgColor = arrayList;
        return userHighScoreSongTag;
    }
}
