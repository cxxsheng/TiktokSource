package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740350vHS extends AbstractC1739770vGW {
    public final EmojiChooseParams LIZ;
    public final int LIZIZ;
    public final Map<String, String> LIZJ;

    public C1740350vHS(int i, EmojiChooseParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZJ = linkedHashMap;
        if (1 == params.getCallerType()) {
            linkedHashMap.put("enter_scene", "comment_emoji");
            linkedHashMap.put("enter_from", UGCMonitor.EVENT_COMMENT);
        } else {
            linkedHashMap.put("enter_scene", "im_emoji");
            linkedHashMap.put("enter_from", "chat");
        }
        linkedHashMap.put("enter_method", "click_avatar_emoji_guide");
    }
}
