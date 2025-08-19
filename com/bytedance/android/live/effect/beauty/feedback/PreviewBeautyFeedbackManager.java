package com.bytedance.android.live.effect.beauty.feedback;

import X.C939700aS5;
import X.InterfaceC1485280oe3;
import X.InterfaceC939680aS3;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class PreviewBeautyFeedbackManager {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public FeedbackCard LJII;
    public final Lazy LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public Disposable LJIIJJI;
    public boolean LJIIL;
    public Disposable LJIILIIL;
    public boolean LJIILJJIL;
    public InterfaceC939680aS3 LJIILL;

    public PreviewBeautyFeedbackManager() {
        SettingKey<C939700aS5> settingKey = LiveEffectSettings.LIVE_EFFECT_BEAUTY_FEEDBACK_CONFIG;
        this.LIZIZ = settingKey.getValue().LJ();
        this.LIZJ = settingKey.getValue().LIZLLL();
        this.LIZLLL = settingKey.getValue().LIZIZ();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 273));
    }

    public final void LIZ() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (this.LJIIIZ) {
            ALogger.e("PreviewBeautyFeedbackManager", "onBeautyFragmentShow: should hide before show");
            return;
        }
        this.LJIIIZ = true;
        if (this.LJFF && !this.LIZLLL) {
            ALogger.d("PreviewBeautyFeedbackManager", "onBeautyFragmentShow: already show, return");
            return;
        }
        if (!this.LJI) {
            ALogger.d("PreviewBeautyFeedbackManager", "onBeautyFragmentShow: no valid feedback data, get feedback data");
            FeedbackApi feedbackApi = (FeedbackApi) LiveClient.get().getService(FeedbackApi.class);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            RxUtilKt.LIZIZ(feedbackApi.getLiveRoomFeedbackCard(0L, 0L, currentUserIdStr, "create_room_beautify").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 82), 11), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(34), 11)), this.LIZ);
        }
        long j = 1000;
        if (this.LJ < this.LIZIZ * j) {
            ALogger.d("PreviewBeautyFeedbackManager", "onBeautyFragmentShow: not meet show time condition, start timer");
            this.LJIIL = true;
            this.LJIIJ = System.currentTimeMillis();
            this.LJIIJJI = Observable.timer((this.LIZIZ * j) - this.LJ, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 84), 11));
        }
        ALogger.d("PreviewBeautyFeedbackManager", "onBeautyFragmentShow: try show feedback");
        LIZIZ();
    }

    public final void LIZIZ() {
        boolean z;
        boolean z2 = this.LJI;
        boolean z3 = false;
        if (this.LJ >= this.LIZIZ * 1000) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJII != null) {
            z3 = true;
        }
        if (z2 && z && z3) {
            ALogger.d("PreviewBeautyFeedbackManager", "tryShowFeedback: valid check pass, show feedback");
            FeedbackCard feedbackCard = this.LJII;
            if (feedbackCard == null) {
                ALogger.e("PreviewBeautyFeedbackManager", "realShowFeedBack: feedbackData is null, show fail");
                return;
            }
            if (this.LJIILJJIL) {
                ALogger.e("PreviewBeautyFeedbackManager", "realShowFeedBack: feedback is showing, show fail");
                return;
            }
            this.LJIILJJIL = true;
            InterfaceC939680aS3 interfaceC939680aS3 = this.LJIILL;
            if (interfaceC939680aS3 != null) {
                interfaceC939680aS3.LIZ(feedbackCard);
            }
            this.LJFF = true;
            ALogger.d("PreviewBeautyFeedbackManager", "realShowFeedBack: start hide timer");
            this.LJIILIIL = Observable.timer(this.LIZJ, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 83), 11));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("validFeedbackDataCheckResult: ");
        sb.append(z2);
        sb.append(", showTimeConditionCheckResult: ");
        sb.append(z);
        sb.append(", feedbackDataShowConditionCheckResult: ");
        sb.append(z3);
        ALogger.d("PreviewBeautyFeedbackManager", StringBuilderCache.release(sb));
    }
}
