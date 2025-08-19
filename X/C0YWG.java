package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.metrics.DefaultExtraEventParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWG {
    @JvmStatic
    public static DefaultExtraEventParam LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DefaultExtraEventParam(LIZ(context).a);
    }

    @JvmStatic
    public static C0YWH LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            return (C0YWH) ViewModelProviders.of(fragmentActivity).get(C0YWH.class);
        }
        return new C0YWH();
    }
}
