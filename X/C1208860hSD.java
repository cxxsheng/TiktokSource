package X;

import com.ss.android.ugc.aweme.search.module.OperationType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208860hSD {
    public static final OperationType LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (OperationType operationType : OperationType.getEntries()) {
            if (Intrinsics.areEqual(operationType.getType(), str)) {
                return operationType;
            }
        }
        return null;
    }

    public static final String LIZ(OperationType operationType) {
        Intrinsics.checkNotNullParameter(operationType, "<this>");
        switch (C1208170hR6.LIZ[operationType.ordinal()]) {
            case 1:
                return "search_like";
            case 2:
                return "search_dislike";
            case 3:
                return "search_copy";
            case 4:
                return "search_repeat_answer";
            case 5:
                return "search_share";
            case 6:
                return "search_read";
            case 7:
                return "search";
            case 8:
                return "publish";
            case 9:
                return "text_selection";
            case 10:
                return "search_deepthink_repeat";
            case 11:
                return "switch_canvas";
            case 12:
                return "search_download";
            case 13:
                return "debug_md";
            case 14:
                return "modify";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
