package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWN {
    @JvmStatic
    public static SearchResultParam LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        SearchResultParam searchResultParam = ((C0YWO) ViewModelProviders.of((FragmentActivity) activity).get(C0YWO.class)).a;
        if (searchResultParam == null) {
            return new SearchResultParam();
        }
        return searchResultParam;
    }

    @JvmStatic
    public static void LIZIZ(Context context, SearchResultParam param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((C0YWO) ViewModelProviders.of((FragmentActivity) activity).get(C0YWO.class)).a = param;
    }
}
