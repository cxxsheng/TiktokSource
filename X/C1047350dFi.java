package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentVHHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047350dFi implements C0YVC {
    public final FragmentActivity a;
    public final Fragment b;

    public C1047350dFi(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
    }

    @Override // X.C0YVC
    public final void LJIIJ(String str, String str2) {
        CommentVHHelper.LIZIZ(this.b);
        FragmentActivity activity = this.a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//user/profile");
        smartRouteBuildRoute.withParam("enter_from", "like_banner");
        smartRouteBuildRoute.withParam("uid", str);
        smartRouteBuildRoute.withParam("sec_user_id", str2);
        smartRouteBuildRoute.open();
    }
}
