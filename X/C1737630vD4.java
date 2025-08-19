package X;

import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiEnableExperiment;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737630vD4 {
    public static boolean LIZ(EmojiChooseParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (EmojiXEmojiSetting.LIZ().LJ() != 1 || ((Number) EmojiXEmojiEnableExperiment.LIZ.getValue()).intValue() == 1 || params.getCallerType() != 0) {
            return false;
        }
        return true;
    }
}
