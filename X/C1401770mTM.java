package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.browse.MomentBrowseWithoutScopeView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0mTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401770mTM extends MomentSyncPresenter {
    public InterfaceC1402090mTs n;
    public MomentBrowseWithoutScopeView o;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        String aid;
        String aid2;
        InterfaceC1402090mTs interfaceC1402090mTs;
        Aweme aweme = this.l;
        if (aweme != null && (aid2 = aweme.getAid()) != null && (interfaceC1402090mTs = this.n) != null) {
            interfaceC1402090mTs.Ez0(aid2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("2、unbind and aid = ");
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Log.d(null, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.o = (MomentBrowseWithoutScopeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b5q);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMomentBrowseDialogEvent(C1401780mTN event) {
        MomentBrowseWithoutScopeView momentBrowseWithoutScopeView;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && (momentBrowseWithoutScopeView = this.o) != null && momentBrowseWithoutScopeView.getVisibility() == 0) {
            String str = event.LIZIZ;
            Aweme aweme = this.l;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                C1402410mUO.LJIILL(event.LIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        String aid;
        FragmentActivity activity;
        QArchLiveData<C963790b4w> qArchLiveData;
        String aid2;
        long playCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1、bind and aid = ");
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Log.d(null, StringBuilderCache.release(sb));
        Fragment fragment = videoItemParams.fragment;
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        C1401260mSX c1401260mSX = C1401260mSX.LIZ;
        Aweme aweme2 = this.l;
        c1401260mSX.getClass();
        if (C1401260mSX.LIZJ(aweme2)) {
            MomentBrowseWithoutScopeView momentBrowseWithoutScopeView = this.o;
            if (momentBrowseWithoutScopeView != null) {
                momentBrowseWithoutScopeView.setVisibility(8);
                return;
            }
            return;
        }
        MomentBrowseWithoutScopeView momentBrowseWithoutScopeView2 = this.o;
        if (momentBrowseWithoutScopeView2 != null) {
            momentBrowseWithoutScopeView2.setVisibility(0);
        }
        MomentBrowseWithoutScopeView momentBrowseWithoutScopeView3 = this.o;
        if (momentBrowseWithoutScopeView3 != null) {
            momentBrowseWithoutScopeView3.a = this.l;
            momentBrowseWithoutScopeView3.b = false;
        }
        if ((momentBrowseWithoutScopeView3 instanceof C114B) && momentBrowseWithoutScopeView3 != null) {
            InterfaceC1402090mTs interfaceC1402090mTsLIZ = C114G.LIZIZ.LIZ(activity, momentBrowseWithoutScopeView3);
            this.n = interfaceC1402090mTsLIZ;
            if (interfaceC1402090mTsLIZ != null) {
                interfaceC1402090mTsLIZ.Jv(2);
            }
            InterfaceC1402090mTs interfaceC1402090mTs = this.n;
            if (interfaceC1402090mTs != null) {
                interfaceC1402090mTs.NS0(true);
            }
            InterfaceC1402090mTs interfaceC1402090mTs2 = this.n;
            if (interfaceC1402090mTs2 != null) {
                Aweme aweme3 = this.l;
                if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
                    aid2 = "";
                }
                Aweme aweme4 = this.l;
                if (aweme4 != null && (statistics = aweme4.getStatistics()) != null) {
                    playCount = statistics.getPlayCount();
                } else {
                    playCount = 0;
                }
                interfaceC1402090mTs2.DS(aid2, playCount, null, null, Boolean.FALSE, 0L, null);
            }
            C968603jl c968603jl = this.a.LIZJ;
            if (c968603jl != null && (qArchLiveData = c968603jl.f) != null) {
                qArchLiveData.observe(videoItemParams.feedItemFragment, null);
            }
        }
    }
}
