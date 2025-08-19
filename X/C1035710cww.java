package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.presenter.poi.FeedPoiApi;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.model.KeyuserFeedGuide;
import com.ss.android.ugc.aweme.poi.model.KeyuserFeedGuideText;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035710cww extends FeedKtAsyncPresenter {
    public final CompositeDisposable q = new CompositeDisposable();
    public String r = "";
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final CleanModeCommand f2824t;
    public Aweme u;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJIZL(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        LJJJJLI();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.q.clear();
        this.u = null;
    }

    public final void LJJJJLI() {
        getQuery().LJIIJ(R.id.kok).LJJIJLIJ(8);
        getQuery().LJJ(new ALambdaS855S0100000_24(this, 526));
    }

    public C1035710cww() {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "FeedPoiKeyUserGuideCardPresenter");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZJ();
        cleanModeCommand.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.ihc), Integer.valueOf(R.id.b3i), Integer.valueOf(R.id.igb), Integer.valueOf(R.id.t_f_res_0x7f0a8546), Integer.valueOf(R.id.t___res_0x7f0a84ed)}));
        cleanModeCommand.LJFF = false;
        this.f2824t = cleanModeCommand;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() throws Throwable {
        String aid;
        Aweme aweme = this.u;
        if (aweme != null) {
            if (C1035740cwz.LIZ(aweme)) {
                getQuery().LJIIJ(R.id.kok).LJJIJLIJ(0);
                getQuery().LJJ(new ALambdaS855S0100000_24(this, 525));
                FeedPoiApi.LIZ.getClass();
                C411110FxS.LIZ().reportKeyUserCardShow(this.r).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<AnonymousClass0849>() { // from class: X.0cwy
                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(AnonymousClass0849 t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        this.a.q.add(d);
                    }
                });
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("card_type", this.r);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_daren_poi_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.poi.FeedPoiKeyUserGuideCardPresenter", "com.ss.android.ugc.aweme.feed.presenter.poi.FeedPoiKeyUserGuideCardPresenter", "reportShow", "()V", "0");
                C1035740cwz.LIZ++;
                return;
            }
            LJJJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        QLiveData<Integer> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).e;
        C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Integer>() { // from class: X.0cjs
            @Override // X.AbstractC1321470kNq
            public final /* bridge */ /* synthetic */ void LIZ(Integer num) {
                num.intValue();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void onHolderResumeP(C1690660tzJ data) throws Throwable {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onHolderResumeP(data);
        if (this.s) {
            this.s = false;
            FeedPoiApi.LIZ.getClass();
            C411110FxS.LIZ().checkKeyUserCardShow(this.r).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<AnonymousClass0849>() { // from class: X.0cwx
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.q.add(d);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(AnonymousClass0849 anonymousClass0849) {
                    AnonymousClass0849 t2 = anonymousClass0849;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (Intrinsics.areEqual(t2.LIZ(), Boolean.FALSE)) {
                        this.a.LJJJJLI();
                    }
                }
            });
        }
    }

    public final void LJJJJLL(String str) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("card_type", this.r);
        eventMapBuilderNewBuilder.appendParam("button_title", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_daren_poi_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.poi.FeedPoiKeyUserGuideCardPresenter", "com.ss.android.ugc.aweme.feed.presenter.poi.FeedPoiKeyUserGuideCardPresenter", "sendClickTrack", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        PoiBizStruct poiBizStruct;
        KeyuserFeedGuide keyuserFeedGuide;
        String title;
        KeyuserFeedGuideText iconDesc;
        List<String> urlList;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (keyuserFeedGuide = poiBizStruct.getKeyuserFeedGuide()) != null) {
            this.u = videoItemParams.getAweme();
            String cardType = keyuserFeedGuide.getCardType();
            if (cardType == null) {
                cardType = "";
            }
            this.r = cardType;
            RemoteImageView remoteImageView = (RemoteImageView) getQuery().LJIIJ(R.id.iv_icon).LJJIJL();
            if (remoteImageView != null) {
                UrlModel icon = keyuserFeedGuide.getIcon();
                if (icon != null && (urlList = icon.getUrlList()) != null && !urlList.isEmpty()) {
                    remoteImageView.setVisibility(0);
                    FrescoHelper.LJIIJJI(icon, remoteImageView);
                } else {
                    remoteImageView.setVisibility(8);
                }
            }
            DuxTextView duxTextView = (DuxTextView) getQuery().LJIIJ(R.id.tv_title).LJJIJL();
            if (duxTextView != null && (iconDesc = keyuserFeedGuide.getIconDesc()) != null) {
                LJJJJZ(duxTextView, iconDesc);
            }
            View viewLJJIJL = getQuery().LJIIJ(R.id.iv_close).LJJIJL();
            if (viewLJJIJL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS40S0100000_2(this, 2116));
            }
            TextView textView = (TextView) getQuery().LJIIJ(R.id.tv_content).LJJIJL();
            if (textView != null && (title = keyuserFeedGuide.getTitle()) != null) {
                textView.setText(title);
            }
            DuxTextView duxTextView2 = (DuxTextView) getQuery().LJIIJ(R.id.tv_button).LJJIJL();
            if (duxTextView2 != null) {
                KeyuserFeedGuideText buttonText = keyuserFeedGuide.getButtonText();
                if (buttonText != null) {
                    LJJJJZ(duxTextView2, buttonText);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS4S0300000_2(this, keyuserFeedGuide, duxTextView2, 88));
            }
        }
    }

    public static void LJJJJZ(DuxTextView duxTextView, KeyuserFeedGuideText keyuserFeedGuideText) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        duxTextView.setTextSize(1, keyuserFeedGuideText.getFontSize());
        String text = keyuserFeedGuideText.getText();
        if (text != null) {
            duxTextView.setText(text);
        }
        String textBg = keyuserFeedGuideText.getTextBg();
        if (textBg != null) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textBg);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.p.fee156", "setesty", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
            }
            duxTextView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        String textColor = keyuserFeedGuideText.getTextColor();
        if (textColor != null) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre.p.fee156", "setesty", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = ViewCompat.MEASURED_STATE_MASK;
            }
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        }
    }
}
