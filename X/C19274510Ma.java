package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabAutoLandingGlobalExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.10Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19274510Ma extends AbstractC19287710Rc implements C0XH9<PlayletCardStruct>, InterfaceC1512505pI {
    public FpsRecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f3908m;
    public C1698500uBx n;
    public DmtStatusView.Builder o;
    public C564640LyV p;
    public InterfaceC19288210Rh q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3909t = true;
    public Aweme u;
    public boolean v;
    public long w;

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/profiletab/PlayletTabFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlayletTabFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<PlayletCardStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        tryRefreshList();
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.f3909t;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        super.clearData();
        this.f3909t = true;
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final String IV() {
        String parentAid;
        Aweme aweme = this.u;
        if (aweme == null || !aweme.isSeriesAweme()) {
            return null;
        }
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme);
        if (videoHighLightIdsLIZ != null && (parentAid = videoHighLightIdsLIZ.getParentAid()) != null) {
            return parentAid;
        }
        return aweme.getAid();
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (isViewValid()) {
            FpsRecyclerView fpsRecyclerView = this.l;
            if (fpsRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                return fpsRecyclerView;
            }
        }
        return null;
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C1698500uBx c1698500uBx;
        if (isViewValid() && (c1698500uBx = this.n) != null && c1698500uBx.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        C1698500uBx c1698500uBx = this.n;
        if (c1698500uBx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx = null;
        }
        c1698500uBx.showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.f3908m;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.showLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        String str;
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.f3908m;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.showEmpty();
            if (this.v) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            C1697090u9g.LJIILJJIL(str, "playlet_personal_tab_refresh_duration", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "empty")), null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        String str;
        String str2;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV22;
        C564640LyV c564640LyV = this.p;
        if (c564640LyV == null || c564640LyV.isLoading()) {
            return;
        }
        C564640LyV c564640LyV2 = this.p;
        Long lValueOf = null;
        C564640LyV c564640LyV3 = null;
        lValueOf = null;
        lValueOf = null;
        if (c564640LyV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c564640LyV2 = null;
        }
        if (!((AbstractC1023460cdB) c564640LyV2.getModel()).isHasMore()) {
            return;
        }
        if (!SeriesTabAutoLandingExperiment.LIZ() && !SeriesTabAutoLandingGlobalExperiment.LIZ()) {
            C564640LyV c564640LyV4 = this.p;
            if (c564640LyV4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                c564640LyV3 = c564640LyV4;
            }
            c564640LyV3.sendRequest(4, this.r, this.s);
            return;
        }
        C564640LyV c564640LyV5 = this.p;
        if (c564640LyV5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c564640LyV5 = null;
        }
        Object[] objArr = new Object[7];
        objArr[0] = 4;
        objArr[1] = this.r;
        objArr[2] = this.s;
        Aweme aweme = this.u;
        if (aweme != null && aweme.isSeriesAweme()) {
            str = ProfileManager.VERSION;
        } else {
            str = null;
        }
        objArr[3] = str;
        objArr[4] = IV();
        Aweme aweme2 = this.u;
        if (aweme2 != null && (seriesStructV22 = aweme2.seriesInfo) != null) {
            str2 = seriesStructV22.seriesId;
        } else {
            str2 = null;
        }
        objArr[5] = str2;
        if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        }
        objArr[6] = lValueOf;
        c564640LyV5.sendRequest(objArr);
    }

    public final void tryRefreshList() {
        String str;
        String str2;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV22;
        if (!isViewValid()) {
            return;
        }
        Long lValueOf = null;
        FpsRecyclerView fpsRecyclerView = null;
        C564640LyV c564640LyV = null;
        lValueOf = null;
        lValueOf = null;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            if (!this.f3909t) {
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
            DmtStatusView dmtStatusView = this.f3908m;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.setVisibility(0);
            DmtStatusView dmtStatusView2 = this.f3908m;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.showError(true);
            FpsRecyclerView fpsRecyclerView2 = this.l;
            if (fpsRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                fpsRecyclerView = fpsRecyclerView2;
            }
            fpsRecyclerView.setVisibility(8);
            this.f3909t = true;
            return;
        }
        this.w = System.currentTimeMillis();
        this.f3909t = false;
        FpsRecyclerView fpsRecyclerView3 = this.l;
        if (fpsRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            fpsRecyclerView3 = null;
        }
        fpsRecyclerView3.setVisibility(8);
        DmtStatusView dmtStatusView3 = this.f3908m;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView3 = null;
        }
        dmtStatusView3.setVisibility(0);
        DmtStatusView dmtStatusView4 = this.f3908m;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView4 = null;
        }
        dmtStatusView4.showLoading();
        C564640LyV c564640LyV2 = this.p;
        if (c564640LyV2 != null && !c564640LyV2.isLoading()) {
            if (!SeriesTabAutoLandingExperiment.LIZ() && !SeriesTabAutoLandingGlobalExperiment.LIZ()) {
                C564640LyV c564640LyV3 = this.p;
                if (c564640LyV3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                } else {
                    c564640LyV = c564640LyV3;
                }
                c564640LyV.sendRequest(1, this.r, this.s);
                return;
            }
            C564640LyV c564640LyV4 = this.p;
            if (c564640LyV4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                c564640LyV4 = null;
            }
            Object[] objArr = new Object[7];
            objArr[0] = 1;
            objArr[1] = this.r;
            objArr[2] = this.s;
            Aweme aweme = this.u;
            if (aweme != null && aweme.isSeriesAweme()) {
                str = ProfileManager.VERSION;
            } else {
                str = null;
            }
            objArr[3] = str;
            objArr[4] = IV();
            Aweme aweme2 = this.u;
            if (aweme2 != null && (seriesStructV22 = aweme2.seriesInfo) != null) {
                str2 = seriesStructV22.seriesId;
            } else {
                str2 = null;
            }
            objArr[5] = str2;
            if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
            }
            objArr[6] = lValueOf;
            c564640LyV4.sendRequest(objArr);
        }
    }

    public final void handleHasMore(boolean z) {
        if (!z) {
            C1698500uBx c1698500uBx = this.n;
            if (c1698500uBx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1698500uBx = null;
            }
            c1698500uBx.o = null;
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.10Mb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1698500uBx c1698500uBx2 = this.a.n;
                        if (c1698500uBx2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            c1698500uBx2 = null;
                        }
                        c1698500uBx2.LLLLLLLLLL();
                    }
                }, 200L);
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        C1698500uBx c1698500uBx = this.n;
        if (c1698500uBx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx = null;
        }
        c1698500uBx.showLoadMoreError();
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        String str;
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.f3908m;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.showError();
            this.f3909t = true;
            if (this.v) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            C1697090u9g.LJIILJJIL(str, "playlet_personal_tab_refresh_duration", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "error")), null, null);
        }
    }

    @Subscribe
    public final void onUpdateChargeSeriesEvent(C0G0Z event) {
        List<Aweme> list;
        String str;
        List<Aweme> awemeList;
        List<Aweme> listEmptyList;
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        Aweme aweme2;
        SeriesStructV2 info;
        Intrinsics.checkNotNullParameter(event, "event");
        C1698500uBx c1698500uBx = this.n;
        C1698500uBx c1698500uBx2 = null;
        if (c1698500uBx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx = null;
        }
        Collection collection = c1698500uBx.mItems;
        if (collection != null && !collection.isEmpty() && (list = event.LJ) != null && !list.isEmpty()) {
            C1698500uBx c1698500uBx3 = this.n;
            if (c1698500uBx3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1698500uBx3 = null;
            }
            int size = c1698500uBx3.mItems.size();
            for (int i = 0; i < size; i++) {
                C1698500uBx c1698500uBx4 = this.n;
                if (c1698500uBx4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1698500uBx4 = null;
                }
                PlayletCardStruct playletCardStruct = (PlayletCardStruct) c1698500uBx4.mItems.get(i);
                if (playletCardStruct != null && (info = playletCardStruct.getInfo()) != null) {
                    str = info.seriesId;
                } else {
                    str = null;
                }
                if (TextUtils.equals(str, event.LIZ)) {
                    List<Aweme> list2 = event.LJ;
                    if (list2 != null && !list2.isEmpty()) {
                        C1698500uBx c1698500uBx5 = this.n;
                        if (c1698500uBx5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            c1698500uBx5 = null;
                        }
                        PlayletCardStruct playletCardStruct2 = (PlayletCardStruct) c1698500uBx5.mItems.get(i);
                        if (playletCardStruct2 != null && (awemeList = playletCardStruct2.getAwemeList()) != null && !awemeList.isEmpty()) {
                            C1698500uBx c1698500uBx6 = this.n;
                            if (c1698500uBx6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                c1698500uBx6 = null;
                            }
                            PlayletCardStruct playletCardStruct3 = (PlayletCardStruct) c1698500uBx6.mItems.get(i);
                            if (playletCardStruct3 == null || (listEmptyList = playletCardStruct3.getAwemeList()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            int i2 = -1;
                            for (Aweme aweme3 : listEmptyList) {
                                i2++;
                                if (aweme3 != null) {
                                    String seriesId = aweme3.getSeriesId();
                                    Intrinsics.checkNotNullExpressionValue(seriesId, "getSeriesId(...)");
                                    if (seriesId.length() != 0 && TextUtils.equals(aweme3.getSeriesId(), event.LIZ) && aweme3.isNotPaidSeries()) {
                                        Iterator<Aweme> it = list2.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            Aweme next = it.next();
                                            if (next != null && TextUtils.equals(next.getAid(), aweme3.getAid())) {
                                                C1698500uBx c1698500uBx7 = this.n;
                                                if (c1698500uBx7 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                                    c1698500uBx7 = null;
                                                }
                                                List<Aweme> awemeList2 = ((PlayletCardStruct) c1698500uBx7.mItems.get(i)).getAwemeList();
                                                if (awemeList2 != null && (aweme2 = awemeList2.get(i2)) != null) {
                                                    aweme2.update(next);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (list2 != null && (aweme = list2.get(0)) != null && (seriesStructV2 = aweme.seriesInfo) != null) {
                                C1698500uBx c1698500uBx8 = this.n;
                                if (c1698500uBx8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                    c1698500uBx8 = null;
                                }
                                ((PlayletCardStruct) c1698500uBx8.mItems.get(i)).setInfo(seriesStructV2);
                            }
                            C1698500uBx c1698500uBx9 = this.n;
                            if (c1698500uBx9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            } else {
                                c1698500uBx2 = c1698500uBx9;
                            }
                            c1698500uBx2.notifyItemChanged(i);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        this.r = str;
        this.s = str2;
    }

    public final View HV(int i, Context context) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String secAuthorUid;
        String authorUid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        this.r = authorUid;
        this.s = secAuthorUid;
        this.u = aweme;
        C1698500uBx c1698500uBx = this.n;
        if (c1698500uBx != null) {
            c1698500uBx.x = this.u;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onLoadMoreResult(List<PlayletCardStruct> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        C1698500uBx c1698500uBx = this.n;
        C564640LyV c564640LyV = null;
        if (c1698500uBx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx = null;
        }
        c1698500uBx.resetLoadMoreState();
        C1698500uBx c1698500uBx2 = this.n;
        if (c1698500uBx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx2 = null;
        }
        c1698500uBx2.LLLLZI(list);
        if (list != null && list.isEmpty() && z) {
            C564640LyV c564640LyV2 = this.p;
            if (c564640LyV2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                c564640LyV = c564640LyV2;
            }
            ((C19274710Mc) c564640LyV.getModel()).b = false;
            loadMore();
        }
        handleHasMore(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onRefreshResult(List<PlayletCardStruct> list, boolean z) {
        String str;
        if (!isViewValid()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.w;
        if (this.v) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C1698500uBx c1698500uBx = null;
        C1697090u9g.LJIILJJIL(str, "playlet_personal_tab_refresh_duration", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("status", "success")), null, null);
        DmtStatusView dmtStatusView = this.f3908m;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
        DmtStatusView dmtStatusView2 = this.f3908m;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setLoadSucceed();
        FpsRecyclerView fpsRecyclerView = this.l;
        if (fpsRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            fpsRecyclerView = null;
        }
        fpsRecyclerView.setVisibility(0);
        C1698500uBx c1698500uBx2 = this.n;
        if (c1698500uBx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx2 = null;
        }
        c1698500uBx2.setData(list);
        if (!z) {
            handleHasMore(z);
            return;
        }
        if (list != null && list.isEmpty()) {
            C564640LyV c564640LyV = this.p;
            if (c564640LyV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                c564640LyV = null;
            }
            ((C19274710Mc) c564640LyV.getModel()).b = false;
            loadMore();
        }
        C1698500uBx c1698500uBx3 = this.n;
        if (c1698500uBx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c1698500uBx = c1698500uBx3;
        }
        c1698500uBx.o = this;
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0LyV, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getContext() == null) {
            return;
        }
        ProfileDarkBgExp.LIZ(view);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        this.o = builderCreateDefaultBuilder;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        View viewHV = HV(R.string.__res_0x7f1167cf, context);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        if (this.v) {
            i = R.string.__res_0x7f1167ce;
        } else {
            i = R.string.__res_0x7f1167cd;
        }
        View viewHV2 = HV(i, context2);
        DmtStatusView.Builder builder = this.o;
        C564640LyV c564640LyV = null;
        if (builder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusViewBuilder");
            builder = null;
        }
        builder.setErrorView(viewHV);
        builder.setEmptyView(viewHV2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHV, new ACListenerS40S0100000_2(this, 4564));
        DmtStatusView dmtStatusView = this.f3908m;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder2 = this.o;
        if (builder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusViewBuilder");
            builder2 = null;
        }
        dmtStatusView.setBuilder(builder2);
        this.f3909t = true;
        C1698500uBx c1698500uBx = new C1698500uBx(this.u, this.r, this.v, this.e);
        this.n = c1698500uBx;
        c1698500uBx.o = this;
        InterfaceC19288210Rh interfaceC19288210Rh = this.q;
        if (interfaceC19288210Rh != null) {
            boolValueOf = Boolean.valueOf(interfaceC19288210Rh.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            AhaUtil.Companion.getClass();
            view.setPadding(0, 0, 0, C1865690yXc.LIZ(58.0f));
        } else {
            view.setPadding(0, 0, 0, 0);
        }
        FpsRecyclerView fpsRecyclerView = this.l;
        if (fpsRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            fpsRecyclerView = null;
        }
        C1698500uBx c1698500uBx2 = this.n;
        if (c1698500uBx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1698500uBx2 = null;
        }
        fpsRecyclerView.setAdapter(c1698500uBx2);
        FpsRecyclerView fpsRecyclerView2 = this.l;
        if (fpsRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            fpsRecyclerView2 = null;
        }
        fpsRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        FpsRecyclerView fpsRecyclerView3 = this.l;
        if (fpsRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            fpsRecyclerView3 = null;
        }
        fpsRecyclerView3.setOverScrollMode(2);
        ?? r0 = new BaseListPresenter<C19274710Mc>() { // from class: X.0LyV
            @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2 = this.mModel;
                if (t2 != 0 && this.mView != 0) {
                    int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
                    boolean z = true;
                    if (listQueryType != 1) {
                        if (listQueryType != 2) {
                            if (listQueryType != 4 && listQueryType != 6 && listQueryType != 8) {
                                return;
                            }
                            C0XH9 c0xh9 = (C0XH9) this.mView;
                            List items = ((AbstractC1023460cdB) this.mModel).getItems();
                            if (((AbstractC1023460cdB) this.mModel).isHasMore()) {
                                this.mModel.getClass();
                            } else {
                                z = false;
                            }
                            c0xh9.onLoadMoreResult(items, z);
                            return;
                        }
                        C0XH9 c0xh92 = (C0XH9) this.mView;
                        List items2 = ((AbstractC1023460cdB) this.mModel).getItems();
                        if (((AbstractC1023460cdB) this.mModel).isPreHasMore()) {
                            this.mModel.getClass();
                        } else {
                            z = false;
                        }
                        c0xh92.onLoadLatestResult(items2, z);
                        return;
                    }
                    if (((AbstractC1023460cdB) this.mModel).isDataEmpty() && !((AbstractC1023460cdB) this.mModel).isHasMore()) {
                        ((C0XH9) this.mView).showLoadEmpty();
                    } else {
                        ((C0XH9) this.mView).onRefreshResult(((AbstractC1023460cdB) this.mModel).getItems(), ((AbstractC1023460cdB) this.mModel).isHasMore());
                    }
                }
            }
        };
        this.p = r0;
        r0.LJJ(this);
        C564640LyV c564640LyV2 = this.p;
        if (c564640LyV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            c564640LyV = c564640LyV2;
        }
        c564640LyV.bindModel(new C19274710Mc());
        if (this.c) {
            tryRefreshList();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d283b, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tok);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (FpsRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f3908m = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zaq), "findViewById(...)");
        EventBusWrapper.register(this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        String uid2;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        String secUid = null;
        if (data.LIZ) {
            if (z) {
                this.v = true;
            }
            this.q = data.LJIJI;
            this.d = data.LIZLLL;
            User user = data.LIZIZ;
            if (user != null) {
                uid2 = user.getUid();
            } else {
                uid2 = null;
            }
            User user2 = data.LIZIZ;
            if (user2 != null) {
                secUid = user2.getSecUid();
            }
            this.r = uid2;
            this.s = secUid;
            this.e = data.LJIIL;
            this.c = data.LJ;
            return;
        }
        if (z) {
            this.v = false;
            this.u = data.LIZJ;
        }
        this.q = data.LJIJI;
        this.d = data.LIZLLL;
        User user3 = data.LIZIZ;
        if (user3 != null) {
            uid = user3.getUid();
        } else {
            uid = null;
        }
        User user4 = data.LIZIZ;
        if (user4 != null) {
            secUid = user4.getSecUid();
        }
        this.r = uid;
        this.s = secUid;
        this.e = data.LJIILIIL;
    }
}
