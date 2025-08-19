package X;

import com.ss.android.ugc.aweme.search.input.model.ContentDeleteActionType;
import com.ss.android.ugc.aweme.search.input.model.LeftActionType;
import com.ss.android.ugc.aweme.search.input.model.SearchInputTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21594319Wg {
    public C21594319Wg(SearchInputTheme theme, LeftActionType leftBtnType, ContentDeleteActionType[] contentDeleteActionType, int i) {
        Object newSearchNavigationHint;
        String appendSearchNavigationHint;
        String appendSearchInputHint;
        theme = (i & 1) != 0 ? SearchInputTheme.AUTO : theme;
        leftBtnType = (i & 16) != 0 ? LeftActionType.CLOSE : leftBtnType;
        if ((i & 32) != 0) {
            newSearchNavigationHint = "AI提问或找你想看";
        } else {
            newSearchNavigationHint = null;
        }
        if ((i & 64) != 0) {
            appendSearchNavigationHint = "接着问";
        } else {
            appendSearchNavigationHint = null;
        }
        String newSearchInputHint = (i & 128) == 0 ? null : "AI提问或找你想看";
        if ((i & 256) != 0) {
            appendSearchInputHint = "继续提问";
        } else {
            appendSearchInputHint = null;
        }
        String superAgentHint = (i & 512) != 0 ? "针对复杂问题，查资料、对选项，提供更详细答案与建议" : null;
        contentDeleteActionType = (i & 1024) != 0 ? new ContentDeleteActionType[]{ContentDeleteActionType.QUERY, ContentDeleteActionType.IMAGE_UPLOAD, ContentDeleteActionType.TIMEOUT} : contentDeleteActionType;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(leftBtnType, "leftBtnType");
        Intrinsics.checkNotNullParameter(newSearchNavigationHint, "newSearchNavigationHint");
        Intrinsics.checkNotNullParameter(appendSearchNavigationHint, "appendSearchNavigationHint");
        Intrinsics.checkNotNullParameter(newSearchInputHint, "newSearchInputHint");
        Intrinsics.checkNotNullParameter(appendSearchInputHint, "appendSearchInputHint");
        Intrinsics.checkNotNullParameter(superAgentHint, "superAgentHint");
        Intrinsics.checkNotNullParameter(contentDeleteActionType, "contentDeleteActionType");
    }
}
