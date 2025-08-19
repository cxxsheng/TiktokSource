package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562730LvQ {
    @JvmStatic
    public static FeedParam LIZ(Context context) {
        FragmentActivity fragmentActivity;
        C1994307ko c1994307ko;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            if (fragmentActivity instanceof InterfaceC562740LvR) {
                c1994307ko = (C1994307ko) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(fragmentActivity).get(C1994307ko.class);
            } else {
                c1994307ko = (C1994307ko) ViewModelProviders.of(fragmentActivity).get(C1994307ko.class);
            }
            FeedParam feedParam = c1994307ko.a;
            if (feedParam == null) {
                return new FeedParam();
            }
            return feedParam;
        }
        return new FeedParam();
    }

    @JvmStatic
    public static void LIZIZ(Context context, FeedParam param) {
        C1994307ko c1994307ko;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (fragmentActivity instanceof InterfaceC562740LvR) {
            c1994307ko = (C1994307ko) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(fragmentActivity).get(C1994307ko.class);
        } else {
            c1994307ko = (C1994307ko) ViewModelProviders.of(fragmentActivity).get(C1994307ko.class);
        }
        c1994307ko.a = param;
    }
}
