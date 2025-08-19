package X;

import Y.AObjectS162S0100000_24;
import Y.ASListenerS22S0100000_33;
import android.app.Activity;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044690dBQ {
    public static final Keva LJII;
    public C10XR LIZ;
    public Activity LIZIZ;
    public View LIZJ;
    public RecyclerView LIZLLL;
    public boolean LJ;
    public C1050390dKc LJFF;
    public final C1042460d7p LJI = new InterfaceC1041670d6Y() { // from class: X.0d7p
        @Override // X.InterfaceC1041670d6Y
        public final void LIZ(View view) {
            View view2 = this.LIZ.LIZJ;
            if (view2 != null && Intrinsics.areEqual(view2, view)) {
                this.LIZ.LIZJ = null;
            }
        }

        @Override // X.InterfaceC1041670d6Y
        public final void LIZIZ(View view) {
            FragmentActivity fragmentActivity;
            if (view == null) {
                return;
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            Activity activity = this.LIZ.LIZIZ;
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(fragmentActivity);
            if (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) {
                return;
            }
            Keva keva = C1044690dBQ.LJII;
            if (C1042440d7n.LIZIZ(curUserId)) {
                return;
            }
            C1044690dBQ c1044690dBQ = this.LIZ;
            if (c1044690dBQ.LIZJ == null) {
                c1044690dBQ.LIZJ = view;
            }
        }
    };

    static {
        Keva repo = Keva.getRepo("COMMENT_GUIDE_GUIDE");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LJII = repo;
    }

    public final void LIZIZ(RecyclerView recyclerView) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!CommentListQualityOptExp.LIZJ() && !C1042440d7n.LIZIZ(curUserId)) {
            this.LIZLLL = recyclerView;
            recyclerView.addOnScrollListener(new ASListenerS22S0100000_33(this, 2));
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity) {
        if (C1042440d7n.LIZIZ(AccountProxyService.userService().getCurUserId())) {
            return;
        }
        this.LIZIZ = fragmentActivity;
        if (fragmentActivity instanceof FragmentActivity) {
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            this.LJFF = c1050390dKcLIZ;
            C1050390dKc c1050390dKc = null;
            if (c1050390dKcLIZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionVM");
                c1050390dKcLIZ = null;
            }
            MutableLiveData<Boolean> mutableLiveData = c1050390dKcLIZ.r;
            Activity activity = this.LIZIZ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((ComponentActivity) activity, new AObjectS162S0100000_24(this, 36));
            C1050390dKc c1050390dKc2 = this.LJFF;
            if (c1050390dKc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionVM");
            } else {
                c1050390dKc = c1050390dKc2;
            }
            MutableLiveData<Boolean> mutableLiveData2 = c1050390dKc.s;
            Activity activity2 = this.LIZIZ;
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData2.observe((ComponentActivity) activity2, new C508460Jq5(new ALambdaS908S0100000_24(this, 134)));
        }
    }
}
