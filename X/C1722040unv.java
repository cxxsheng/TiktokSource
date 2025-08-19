package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722040unv {
    public static final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public final Set<String> LIZ = new LinkedHashSet();

    public final void LIZ(Message message, String actionType) {
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (message == null) {
            return;
        }
        Set<String> set = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message.getUuid());
        sb.append('_');
        sb.append(actionType);
        if (set.contains(StringBuilderCache.release(sb))) {
            return;
        }
        Set<String> set2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(message.getUuid());
        sb2.append('_');
        sb2.append(actionType);
        set2.add(StringBuilderCache.release(sb2));
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", actionType);
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        Boolean bool = Boolean.TRUE;
        lightInteractionService.getClass();
        c1849320y7D.LJJIFFI("lite_interaction_name", LightInteractionService.LJIIJJI(bool, null, message));
        if (message.getMsgType() == 114) {
            str = "notice_lite_interaction";
        } else {
            str = "lite_interaction";
        }
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str);
        C1866710yZG.LJFF("im_lite_interaction_reply_button", c1849320y7D.builder());
    }
}
