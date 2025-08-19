package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394360FRn {
    @JvmStatic
    public static final String LIZ(Message msg, String msgHint) {
        String nickname;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(msgHint, "msgHint");
        if (msg.isSelf()) {
            String strValueOf = String.valueOf(C1754620veT.LJ(msg.getConversationId()));
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = strValueOf;
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(msg.getConversationId());
            c0ff8.LIZ.LJ = "RedEnvelopeTextUtils";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            if (iMUserLJJIFFI != null) {
                nickname = iMUserLJJIFFI.getNickname();
            } else {
                nickname = null;
            }
        } else {
            nickname = C0FQE.LIZIZ().getNickname();
        }
        if (!TextUtils.isEmpty(nickname)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(nickname);
            sb.append(' ');
            sb.append(msgHint);
            return StringBuilderCache.release(sb);
        }
        return msgHint;
    }
}
