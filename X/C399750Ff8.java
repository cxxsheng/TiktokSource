package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;

/* renamed from: X.0Ff8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399750Ff8 {
    public static boolean LIZ(Aweme aweme) {
        List<TextExtraStruct> textExtra = aweme.getTextExtra();
        if (textExtra != null) {
            for (TextExtraStruct textExtraStruct : textExtra) {
                if (textExtraStruct != null && textExtraStruct.getType() == 4) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
