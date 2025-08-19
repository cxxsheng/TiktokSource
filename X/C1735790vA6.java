package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735790vA6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        if (str != null) {
            return str;
        }
        if (str2 != null) {
            return str2;
        }
        return null;
    }

    public static String LIZIZ() {
        String strC = O.C(C1900090zR6.LJIILIIL().toString(), "/im/audioemoji/");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static boolean LIZJ(String str) {
        String strLIZ = LIZ(str, null);
        if (strLIZ == null || strLIZ.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append('/');
        sb.append(strLIZ);
        return C1900090zR6.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(AudioEmojiContent audioEmojiContent) {
        if (audioEmojiContent == null || LIZJ(audioEmojiContent.getVoiceMd5())) {
            return;
        }
        C1746350vR8.LJFF.LIZIZ(audioEmojiContent.getVoiceUrl(), audioEmojiContent.getVoiceMd5(), LIZIZ(), LIZ(audioEmojiContent.getVoiceMd5(), null), "strategyMgr-load", null);
    }
}
