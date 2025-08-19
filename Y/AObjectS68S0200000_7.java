package Y;

import X.C0DCZ;
import X.C0DE8;
import X.C0DMN;
import X.C0E4R;
import X.C0E4W;
import X.C332270Cta;
import X.C335400Cyd;
import X.C335740CzB;
import X.C335970CzY;
import X.C339280DBr;
import X.C339620DCz;
import X.C342950DPu;
import X.C342960DPv;
import X.C348080Ddz;
import X.C348220DeD;
import X.C348310DeM;
import X.C357840Dtj;
import X.C362400E2p;
import X.C492101p6;
import X.C596920NMp;
import X.InterfaceC20565515So;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.ec.core.widget.flow.FlowLayout;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.CommentSurveyDTO;
import com.bytedance.android.ec.model.response.SurveyOptionStruct;
import com.bytedance.android.ec.model.response.anchorv3.ProductSpecInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionAppointment;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentQuestionnaireLayout;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.shopping.feed.fullproductinflow.view.buybuttonsview.InflowFullBuyButtonsView;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InflowSkuWidget;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWord;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class AObjectS68S0200000_7 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C342950DPu) aObjectS68S0200000_7.l0).a.getClass();
            MatchPurchaseRepository.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
            C332270Cta c332270Cta = C332270Cta.LIZ;
            Context context = ((C342960DPv) aObjectS68S0200000_7.l1).getQContext().context();
            c332270Cta.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if (activityLIZ != null) {
                activityLIZ.finish();
            }
        }
    }

    public static final void onChanged$6(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        int iIntValue = ((Integer) obj).intValue() + ((C0E4W) aObjectS68S0200000_7.l0).d0().ul1();
        ViewGroup.LayoutParams layoutParams = ((View) aObjectS68S0200000_7.l1).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = Math.min(iIntValue, C357840Dtj.LIZIZ(94));
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        }
    }

    public static final void onChanged$4(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        ProductSpecInfoStruct specInfo;
        List<SpecDetail> specList;
        Object objFirstOrNull;
        SkuProductDetailInfo skuProductDetailInfo = (SkuProductDetailInfo) obj;
        if (skuProductDetailInfo != null) {
            Promotion promotionLJFF = ((C0DE8) aObjectS68S0200000_7.l0).LJFF();
            if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (specInfo = baseInfo.getSpecInfo()) != null && (specList = specInfo.getSpecList()) != null) {
                Iterator<T> it = specList.iterator();
                while (true) {
                    objFirstOrNull = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String strValueOf = String.valueOf(((SpecDetail) next).getSpecDetailId());
                    String[] specArray = skuProductDetailInfo.getSpecArray();
                    if (specArray != null) {
                        objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(specArray);
                    }
                    if (Intrinsics.areEqual(strValueOf, objFirstOrNull)) {
                        objFirstOrNull = next;
                        break;
                    }
                }
                SpecDetail specDetail = (SpecDetail) objFirstOrNull;
                if (specDetail != null) {
                    InflowSkuWidget skuWidget = ((BaseCardDetailView) aObjectS68S0200000_7.l1).getSkuWidget();
                    if (skuWidget != null) {
                        skuWidget.LIZ(String.valueOf(specDetail.getSpecDetailId()));
                        return;
                    }
                    return;
                }
            }
            InflowSkuWidget skuWidget2 = ((BaseCardDetailView) aObjectS68S0200000_7.l1).getSkuWidget();
            if (skuWidget2 == null) {
                return;
            }
            skuWidget2.LIZ("");
        }
    }

    public static final void onChanged$5(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        float fAbs;
        Integer num = (Integer) obj;
        View view = (View) aObjectS68S0200000_7.l0;
        if (num.intValue() < 0) {
            fAbs = 1.0f;
        } else if (num.intValue() > DimensUtilKt.dp2Px(((C596920NMp) aObjectS68S0200000_7.l1).getQContext().context(), 8.0f)) {
            fAbs = 0.0f;
        } else {
            Intrinsics.checkNotNull(num);
            fAbs = 1 - (Math.abs(num.intValue()) / DimensUtilKt.dp2Px(((C596920NMp) aObjectS68S0200000_7.l1).getQContext().context(), 8.0f));
        }
        view.setAlpha(fAbs);
    }

    public static final void onChanged$7(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        List<SearchSuggestWord> list = (List) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((FlowLayout) aObjectS68S0200000_7.l0);
        Intrinsics.checkNotNull(list);
        FlowLayout flowLayout = (FlowLayout) aObjectS68S0200000_7.l0;
        C0E4R c0e4r = (C0E4R) aObjectS68S0200000_7.l1;
        for (SearchSuggestWord searchSuggestWord : list) {
            c0e4r.getClass();
            flowLayout.addView(c0e4r.T(searchSuggestWord, new ALambdaS112S0101000_7(searchSuggestWord, (((ScreenUtils.getScreenWidth() - (ExtensionsKt.LIZ(16) * 2)) - ExtensionsKt.LIZ(16)) / 2) - (ExtensionsKt.LIZ(10) * 2), 12)));
        }
        final FlowLayout flowLayout2 = (FlowLayout) aObjectS68S0200000_7.l0;
        final ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(flowLayout2, (C0E4R) aObjectS68S0200000_7.l1, 168);
        Intrinsics.checkNotNullParameter(flowLayout2, "<this>");
        flowLayout2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0E4Q
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Intrinsics.checkNotNullParameter(view, "view");
                flowLayout2.removeOnLayoutChangeListener(this);
                aLambdaS480S0200000_7.invoke(view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C348310DeM c348310DeM = (C348310DeM) obj;
        StatusView statusView = (StatusView) ((C348080Ddz) aObjectS68S0200000_7.l0).getQuery().find(R.id.zk__res_0x7f0aa6de).view();
        int i = C348220DeD.LIZ[c348310DeM.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((C348080Ddz) aObjectS68S0200000_7.l0).getQuery().find(R.id.psd).view().setVisibility(4);
                    if (c348310DeM.LIZIZ != 0 && ECExperiments.LJJI().contains(Double.valueOf(c348310DeM.LIZIZ))) {
                        View view = (View) ((Ref.ObjectRef) aObjectS68S0200000_7.l1).element;
                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17__res_0x7f0ab721)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                        }
                        View view2 = (View) ((Ref.ObjectRef) aObjectS68S0200000_7.l1).element;
                        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._17__res_0x7f0ab722)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                        }
                    } else {
                        View view3 = (View) ((Ref.ObjectRef) aObjectS68S0200000_7.l1).element;
                        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._17__res_0x7f0ab721)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        }
                        View view4 = (View) ((Ref.ObjectRef) aObjectS68S0200000_7.l1).element;
                        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._17__res_0x7f0ab722)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                    }
                    statusView.showError();
                    return;
                }
                return;
            }
            ((C348080Ddz) aObjectS68S0200000_7.l0).getQuery().find(R.id.psd).view().setVisibility(0);
            statusView.reset();
            return;
        }
        ((C348080Ddz) aObjectS68S0200000_7.l0).getQuery().find(R.id.psd).view().setVisibility(4);
        statusView.showLoading();
    }

    public static final void onChanged$3(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) {
        String string;
        PromotionProductStruct promotionInfo;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionAppointment appointActivity;
        C0DCZ c0dcz = (C0DCZ) obj;
        Promotion promotionLJFF = ((C339620DCz) aObjectS68S0200000_7.l0).LIZIZ().LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (privilegeInfo = promotionInfo.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (appointActivity = activities.getAppointActivity()) != null) {
            appointActivity.setAppointment(Intrinsics.areEqual(c0dcz.LIZ, Boolean.TRUE));
            if (appointActivity.isAppointment()) {
                appointActivity.setAppointmentNum(appointActivity.getAppointmentNum() + 1);
            } else {
                appointActivity.setAppointmentNum(appointActivity.getAppointmentNum() - 1);
            }
        }
        TextView textView = ((InflowFullBuyButtonsView) aObjectS68S0200000_7.l1).h;
        if (textView != null) {
            if (Intrinsics.areEqual(c0dcz.LIZ, Boolean.TRUE)) {
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context = ((InflowFullBuyButtonsView) aObjectS68S0200000_7.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                string = companion.getString(context, R.string.__res_0x7f11172e, new Object[0]);
            } else {
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context2 = ((InflowFullBuyButtonsView) aObjectS68S0200000_7.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                string = companion2.getString(context2, R.string.__res_0x7f1118f2, new Object[0]);
            }
            textView.setText(string);
        }
    }

    public static final void onChanged$1(AObjectS68S0200000_7 aObjectS68S0200000_7, Object obj) throws Throwable {
        SurveyOptionStruct surveyOptionStruct;
        String opDesc;
        SurveyOptionStruct surveyOptionStruct2;
        CommentSurveyDTO commentSurveyDTO = (CommentSurveyDTO) obj;
        if (commentSurveyDTO == null) {
            ECBaseHostService.INSTANCE.getIECSPService().setInt("comment_questionnaire_show_counts", 0);
            return;
        }
        CommentQuestionnaireLayout commentQuestionnaireLayout = (CommentQuestionnaireLayout) aObjectS68S0200000_7.l0;
        if (!commentQuestionnaireLayout.c) {
            return;
        }
        InterfaceC20565515So interfaceC20565515So = (InterfaceC20565515So) aObjectS68S0200000_7.l1;
        TextView textView = commentQuestionnaireLayout.d;
        if (textView != null) {
            textView.setText(commentSurveyDTO.getDesc());
        }
        TextView textView2 = commentQuestionnaireLayout.e;
        String opDesc2 = null;
        if (textView2 != null) {
            List<SurveyOptionStruct> options = commentSurveyDTO.getOptions();
            if (options != null && (surveyOptionStruct2 = (SurveyOptionStruct) CollectionsKt___CollectionsKt.firstOrNull((List) options)) != null) {
                opDesc = surveyOptionStruct2.getOpDesc();
            } else {
                opDesc = null;
            }
            textView2.setText(opDesc);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS8S0300000_7(commentQuestionnaireLayout, textView2, commentSurveyDTO, 1));
        }
        TextView textView3 = commentQuestionnaireLayout.f;
        if (textView3 != null) {
            List<SurveyOptionStruct> options2 = commentSurveyDTO.getOptions();
            if (options2 != null && (surveyOptionStruct = (SurveyOptionStruct) C492101p6.LIZ(options2)) != null) {
                opDesc2 = surveyOptionStruct.getOpDesc();
            }
            textView3.setText(opDesc2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS8S0300000_7(commentQuestionnaireLayout, textView3, commentSurveyDTO, 2));
        }
        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
        C0DMN.LIZ.getClass();
        final String commentModule = C0DMN.LIZIZ;
        final Context context = commentQuestionnaireLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c335400Cyd.getClass();
        Intrinsics.checkNotNullParameter(commentModule, "commentModule");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C339280DBr c339280DBr = new C339280DBr();
            c339280DBr.a = commentModule;
            C335970CzY.LIZLLL(c339280DBr, context);
        } else {
            Single.fromCallable(new Callable() { // from class: X.0DBq
                public final /* synthetic */ int a = 2;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C339280DBr c339280DBr2 = new C339280DBr();
                    c339280DBr2.a = commentModule;
                    int i = this.a;
                    if (i != 0) {
                        if (i == 2) {
                            C335970CzY.LIZIZ(c339280DBr2, context);
                        }
                    } else {
                        C335970CzY.LIZJ(c339280DBr2, context);
                    }
                    c339280DBr2.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c339280DBr2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c339280DBr2;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
        }
        Completable completableComplete = Completable.complete();
        long beginTime = commentSurveyDTO.getBeginTime();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Disposable disposableSubscribe = completableComplete.delay(beginTime, timeUnit).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS573S0100000_7(commentQuestionnaireLayout, 0)).delay(commentSurveyDTO.getContinueTime(), timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AActionS201S0300000_7(commentQuestionnaireLayout, interfaceC20565515So, commentSurveyDTO, 0));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        commentQuestionnaireLayout.g = C362400E2p.LIZ(disposableSubscribe, commentQuestionnaireLayout);
        ((CommentQuestionnaireLayout) aObjectS68S0200000_7.l0).c = false;
    }

    public AObjectS68S0200000_7(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
