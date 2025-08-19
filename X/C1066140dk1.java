package X;

import Y.ASListenerS15S0100000_24;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentFragmentAdapter;
import com.ss.android.ugc.aweme.ad.comment.fragment.CommentFragmentDelegate$initViewModel$3;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.AdInfo;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.AppAdCommentModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.DiggResultModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.Tag;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.comment.ConvertFeedbackDetailModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0dk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066140dk1 {
    public final Fragment LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public RecyclerView LJIIJ;
    public TextView LJIIJJI;
    public TagFlowLayout LJIIL;
    public View LJIILIIL;
    public int LJIILJJIL;
    public AdCommentFragmentAdapter LJIILL;
    public DmtStatusView LJIILLIIL;
    public final int LJIIZILJ;
    public C1066080djv LJIJ;
    public long LJIJI;
    public Aweme LJIJJ;
    public BottomSheetBehavior<View> LJIJJLI;
    public Tag LJIL;
    public AppAdCommentModel LJJ;
    public C1066200dk7 LJJI;
    public final C1066050djs LJJIFFI;

    public final String LIZ() {
        AdConvertCommentModel adConvertCommentModel;
        int type;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LJIJJ);
        if (awemeRawAdLIZIZ == null || (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) == null || (type = adConvertCommentModel.getType()) == 1) {
            return "service_tab";
        }
        if (type != 2) {
            if (type != 3) {
                return "service_tab";
            }
            return "product_tab";
        }
        return "app_tab";
    }

    public final void LIZLLL() {
        TagFlowLayout tagFlowLayout;
        if (this.LIZ instanceof BottomSheetDialogFragment) {
            LJ("othershow", "comment_tag", true);
        } else {
            if (!this.LJIIIZ || (tagFlowLayout = this.LJIIL) == null || tagFlowLayout.getAdapter() == null) {
                return;
            }
            LJ("othershow", "comment_tag", true);
        }
    }

    public final void LJFF(boolean z) {
        C1060580db3 c1060580db3;
        if (z) {
            AdCommentFragmentAdapter adCommentFragmentAdapter = this.LJIILL;
            if (adCommentFragmentAdapter != null && (c1060580db3 = adCommentFragmentAdapter.i) != null) {
                c1060580db3.c.setVisibility(8);
            }
            DmtStatusView dmtStatusView = this.LJIILLIIL;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.LJIILLIIL;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showLoading();
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView3 = this.LJIILLIIL;
        if (dmtStatusView3 == null) {
            return;
        }
        dmtStatusView3.reset();
    }

    public final void LIZJ(int i) {
        C1066080djv c1066080djv = this.LJIJ;
        String tagId = null;
        if (c1066080djv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djv = null;
        }
        if (i == 1) {
            c1066080djv.i = 1;
            LJFF(true);
            Long lValueOf = Long.valueOf(this.LJIJI);
            int i2 = c1066080djv.i;
            int i3 = this.LJIIZILJ;
            Tag tag = this.LJIL;
            if (tag != null) {
                tagId = tag.getTagId();
            }
            c1066080djv.Zk1(new C1066120djz(lValueOf, i2, i3, tagId, this.LIZLLL, this.LJI, false, null, 192));
            return;
        }
        AdCommentFragmentAdapter adCommentFragmentAdapter = this.LJIILL;
        if (adCommentFragmentAdapter != null) {
            adCommentFragmentAdapter.LLLLLILLIL(true);
        }
        Long lValueOf2 = Long.valueOf(this.LJIJI);
        int i4 = c1066080djv.i;
        int i5 = this.LJIIZILJ;
        Tag tag2 = this.LJIL;
        if (tag2 != null) {
            tagId = tag2.getTagId();
        }
        C1066120djz c1066120djz = new C1066120djz(lValueOf2, i4, i5, tagId, null, null, false, null, ReportExperiment.MASK_REPORT);
        if (c1066080djv.f) {
            return;
        }
        c1066080djv.h = 2;
        c1066080djv.Yk1(c1066120djz);
    }

    public final void LIZIZ(final View view) {
        long jLongValue;
        String aid;
        String authorUid;
        CommentStruct adCommentStruct;
        AdConvertCommentModel adConvertCommentModel;
        ConvertFeedbackDetailModel convertFeedbackDetailModel;
        AdConvertCommentModel adConvertCommentModel2;
        ConvertFeedbackDetailModel convertFeedbackDetailModel2;
        TextView textView;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        this.LJIIJ = recyclerView;
        if (recyclerView == null) {
            return;
        }
        this.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1y6_res_0x7f0ab5b5);
        this.LJIIL = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_3_res_0x7f0a3fcf);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4om_res_0x7f0ac6f5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tg0);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = (int) (UIUtils.getScreenHeight(this.LIZ.getContext()) - UIUtils.dip2Px(this.LIZ.getContext(), 52.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0dk5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view2;
                C1066140dk1 c1066140dk1 = this.a;
                Object parent = view.getParent();
                BottomSheetBehavior<View> bottomSheetBehaviorFrom = null;
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    view2.setBackgroundColor(0);
                    bottomSheetBehaviorFrom = BottomSheetBehavior.from(view2);
                }
                c1066140dk1.LJIJJLI = bottomSheetBehaviorFrom;
                C1066140dk1 c1066140dk12 = this.a;
                BottomSheetBehavior<View> bottomSheetBehavior = c1066140dk12.LJIJJLI;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setPeekHeight((int) (UIUtils.getScreenHeight(c1066140dk12.LIZ.getContext()) - UIUtils.dip2Px(c1066140dk12.LIZ.getContext(), 52.0f)));
                }
                BottomSheetBehavior<View> bottomSheetBehavior2 = this.a.LJIJJLI;
                if (bottomSheetBehavior2 != null) {
                    bottomSheetBehavior2.setHideable(true);
                }
            }
        });
        Long l = this.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJIJI = jLongValue;
        this.LJIILLIIL = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Aweme aweme2 = this.LJIJJ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, null, 0, CommentListScene.PRODUCT_EVALUATION);
        videoCommentPageParam.setEnterMethod("inflow_inner_text_reply");
        videoCommentPageParam.setEnterFrom(videoCommentPageParam.getEventType());
        Aweme aweme3 = this.LJIJJ;
        if (aweme3 != null && (aweme = aweme3.commentFeedOuterAweme) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        videoCommentPageParam.setAuthorUid(authorUid);
        videoCommentPageParam.setEnableComment(true);
        Aweme aweme4 = this.LJIJJ;
        if (aweme4 != null) {
            adCommentStruct = AwemeRawAdExtensions.getAdCommentStruct(aweme4);
        } else {
            adCommentStruct = null;
        }
        videoCommentPageParam.setAdCommentStruct(adCommentStruct);
        videoCommentPageParam.setCommentClose(false);
        videoCommentPageParam.setCommentLimited(false);
        AdCommentFragmentAdapter adCommentFragmentAdapter = new AdCommentFragmentAdapter(this.LIZ, recyclerView, true, videoCommentPageParam, this.LJ, this.LJFF);
        this.LJIILL = adCommentFragmentAdapter;
        adCommentFragmentAdapter.k = null;
        Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(String.valueOf(this.LJIJI));
        this.LJIJJ = awemeLJIIJJI;
        AdCommentFragmentAdapter adCommentFragmentAdapter2 = this.LJIILL;
        if (adCommentFragmentAdapter2 != null) {
            adCommentFragmentAdapter2.f8467m = awemeLJIIJJI;
            adCommentFragmentAdapter2.n = LIZ();
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LJIJJ);
        if (awemeRawAdLIZIZ != null && (adConvertCommentModel2 = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null && (convertFeedbackDetailModel2 = adConvertCommentModel2.getConvertFeedbackDetailModel()) != null && (textView = this.LJIIJJI) != null) {
            textView.setText(this.LIZ.getResources().getString(R.string.__res_0x7f11162c, CommentDisplayHelper.getDisplayCount(Long.valueOf(convertFeedbackDetailModel2.getFeedbackCount()))));
        }
        TagFlowLayout tagFlowLayout = this.LJIIL;
        if (tagFlowLayout != null) {
            tagFlowLayout.setMaxLine(2);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.LIZ.getContext()));
        recyclerView.setAdapter(this.LJIILL);
        DmtStatusView dmtStatusView = this.LJIILLIIL;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(null);
        }
        recyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 3));
        Fragment fragment = this.LIZ;
        boolean z = fragment instanceof BottomSheetDialogFragment;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragment);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        C1066080djv c1066080djvLIZ = C1064590dhW.LIZ(viewModelProviderOf);
        this.LJIJ = c1066080djvLIZ;
        if (c1066080djvLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djvLIZ = null;
        }
        MutableLiveData<List<FeedBackModel>> mutableLiveData = c1066080djvLIZ.a;
        Fragment fragment2 = this.LIZ;
        boolean z2 = fragment2 instanceof BottomSheetDialogFragment;
        LifecycleOwner viewLifecycleOwner = fragment2;
        if (!z2 || fragment2 == null) {
            viewLifecycleOwner = fragment2.getViewLifecycleOwner();
        }
        mutableLiveData.observe(viewLifecycleOwner, new C507430JoQ(new ALambdaS497S0200000_24(this, c1066080djvLIZ, 12)));
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveData2 = c1066080djvLIZ.b;
        Fragment fragment3 = this.LIZ;
        boolean z3 = fragment3 instanceof BottomSheetDialogFragment;
        LifecycleOwner viewLifecycleOwner2 = fragment3;
        if (!z3 || fragment3 == null) {
            viewLifecycleOwner2 = fragment3.getViewLifecycleOwner();
        }
        mutableLiveData2.observe(viewLifecycleOwner2, new C507430JoQ(new ALambdaS497S0200000_24(this, c1066080djvLIZ, 13)));
        MutableLiveData<AppAdCommentModel> mutableLiveData3 = c1066080djvLIZ.d;
        Fragment fragment4 = this.LIZ;
        boolean z4 = fragment4 instanceof BottomSheetDialogFragment;
        LifecycleOwner viewLifecycleOwner3 = fragment4;
        if (!z4 || fragment4 == null) {
            viewLifecycleOwner3 = fragment4.getViewLifecycleOwner();
        }
        mutableLiveData3.observe(viewLifecycleOwner3, new C507430JoQ(new ALambdaS497S0200000_24(this, c1066080djvLIZ, 14)));
        MutableLiveData<DiggResultModel> mutableLiveData4 = c1066080djvLIZ.e;
        Fragment fragment5 = this.LIZ;
        boolean z5 = fragment5 instanceof BottomSheetDialogFragment;
        LifecycleOwner viewLifecycleOwner4 = fragment5;
        if (!z5 || fragment5 == null) {
            viewLifecycleOwner4 = fragment5.getViewLifecycleOwner();
        }
        mutableLiveData4.observe(viewLifecycleOwner4, new C507430JoQ(new ALambdaS908S0100000_24(this, 103)));
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LJIJJ);
        if (awemeRawAdLIZIZ2 != null && (adConvertCommentModel = awemeRawAdLIZIZ2.getAdConvertCommentModel()) != null && (convertFeedbackDetailModel = adConvertCommentModel.getConvertFeedbackDetailModel()) != null && convertFeedbackDetailModel.getFeedbackCount() > 0) {
            LIZJ(1);
        }
        AdCommentFragmentAdapter adCommentFragmentAdapter3 = this.LJIILL;
        if (adCommentFragmentAdapter3 != null) {
            adCommentFragmentAdapter3.o = new CommentFragmentDelegate$initViewModel$3(this);
        }
        AdCommentFragmentAdapter adCommentFragmentAdapter4 = this.LJIILL;
        if (adCommentFragmentAdapter4 != null) {
            adCommentFragmentAdapter4.p = new ALambdaS908S0100000_24(this, 104);
        }
        if (this.LJIIIIZZ) {
            C1066200dk7 c1066200dk7 = new C1066200dk7();
            this.LJJI = c1066200dk7;
            if (c1066200dk7.LIZ == null) {
                c1066200dk7.LIZ = SmartServiceManager.Companion.instance().getService("smart_client_llm");
            }
            SmartService smartService = c1066200dk7.LIZ;
            if (smartService != null) {
                C19948512ue c19948512ue = new C19948512ue();
                c19948512ue.LJIIJJI("business_model_v1", "scene_model");
                smartService.LIZLLL("preloadResource", c19948512ue);
            }
        }
    }

    public final void LJ(String str, String str2, boolean z) {
        AdInfo adInfo;
        Object objValueOf;
        Object objValueOf2;
        AdConvertCommentModel adConvertCommentModel;
        String name;
        String string;
        String name2;
        AppAdCommentModel appAdCommentModel = this.LJJ;
        ConvertFeedbackDetailModel convertFeedbackDetailModel = null;
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        convertFeedbackDetailModel = null;
        if (appAdCommentModel != null) {
            adInfo = appAdCommentModel.getAdInfo();
        } else {
            adInfo = null;
        }
        long feedbackCount = 0;
        if (Intrinsics.areEqual(this.LIZJ, "ad_comment_list_page") && adInfo != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String str3 = this.LIZJ;
            Long creativeId = adInfo.getCreativeId();
            if (creativeId == null || (string = creativeId.toString()) == null) {
                string = "0";
            }
            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str3, str, string, adInfo.getLogExtra(), "0", null);
            if (z) {
                Tag tag = this.LJIL;
                if (tag != null) {
                    name2 = tag.getName();
                } else {
                    name2 = null;
                }
                c19818112ZcLIZ.LIZJ(name2, "tag_name");
                Tag tag2 = this.LJIL;
                if (tag2 != null) {
                    numValueOf = Integer.valueOf(tag2.getCount());
                }
                c19818112ZcLIZ.LIZJ(numValueOf, "tag_num");
            } else {
                AppAdCommentModel appAdCommentModel2 = this.LJJ;
                if (appAdCommentModel2 != null) {
                    feedbackCount = appAdCommentModel2.getTotal();
                }
                c19818112ZcLIZ.LIZJ(Long.valueOf(feedbackCount), "feedback_num");
                c19818112ZcLIZ.LIZJ(Double.valueOf(adInfo.getPositiveRate()), "grade_rate");
                c19818112ZcLIZ.LIZJ(Double.valueOf(adInfo.getNegativeRate()), "neg_rate");
            }
            c19818112ZcLIZ.LIZLLL(str2, "refer");
            c19818112ZcLIZ.LJIIIZ();
            return;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer(this.LIZJ, str, AwemeRawAdExtensions.LIZIZ(this.LJIJJ), str2);
        if (z) {
            Tag tag3 = this.LJIL;
            if (tag3 != null) {
                name = tag3.getName();
            } else {
                name = null;
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(name, "tag_name");
            Tag tag4 = this.LJIL;
            if (tag4 != null) {
                numValueOf2 = Integer.valueOf(tag4.getCount());
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(numValueOf2, "tag_num");
        } else {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LJIJJ);
            if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null && (convertFeedbackDetailModel = adConvertCommentModel.getConvertFeedbackDetailModel()) != null) {
                feedbackCount = convertFeedbackDetailModel.getFeedbackCount();
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(Long.valueOf(feedbackCount), "feedback_num");
            if (convertFeedbackDetailModel != null) {
                objValueOf = Double.valueOf(convertFeedbackDetailModel.getApplauseRate());
            } else {
                objValueOf = 0;
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(objValueOf, "grade_rate");
            if (convertFeedbackDetailModel != null) {
                objValueOf2 = Double.valueOf(convertFeedbackDetailModel.getNegativeRate());
            } else {
                objValueOf2 = 0;
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(objValueOf2, "neg_rate");
        }
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0djs] */
    public C1066140dk1(Fragment fragment, Long l, String eventTag, Long l2, Long l3, Long l4, Boolean bool, Boolean bool2, boolean z, int i) {
        l2 = (i & 8) != 0 ? null : l2;
        l3 = (i & 16) != 0 ? null : l3;
        l4 = (i & 32) != 0 ? null : l4;
        bool = (i & 64) != 0 ? null : bool;
        bool2 = (i & 128) != 0 ? Boolean.FALSE : bool2;
        z = (i & 256) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(eventTag, "eventTag");
        this.LIZ = fragment;
        this.LIZIZ = l;
        this.LIZJ = eventTag;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
        this.LJI = bool;
        this.LJII = bool2;
        this.LJIIIIZZ = z;
        this.LJIIZILJ = 10;
        this.LJJIFFI = new InterfaceC1066240dkB() { // from class: X.0djs
            @Override // X.InterfaceC1066240dkB
            public final void LIZ(int i2, String originComment, String highlightStr) {
                RecyclerView.LayoutManager layoutManager;
                LinearLayoutManager linearLayoutManager;
                List<? extends C1060600db5> list;
                Object next;
                int position;
                FeedBackModel feedBackModel;
                Object next2;
                FeedBackModel feedBackModel2;
                String feedBackDetail;
                Intrinsics.checkNotNullParameter(originComment, "originComment");
                Intrinsics.checkNotNullParameter(highlightStr, "highlightStr");
                AdCommentFragmentAdapter adCommentFragmentAdapter = this.LIZ.LJIILL;
                if (adCommentFragmentAdapter != null) {
                    Pair highlightData = TuplesKt.to(Integer.valueOf(i2), highlightStr);
                    Intrinsics.checkNotNullParameter(highlightData, "highlightData");
                    Iterator<T> it = adCommentFragmentAdapter.g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            C1060600db5 c1060600db5 = (C1060600db5) next2;
                            FeedBackModel feedBackModel3 = c1060600db5.LJ;
                            if (feedBackModel3 != null && feedBackModel3.getId() == ((Number) highlightData.getFirst()).intValue() && (feedBackModel2 = c1060600db5.LJ) != null && (feedBackDetail = feedBackModel2.getFeedBackDetail()) != null && StringsKt__StringsKt.contains$default((CharSequence) feedBackDetail, (CharSequence) highlightData.getSecond(), false, 2, (Object) null)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    C1060600db5 c1060600db52 = (C1060600db5) next2;
                    if (c1060600db52 != null) {
                        FeedBackModel feedBackModel4 = c1060600db52.LJ;
                        if (feedBackModel4 != null) {
                            feedBackModel4.setLlmExtractHighlight((String) highlightData.getSecond());
                        }
                        FeedBackModel feedBackModel5 = c1060600db52.LJ;
                        if (feedBackModel5 != null) {
                            adCommentFragmentAdapter.notifyItemChanged(feedBackModel5.getPosition(), "comment_highlight_text");
                        }
                    }
                }
                RecyclerView recyclerView = this.LIZ.LJIIJ;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    AdCommentFragmentAdapter adCommentFragmentAdapter2 = this.LIZ.LJIILL;
                    if (adCommentFragmentAdapter2 != null && (list = adCommentFragmentAdapter2.g) != null) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                C1060600db5 c1060600db53 = (C1060600db5) next;
                                FeedBackModel feedBackModel6 = c1060600db53.LJ;
                                if (feedBackModel6 != null && feedBackModel6.getId() == i2 && (feedBackModel = c1060600db53.LJ) != null && !feedBackModel.isReportLlmHighlight()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1060600db5 c1060600db54 = (C1060600db5) next;
                        if (c1060600db54 != null) {
                            C1066140dk1 c1066140dk1 = this.LIZ;
                            FeedBackModel feedBackModel7 = c1060600db54.LJ;
                            if (feedBackModel7 != null) {
                                position = feedBackModel7.getPosition();
                            } else {
                                position = 0;
                            }
                            if (iFindFirstVisibleItemPosition <= position && position <= iFindLastVisibleItemPosition && c1066140dk1.LJIIIZ) {
                                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("landing_ad", AwemeRawAdExtensions.LIZIZ(c1066140dk1.LJIJJ), "othershow", null);
                                c19818112ZcLJ.LJII("llm_highlight");
                                c19818112ZcLJ.LIZJ(originComment, "origin_text");
                                c19818112ZcLJ.LIZJ(highlightStr, "highlight_text");
                                c19818112ZcLJ.LJIIIZ();
                                FeedBackModel feedBackModel8 = c1060600db54.LJ;
                                if (feedBackModel8 != null) {
                                    feedBackModel8.setReportLlmHighlight(true);
                                }
                            }
                        }
                    }
                }
            }
        };
    }
}
