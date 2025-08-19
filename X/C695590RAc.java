package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695590RAc extends C0G78 {
    public static final C695590RAc LIZ = new C695590RAc();

    @Override // X.C0G78
    public final boolean LIZ(Effect sticker, String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!C699860RQn.LJIILIIL(sticker, "prior_record_multi_segment")) {
            if (sticker.getTags() != null) {
                List<String> tags = sticker.getTags();
                Intrinsics.checkNotNull(tags);
                if (tags.contains("forbid_for_im")) {
                    return true;
                }
            }
            if (!C699860RQn.LJJ(sticker)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
