package X;

import Y.ACListenerS16S0200000_2;
import Y.AObjectS161S0100000_23;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeInfoArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUiData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUserArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUserDiggInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeDiggViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS91S1300000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0bxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997720bxf extends AbstractC997640bxX {
    public DuxTextView e;
    public SmartImageView f;
    public boolean g;
    public int h;
    public long i;
    public GuessLikeDiggViewModel j;

    @Override // X.AbstractC997640bxX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1009660cGv.LIZJ(this);
    }

    public final String U() {
        GuessLikeBizData bizData;
        GuessLikeCardData guessLikeCardData = this.d;
        if (guessLikeCardData != null && (bizData = guessLikeCardData.getBizData()) != null) {
            return bizData.getAid();
        }
        return null;
    }

    public final boolean V() {
        GuessLikeUiData uiData;
        GuessLikeInfoArea infoArea;
        GuessLikeUserArea user;
        GuessLikeUserDiggInfo digg;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(U());
        if (awemeById != null) {
            if (awemeById.getUserDigg() != 1) {
                return false;
            }
            return true;
        }
        GuessLikeCardData guessLikeCardData = this.d;
        if (guessLikeCardData == null || (uiData = guessLikeCardData.getUiData()) == null || (infoArea = uiData.getInfoArea()) == null || (user = infoArea.getUser()) == null || (digg = user.getDigg()) == null || digg.getUserDigged() != 1) {
            return false;
        }
        return true;
    }

    public final void W() {
        C992170boi c992170boi;
        GuessLikeCardData guessLikeCardData = this.d;
        if (guessLikeCardData == null) {
            return;
        }
        ALambdaS91S1300000_23 aLambdaS91S1300000_23 = new ALambdaS91S1300000_23(guessLikeCardData, this, "click_like", new AccountProxyService.OnLoginCallback() { // from class: X.05OY
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.W();
            }
        }, 0);
        if (Intrinsics.areEqual("click_like", "click_like")) {
            if (DiggNotCheckLoginExperiment.LJFF()) {
                aLambdaS91S1300000_23.invoke();
                return;
            }
        } else if (!AccountProxyService.userService().isLogin()) {
            aLambdaS91S1300000_23.invoke();
            return;
        }
        boolean z = !V();
        C992170boi c992170boi2 = null;
        if (!this.g) {
            if (z) {
                Y(true);
                DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
                GuessLikeDiggViewModel guessLikeDiggViewModel = this.j;
                if (guessLikeDiggViewModel != null) {
                    C996410bvY c996410bvY = this.b;
                    if (c996410bvY != null) {
                        c992170boi = c996410bvY.a;
                    } else {
                        c992170boi = null;
                    }
                    guessLikeDiggViewModel.Yk1(guessLikeCardData, 1, c992170boi);
                }
                C996410bvY c996410bvY2 = this.b;
                if (c996410bvY2 != null) {
                    c992170boi2 = c996410bvY2.a;
                }
                if (c992170boi2 instanceof VideoViewModel) {
                    c992170boi2.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
                    linkedHashMap.put("outer_card_id", c992170boi2.LJJIFFI());
                    linkedHashMap.put("enter_method", "click");
                    c992170boi2.LIZ.LJ("like", linkedHashMap, c992170boi2);
                    return;
                }
                return;
            }
        } else if (!z) {
            Y(false);
            DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
            GuessLikeDiggViewModel guessLikeDiggViewModel2 = this.j;
            if (guessLikeDiggViewModel2 != null) {
                C996410bvY c996410bvY3 = this.b;
                if (c996410bvY3 != null) {
                    c992170boi2 = c996410bvY3.a;
                }
                guessLikeDiggViewModel2.Yk1(guessLikeCardData, 0, c992170boi2);
                return;
            }
            return;
        }
        boolean zV = V();
        this.g = zV;
        Y(zV);
    }

    public final void X() {
        int userDigged;
        GuessLikeUiData uiData;
        GuessLikeInfoArea infoArea;
        GuessLikeUserArea user;
        GuessLikeUserDiggInfo digg;
        GuessLikeUiData uiData2;
        GuessLikeInfoArea infoArea2;
        GuessLikeUserArea user2;
        GuessLikeUserDiggInfo digg2;
        GuessLikeUiData uiData3;
        GuessLikeInfoArea infoArea3;
        GuessLikeUserArea user3;
        GuessLikeUserDiggInfo digg3;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(U());
        boolean z = false;
        long diggCount = 0;
        if (awemeById != null) {
            this.h = awemeById.getUserDigg();
            AwemeStatistics statistics = awemeById.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            }
            this.i = diggCount;
            GuessLikeCardData guessLikeCardData = this.d;
            if (guessLikeCardData != null && (uiData3 = guessLikeCardData.getUiData()) != null && (infoArea3 = uiData3.getInfoArea()) != null && (user3 = infoArea3.getUser()) != null && (digg3 = user3.getDigg()) != null) {
                digg3.setUserDigged(awemeById.getUserDigg());
            }
        } else {
            GuessLikeCardData guessLikeCardData2 = this.d;
            if (guessLikeCardData2 != null && (uiData2 = guessLikeCardData2.getUiData()) != null && (infoArea2 = uiData2.getInfoArea()) != null && (user2 = infoArea2.getUser()) != null && (digg2 = user2.getDigg()) != null) {
                userDigged = digg2.getUserDigged();
            } else {
                userDigged = 0;
            }
            this.h = userDigged;
            GuessLikeCardData guessLikeCardData3 = this.d;
            if (guessLikeCardData3 != null && (uiData = guessLikeCardData3.getUiData()) != null && (infoArea = uiData.getInfoArea()) != null && (user = infoArea.getUser()) != null && (digg = user.getDigg()) != null) {
                diggCount = digg.getDiggCount();
            }
            this.i = diggCount;
        }
        if (this.h == 1) {
            z = true;
        }
        Y(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997720bxf(C991430bnW context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && obj != null && Intrinsics.areEqual(obj, U()) && event.LIZ == 13) {
            X();
        }
    }

    @Override // X.AbstractC997640bxX
    public final void T(C996410bvY model) {
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        GuessLikeDiggViewModel guessLikeDiggViewModel = (GuessLikeDiggViewModel) new ViewModelProvider(this.a.a).get(GuessLikeDiggViewModel.class);
        this.j = guessLikeDiggViewModel;
        if (guessLikeDiggViewModel != null && (mutableLiveData2 = guessLikeDiggViewModel.c) != null) {
            mutableLiveData2.observe(this.a.a.getLifeCycleOwner(), new AObjectS161S0100000_23(this, 13));
        }
        GuessLikeDiggViewModel guessLikeDiggViewModel2 = this.j;
        if (guessLikeDiggViewModel2 != null && (mutableLiveData = guessLikeDiggViewModel2.d) != null) {
            mutableLiveData.observe(this.a.a.getLifeCycleOwner(), new AObjectS161S0100000_23(this, 14));
        }
        X();
        C1009660cGv.LIZIZ(this);
    }

    public final void Y(boolean z) {
        int i;
        long j;
        String strLIZIZ;
        this.g = z;
        DuxTextView duxTextView = this.e;
        if (duxTextView != null) {
            if (z) {
                j = this.i;
                if (this.h == 0) {
                    j++;
                }
            } else {
                j = this.i;
                if (this.h == 1) {
                    j--;
                }
            }
            Long lValueOf = Long.valueOf(j);
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 155);
            if (lValueOf != null) {
                lValueOf.longValue();
                if (lValueOf.longValue() > 0) {
                    strLIZIZ = C1HGI.LIZIZ(lValueOf.longValue());
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getDisplayCount2(...)");
                } else {
                    strLIZIZ = (String) aLambdaS854S0100000_23.invoke();
                }
            } else {
                strLIZIZ = (String) aLambdaS854S0100000_23.invoke();
            }
            duxTextView.setText(strLIZIZ);
        }
        SmartImageView smartImageView = this.f;
        if (smartImageView != null) {
            if (z) {
                i = R.drawable.__res_0x7f084a1a;
            } else {
                i = R.drawable.__res_0x7f084a1d;
            }
            smartImageView.setImageResource(i);
        }
    }

    @Override // X.AbstractC997640bxX
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0o);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 238));
        }
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0p);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_6_res_0x7f0a5956);
        if (NearbyLargeFontModeCompat.LIZ()) {
            DuxTextView duxTextView = this.e;
            if (duxTextView != null) {
                C1111104Gc.LIZJ(duxTextView, DuxUnitExtensionKt.LIZ(Float.valueOf(duxTextView.getTextSize())));
            }
            SmartImageView smartImageView = this.f;
            if (smartImageView != null) {
                C1111104Gc.LIZ(12, 12, smartImageView);
            }
        }
    }
}
