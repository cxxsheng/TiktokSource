package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035790cx4 {
    public static C1035800cx5 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (C1035800cx5) ViewModelProviders.of((FragmentActivity) activity).get(C1035800cx5.class);
    }
}
