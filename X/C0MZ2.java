package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZ2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZ2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Integer num) {
        String strLIZLLL;
        if (num == null) {
            return null;
        }
        num.intValue();
        Lazy lazy = ImDoShineMsgSettings.LIZ;
        C0MZ4 c0mz4LIZ = ImDoShineMsgSettings.LIZ(num.intValue());
        if (c0mz4LIZ != null) {
            strLIZLLL = c0mz4LIZ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (!TextUtils.isEmpty(strLIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_x_msg_video_tail"));
            sb.append('/');
            sb.append(strLIZLLL);
            return StringBuilderCache.release(sb);
        }
        Map<Integer, C0MZ4> map = C0MZ3.LIZ;
        C0MZ4 c0mz4 = (C0MZ4) ((LinkedHashMap) C0MZ3.LIZ).get(Integer.valueOf(num.intValue()));
        if (c0mz4 == null) {
            return null;
        }
        return c0mz4.LIZLLL();
    }

    public static void LIZ(StoryVideoContent storyVideoContent, Message chatMessage) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
        if (((Map) ImDoShineMsgSettings.LIZ.getValue()).containsKey(Integer.valueOf(chatMessage.getMsgType()))) {
            if (CommonExtKt.LJJIJ(chatMessage) && !storyVideoContent.isFromGallery()) {
                z = true;
            } else {
                z = false;
            }
            storyVideoContent.setXAppMsgVideo(z);
        }
    }

    public static void LIZJ(String enterFrom, Context context, Message msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!C20861016dR.LIZ(context)) {
            new Object() { // from class: X.0MZ7
            };
        }
    }
}
