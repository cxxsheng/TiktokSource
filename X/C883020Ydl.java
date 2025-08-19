package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EmptySpannable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ydl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883020Ydl {
    public static final CharSequence LIZ(Context context, EmptySpannable.EmptyType type, Integer num, Long l, Function1 setEnterMethod, Function2 refreshData, FilterOption filterOption, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(setEnterMethod, "setEnterMethod");
        Intrinsics.checkNotNullParameter(refreshData, "refreshData");
        if (context == null) {
            return "";
        }
        return EmptySpannable.Behavior.LIZIZ(context, type, num, true, true, l, setEnterMethod, refreshData, filterOption, searchResultParam, false);
    }
}
