package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333220kgn {
    public static C1333210kgm LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new C1333210kgm();
        }
        return (C1333210kgm) ViewModelProviders.of(fragmentActivity).get(C1333210kgm.class);
    }

    public static void LIZ(String path, BaseResponse resp) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(resp, "resp");
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ instanceof FragmentActivity) {
            LIZIZ((FragmentActivity) activityLIZIZ).Yk1(path, resp);
        }
    }
}
