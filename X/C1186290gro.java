package X;

import Y.AFunctionS459S0100000_26;
import Y.ARunnableS362S0100000_26;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.repo.fetcher.api.InnerSearchHotSearchApi;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1186290gro extends ScrollView implements C0ZAZ {
    public final int a;
    public final boolean b;
    public C1320900kMv c;
    public View d;
    public final C1320490kMG e;
    public final LinearLayout f;
    public View g;
    public SearchNilInfo h;
    public DmtDefaultView i;
    public DmtDefaultStatus j;

    public final int getPageIndex() {
        return this.a;
    }

    public final SearchNilInfo getSearchNilInfo() {
        return this.h;
    }

    private final String getHotSearchEnterFrom() {
        if (this.a == C1165780gKj.LIZIZ) {
            return "general_search";
        }
        return "search_result";
    }

    public final DmtDefaultView getEmptyDefaultView() {
        DmtDefaultView dmtDefaultView = this.i;
        if (dmtDefaultView != null) {
            return dmtDefaultView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("emptyDefaultView");
        return null;
    }

    public final String getSearchEnterFrom() {
        int i = this.a;
        if (i == C1165780gKj.LIZIZ) {
            return "hot_search_general_search";
        }
        if (i == C1165780gKj.LIZJ) {
            return "hot_search_video_search";
        }
        return "";
    }

    public DmtDefaultStatus getStatus() {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840c0);
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        return dmtDefaultStatusBuild;
    }

    public void LIZ() {
        DmtDefaultStatus dmtDefaultStatus = null;
        setEmptyDefaultView(new DmtDefaultView(getContext(), null));
        this.j = getStatus();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getEmptyDefaultView(), new LinearLayout.LayoutParams(-1, UnitUtils.dp2px(380.0d)));
        DmtDefaultView emptyDefaultView = getEmptyDefaultView();
        DmtDefaultStatus dmtDefaultStatus2 = this.j;
        if (dmtDefaultStatus2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatus");
        } else {
            dmtDefaultStatus = dmtDefaultStatus2;
        }
        emptyDefaultView.setStatus(dmtDefaultStatus);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getEmptyDefaultView(), R.id.layout_parent);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            int dimension = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f0709f5);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(dimension, 0, dimension, 0);
        }
        this.f.addView(getEmptyDefaultView());
    }

    public final void setSearchNilInfo(SearchNilInfo searchNilInfo) {
        this.h = searchNilInfo;
    }

    public final void setEmptyDefaultView(DmtDefaultView dmtDefaultView) {
        Intrinsics.checkNotNullParameter(dmtDefaultView, "<set-?>");
        this.i = dmtDefaultView;
    }

    @Override // X.C0ZAZ
    public void setStatus(DmtDefaultStatus dmtDefaultStatus) {
        if (dmtDefaultStatus == null) {
            return;
        }
        getEmptyDefaultView().setStatus(dmtDefaultStatus);
        this.j = dmtDefaultStatus;
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchEmptyView", "com_ss_android_ugc_aweme_discover_widget_SearchEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) throws Throwable {
        View view;
        View view2;
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        String str2 = null;
        if (Intrinsics.areEqual(changedView, this) && i == 0 && (((i2 = this.a) == C1165780gKj.LIZIZ || i2 == C1165780gKj.LIZJ) && !this.b)) {
            SearchNilInfo searchNilInfo = this.h;
            if (searchNilInfo != null) {
                str = searchNilInfo.nilItem;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                Single.fromObservable(request(0)).map(new AFunctionS459S0100000_26(AFLambdaS386S0000000_28.get$arr$(52), 4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<List<HotSearchItem>>() { // from class: X.0grn
                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(List<HotSearchItem> list) {
                        C1320900kMv c1320900kMv;
                        List<HotSearchItem> t2 = list;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        if (this.a.isAttachedToWindow() && (c1320900kMv = this.a.c) != null) {
                            if (CollectionUtils.isEmpty(t2)) {
                                ViewUtils.LJIILIIL(c1320900kMv.itemView, 8);
                                return;
                            }
                            if (c1320900kMv.k2(t2)) {
                                return;
                            }
                            c1320900kMv.j2(t2);
                            TagFlowLayout tagFlowLayout = c1320900kMv.c;
                            if (tagFlowLayout == null) {
                                return;
                            }
                            TimonTransmit.android_view_View_post(tagFlowLayout, new ARunnableS362S0100000_26(c1320900kMv, 1));
                        }
                    }
                });
            }
        }
        SearchNilInfo searchNilInfo2 = this.h;
        if (searchNilInfo2 != null) {
            str2 = searchNilInfo2.nilItem;
        }
        if (TextUtils.isEmpty(str2)) {
            C1320900kMv c1320900kMv = this.c;
            if (c1320900kMv != null && (view2 = c1320900kMv.itemView) != null) {
                view2.setVisibility(8);
            }
            View view3 = this.g;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        C1320900kMv c1320900kMv2 = this.c;
        if (c1320900kMv2 != null && (view = c1320900kMv2.itemView) != null) {
            view.setVisibility(0);
        }
        View view4 = this.g;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kMG] */
    public C1186290gro(Context context, int i, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = z;
        this.e = new SimpleFetcher<Integer, HotSearchListResponse>() { // from class: X.0kMG
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                InnerSearchHotSearchApi.LIZ.getClass();
                InnerSearchHotSearchApi innerSearchHotSearchApi = C1260120imt.LIZIZ;
                Integer numValueOf = Integer.valueOf(iIntValue);
                TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
                Observable observableSubscribeOn = innerSearchHotSearchApi.getHotSearchList(numValueOf, TrackMacUtils.LIZ(), 0, "", " ", "").map(new AFunctionS459S0100000_26(AFLambdaS386S0000000_28.get$arr$(51), 2)).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }
        };
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        setFillViewport(true);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        LIZ();
        if ((i == C1165780gKj.LIZIZ || i == C1165780gKj.LIZJ) && !z) {
            String hotSearchEnterFrom = getHotSearchEnterFrom();
            InterfaceC1320880kMt interfaceC1320880kMt = new InterfaceC1320880kMt() { // from class: X.0gKY
                @Override // X.InterfaceC1320880kMt
                public final void DO(HotSearchItem item, String enterFrom) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    HotSpotParam hotSpotParam = new HotSpotParam();
                    hotSpotParam.setKeyword(item.getWord());
                    hotSpotParam.setRealSearchWord(item.getRealSearchWord());
                    hotSpotParam.setSearchFrom(2);
                    hotSpotParam.setEnterFrom(this.a.getSearchEnterFrom());
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Intrinsics.checkNotNull(hotSpotParam);
                    C879910YXa.a.LIZLLL("unknown");
                    HotSpotFeedService.LIZ().launchHotSpot(context2, hotSpotParam);
                }
            };
            int i2 = C1320900kMv.i;
            this.c = new C1320900kMv(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3048, this, false), hotSearchEnterFrom, interfaceC1320880kMt);
            View view = new View(getContext());
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06009d));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, UnitUtils.dp2px(0.5d));
            marginLayoutParams.leftMargin = UnitUtils.dp2px(16.0d);
            marginLayoutParams.rightMargin = UnitUtils.dp2px(16.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            this.g = view;
            linearLayout.addView(view);
            C1320900kMv c1320900kMv = this.c;
            Intrinsics.checkNotNull(c1320900kMv);
            this.d = c1320900kMv.itemView;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams2.bottomMargin = UnitUtils.dp2px(24.0d);
            C1320900kMv c1320900kMv2 = this.c;
            Intrinsics.checkNotNull(c1320900kMv2);
            linearLayout.addView(c1320900kMv2.itemView, marginLayoutParams2);
        }
    }
}
