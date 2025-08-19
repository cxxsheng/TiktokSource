package X;

import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399020Fdx {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String chatUid) {
        Intrinsics.checkNotNullParameter(chatUid, "chatUid");
        IMKevaConfig.Companion.getClass();
        long singleChatFetchFollowBothInterval = C1750190vXK.LIZ().getSingleChatFetchFollowBothInterval(chatUid);
        long singleChatFetchFollowBothTime = C1750190vXK.LIZ().getSingleChatFetchFollowBothTime(chatUid);
        if (singleChatFetchFollowBothTime > 0 && System.currentTimeMillis() - singleChatFetchFollowBothTime < singleChatFetchFollowBothInterval) {
            return false;
        }
        return true;
    }
}
