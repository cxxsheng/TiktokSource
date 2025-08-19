package X;

import com.bytedance.android.ec.opt.session.model.StageType;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592130N4e {
    public static StageType LIZ(String str) {
        String lowerCase;
        if (str != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, LiveAudienceAvatarConfig.DEFAULT)) {
            return StageType.NORMAL;
        }
        if (!Intrinsics.areEqual(lowerCase, "virtual")) {
            return null;
        }
        return StageType.VIRTUAL;
    }
}
