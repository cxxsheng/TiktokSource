package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055920dTX {
    @JvmStatic
    public static List LIZ() {
        BravoInputConfig bravoInputConfig;
        FastEmojiConfig fastEmojiConfig;
        List<String> emojiList;
        WeakReference<BravoInputConfig> weakReference = InputControllerImpl.LJ;
        if (weakReference == null || (bravoInputConfig = weakReference.get()) == null || (fastEmojiConfig = bravoInputConfig.getFastEmojiConfig()) == null || (emojiList = fastEmojiConfig.getEmojiList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return emojiList;
    }
}
