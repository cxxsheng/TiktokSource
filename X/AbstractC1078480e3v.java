package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedAvatarPresenter;
import com.ss.android.ugc.aweme.familiar.service.StoryFlowService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1078480e3v extends QPresenter implements QIMust {
    public boolean a;
    public boolean b;
    public Context d;
    public View e;
    public Fragment f;
    public Aweme j;
    public InterfaceC987503mo k;
    public InterfaceC986203mb l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC973003kT f2925m;
    public CompositeDisposable c = new CompositeDisposable();
    public C1078470e3u g = new C1078470e3u(null, null, null, 1792);
    public String h = "";
    public String i = "";

    public boolean W() {
        return this instanceof Story2FeedAvatarPresenter;
    }

    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
    }

    public void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public void unBind() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        unBind();
        this.c.dispose();
        this.c.clear();
        this.c = new CompositeDisposable();
    }

    public void T(C1078470e3u c1078470e3u) {
        if (hasBind()) {
            unBind();
        }
    }

    public void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.k = StoryFlowService.INSTANCE.getStoryFlowHolderItemViewModel(fragment);
    }

    public void U(C1078470e3u c1078470e3u) {
        Fragment fragment;
        String str;
        String str2;
        Aweme aweme = null;
        if (c1078470e3u != null) {
            fragment = c1078470e3u.e;
        } else {
            fragment = null;
        }
        this.f = fragment;
        String str3 = "";
        if (c1078470e3u == null || (str = c1078470e3u.f) == null) {
            str = "";
        }
        this.h = str;
        if (c1078470e3u != null && (str2 = c1078470e3u.g) != null) {
            str3 = str2;
        }
        this.i = str3;
        if (c1078470e3u != null) {
            FeedParam feedParam = c1078470e3u.h;
            if (feedParam != null) {
                feedParam.getPreviousPage();
            }
            aweme = c1078470e3u.c;
        }
        this.j = aweme;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        C1078470e3u c1078470e3u;
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        if (qModel == null) {
            return;
        }
        System.currentTimeMillis();
        InterfaceC973003kT interfaceC973003kTLIZ = null;
        if ((qModel instanceof C1078470e3u) && (c1078470e3u = (C1078470e3u) qModel) != null) {
            this.g = c1078470e3u;
            Fragment fragment = c1078470e3u.d;
            if (fragment != null && fragment.getActivity() != null) {
                InterfaceC972203kL interfaceC972203kL = this.g.i;
                if (interfaceC972203kL != null) {
                    interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ();
                } else {
                    interfaceC986203mbLIZIZ = null;
                }
                this.l = interfaceC986203mbLIZIZ;
                InterfaceC972203kL interfaceC972203kL2 = this.g.i;
                if (interfaceC972203kL2 != null) {
                    interfaceC973003kTLIZ = interfaceC972203kL2.LIZ();
                }
                this.f2925m = interfaceC973003kTLIZ;
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.bean.Story2FeedCardItemParams");
                this.g = (C1078470e3u) qModel;
                if (W()) {
                    EventBusWrapper.register(this);
                }
                this.d = getQContext().context();
                this.e = getView();
                U(this.g);
                if (!this.b) {
                    this.b = true;
                    initView(getView());
                    Fragment fragment2 = this.g.d;
                    if (fragment2 != null) {
                        V(fragment2);
                    }
                }
                System.currentTimeMillis();
                T(this.g);
                if (!this.a) {
                    this.a = true;
                    Fragment fragment3 = this.g.d;
                    if (fragment3 == null) {
                        return;
                    }
                    observeVM(fragment3);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item Type Error ");
        sb.append(qModel);
        CrashlyticsWrapper.log("StoryFlow", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        C1078470e3u c1078470e3u;
        if ((qModel instanceof C1078470e3u) && (c1078470e3u = (C1078470e3u) qModel) != null) {
            this.g = c1078470e3u;
        }
    }
}
