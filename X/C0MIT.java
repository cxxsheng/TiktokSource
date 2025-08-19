package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MIT {
    @JvmStatic
    public static void LIZ(ShareMusicContent shareMusicContent, SessionInfo sessionInfo) {
        String musicId;
        String musicId2;
        String singleChatFromUserId;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String conversationId = null;
        if (shareMusicContent == null || (musicId = shareMusicContent.getMusicId()) == null) {
            musicId = "";
        }
        if (!TextUtils.isEmpty(musicId)) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1754250vds legacy = platformAbility.getLegacy();
            Activity activityLJ = C1740710vI2.LJ();
            InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://music/detail/");
            sb.append(musicId);
            C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb));
            c0mikLJJIJIIJIL.LIZ.LIZIZ("process_id", string);
            c0mikLJJIJIIJIL.LIZ.LIZ(1, "multi_music");
            legacy.LJJIL(activityLJ, c0mikLJJIJIIJIL.LIZIZ());
        }
        new C1854550yFe();
        if (shareMusicContent != null) {
            musicId2 = shareMusicContent.getMusicId();
        } else {
            musicId2 = null;
        }
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
            conversationId = sessionInfo.getConversationId();
        } else {
            singleChatFromUserId = null;
        }
        C1854550yFe.LJIIL(musicId2, singleChatFromUserId, conversationId, string);
    }
}
