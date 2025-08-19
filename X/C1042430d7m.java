package X;

import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0d7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042430d7m {
    public static final CharSequence LIZ(long j) {
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(j));
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() && StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
            return StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
        }
        return displayCount;
    }
}
