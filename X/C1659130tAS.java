package X;

import O.O;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tAS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659130tAS extends BaseCommonHorizonPresenter implements WeakHandler.IHandler {
    public final C1662030tF8 l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f3576m;
    public final RunnableC1659140tAT n;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tAT] */
    public C1659130tAS(final CommonHorizonParams params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.pre.sli.gal5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.l = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "GalleryPresenter_<init>_handler");
        this.f3576m = weakHandler;
        this.n = new Runnable() { // from class: X.0tAT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme;
                if (!this.a.getHorizonItemViewModel().bl1()) {
                    return;
                }
                IPlayerContext playerContext = params.getPlayerContext();
                if ((playerContext != null && playerContext.isPlaying()) || ((aweme = params.getAweme()) != null && aweme.isStory())) {
                    C1662030tF8 c1662030tF82 = this.a.l;
                    Boolean bool = Boolean.TRUE;
                    c1662030tF82.al1(false, new Triple(0L, bool, bool));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter, com.ss.android.ugc.aweme.horizon.presenter.ICommonHorizonViewPresenter
    public final void setCurrentPosition(int i, boolean z, long j, boolean z2, boolean z3) {
        if (!C21629519e6.LJJJJZI(getAweme()) && z2 && getHorizonItemViewModel().getCurrentPosition() == i && getHorizonItemViewModel().bl1()) {
            ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
            if (commonHorizonView != null) {
                commonHorizonView.pauseLoop();
            }
            QmiHandler.removeCallbacks2(this.f3576m, this.n);
            this.f3576m.postDelayed(this.n, 500L);
        }
    }
}
