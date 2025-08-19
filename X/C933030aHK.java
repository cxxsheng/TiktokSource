package X;

import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveChannelFrequencyControlSetting;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933030aHK extends AbstractC933230aHe {
    public LinearLayout c;
    public DuxGuestureGuideLottieAnimationView d;
    public DuxTextView e;
    public final C932660aGj f;
    public final C932650aGi g;
    public final int h;
    public final int i;
    public Disposable j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2733m;
    public Boolean n;
    public final long o;
    public long p;

    @Override // X.AbstractC933230aHe
    public final void onResume() {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        this.l = false;
        if (!this.f2733m && (liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
            LJIJJLI(value.booleanValue());
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        if (!C932210aG0.LIZLLL()) {
            return;
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.l = true;
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = this.d;
        if (duxGuestureGuideLottieAnimationView != null && duxGuestureGuideLottieAnimationView.isAnimating()) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
        }
        this.f2733m = false;
    }

    public final boolean LJIJ() {
        boolean zAreEqual;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "复访区已展示，不再展示点击引导");
            return false;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.s) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "用户已主动打开过复访区，不再展示点击引导");
            return false;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL3.k) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            if (this.l) {
                C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "页面不可见，不展示引导手势");
                return false;
            }
            if (SystemClock.elapsedRealtime() - this.p < this.o) {
                C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "距离上次展示手势间隔过短，不展示引导手势");
                return false;
            }
            return true;
        }
        C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "不在首个feed，不展示点击引导");
        return false;
    }

    public final boolean LJIJI() {
        boolean zAreEqual;
        String curSecUserId;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "复访区已收起，不展示上滑引导");
            return false;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.r) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "用户已主动上滑收起过，不再展示上滑引导");
            return false;
        }
        if (this.l) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "页面不可见，不展示上滑引导手势");
            return false;
        }
        if (SystemClock.elapsedRealtime() - this.p < this.o) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "距离上次展示手势间隔过短，不展示引导手势");
            return false;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curSecUserId = iAccountUserServiceUserService.getCurSecUserId()) == null) {
            curSecUserId = "";
        }
        if (!this.f.LIZJ(curSecUserId)) {
            C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "不满足频控要求，不展示引导手势");
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C933030aHK(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.f = new C932660aGj();
        this.g = new C932650aGi();
        this.h = LiveChannelFrequencyControlSetting.LIZ().LJIIIZ();
        this.i = LiveChannelFrequencyControlSetting.LIZ().LIZIZ();
        this.f2733m = true;
        this.o = LiveChannelFrequencyControlSetting.LIZ().LJ() * 1000;
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) {
                Disposable disposable = this.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = this.k;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.l = true;
                DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = this.d;
                if (duxGuestureGuideLottieAnimationView != null && duxGuestureGuideLottieAnimationView.isAnimating()) {
                    duxGuestureGuideLottieAnimationView.cancelAnimation();
                }
                this.f2733m = false;
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        if (c1690660tzJ != null) {
            if (c1690660tzJ.LIZ == 3 || c1690660tzJ.LIZ == 4) {
                this.l = false;
                if (!this.f2733m && (liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
                    LJIJJLI(value.booleanValue());
                }
            }
        }
    }

    public final void LJIJJ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData3;
        Integer value;
        if (z) {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL.f) != null && (value = mutableLiveData3.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.setTranslationY(linearLayout.getTranslationY() - iIntValue);
            }
        }
        LinearLayout linearLayout2 = this.c;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.c;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout3, null);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL2.u) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL3.v) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    public final void LJIJJLI(boolean z) {
        String curSecUserId;
        MutableLiveData<Boolean> mutableLiveData;
        String curSecUserId2;
        MutableLiveData<Boolean> mutableLiveData2;
        if (z) {
            Disposable disposable = this.j;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            if (LJIJ()) {
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService == null || (curSecUserId2 = iAccountUserServiceUserService.getCurSecUserId()) == null) {
                    curSecUserId2 = "";
                }
                if (!this.g.LIZJ(curSecUserId2)) {
                    C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "命中频控策略，不展示点击引导");
                } else {
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
                    if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                        C932530aGW.LIZIZ("LiveChannelGuideGestureComponent", "置顶栏正在展示，不展示点击引导");
                    } else {
                        Disposable disposable2 = this.k;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        Observable observableDelay = Observable.just("").delay(this.i, TimeUnit.SECONDS);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.k = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS147S1100000_22(this, curSecUserId2, 17), 251), new AConsumerS109S0100000_22((Function1) AFLambdaS378S0000000_20.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 251));
                    }
                }
            }
        } else {
            Disposable disposable3 = this.k;
            if (disposable3 != null && (!disposable3.isDisposed())) {
                disposable3.dispose();
            }
            if (LJIJI()) {
                IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
                if (iAccountUserServiceUserService2 == null || (curSecUserId = iAccountUserServiceUserService2.getCurSecUserId()) == null) {
                    curSecUserId = "";
                }
                Disposable disposable4 = this.j;
                if (disposable4 != null) {
                    disposable4.dispose();
                }
                Observable observableDelay2 = Observable.just("").delay(this.h, TimeUnit.SECONDS);
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                this.j = observableDelay2.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS147S1100000_22(this, curSecUserId, 18), 251), new AConsumerS109S0100000_22((Function1) AFLambdaS378S0000000_20.get$arr$(201), 251));
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.f13754t) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kdl);
        this.d = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p8r);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kfl);
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData.observe(LJ(), new C513370Jy0(new ALambdaS906S0100000_22(this, 704)));
        }
    }
}
