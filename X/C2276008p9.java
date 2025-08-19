package X;

import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.DanmakuEntranceModule2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08p9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2276008p9 extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public AnonymousClass1457 v;
    public AObserverS238S0100000_4 w;
    public boolean x;
    public boolean y;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLII() {
        this.k = true;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null) {
            landscapeFeedItem.getAweme();
        }
    }

    public final void LLLIILIL() {
        if (this.x) {
            this.x = false;
            if (this.y) {
                ALog.i("LandscapeMLVideoMidAdsGroupPresenter", "processWhenExitInsertionAd");
                getQContext().getUiManager().setVisibility(DanmakuEntranceModule2.class, 0);
                getQContext().getUiManager().setVisibility(LandscapeDanmakuModule.class, 0);
                this.y = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            AObserverS238S0100000_4 aObserverS238S0100000_4 = this.w;
            if (aObserverS238S0100000_4 != null && (anonymousClass1457 = this.v) != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.removeObserver(aObserverS238S0100000_4);
            }
            this.w = null;
            this.v = null;
            LLLIILIL();
            this.u = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2276008p9(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.u = landscapeFeedItem;
        if (landscapeFeedItem != null && landscapeFeedItem.getAweme() != null) {
            LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C2274208or(new ALambdaS888S0100000_4(this, 330)));
            LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2274208or(new ALambdaS888S0100000_4(this, 331)));
            AnonymousClass1457 anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(getFragment()).get(AnonymousClass1457.class);
            this.v = anonymousClass1457;
            if (this.w == null) {
                this.w = new AObserverS238S0100000_4(this, 52);
            }
            AObserverS238S0100000_4 aObserverS238S0100000_4 = this.w;
            if (aObserverS238S0100000_4 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS238S0100000_4);
            }
        }
    }
}
