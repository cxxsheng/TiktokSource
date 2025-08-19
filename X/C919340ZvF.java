package X;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.LiveMoreEntranceFloatWindowModel;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperiment;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperimentEnhanced;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919340ZvF extends AbstractC933230aHe {
    public final String c;
    public long d;
    public long e;
    public Boolean f;
    public ValueAnimator g;
    public int h;
    public final C919360ZvH i;

    @Override // X.AbstractC933230aHe
    public final void onStop() {
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.getLiveMultiTabNewService() != null) {
            C919360ZvH c919360ZvH = this.i;
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.removeVideoFloatManagerListener(c919360ZvH);
            }
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final int LJIJ() throws Resources.NotFoundException {
        int iPx2dip;
        MutableLiveData<Boolean> mutableLiveData;
        int dimensionPixelSize;
        Resources resources;
        if (LIZIZ() == null) {
            return -1;
        }
        FragmentActivity fragmentActivityLIZIZ = LIZIZ();
        if (!LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZLLL() || (iPx2dip = UIUtils.px2dip(fragmentActivityLIZIZ, C14HE.LJIJ) + LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZ()) <= 0) {
            return -1;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && this.h > 0) {
            int statusBarHeight = StatusBarUtil.getStatusBarHeight();
            int screenHeight = ScreenUtils.getScreenHeight(LIZIZ());
            int iDip2Px = (int) UIUtils.dip2Px(LIZIZ(), 52.0f);
            FragmentActivity fragmentActivityLIZIZ2 = LIZIZ();
            if (fragmentActivityLIZIZ2 != null && (resources = fragmentActivityLIZIZ2.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.uikit_default_title_bar_height);
            } else {
                dimensionPixelSize = iDip2Px;
            }
            if (dimensionPixelSize > 0) {
                iDip2Px = dimensionPixelSize;
            }
            int iPx2dip2 = UIUtils.px2dip(LIZIZ(), ((screenHeight - statusBarHeight) - iDip2Px) - this.h) - 70;
            if (iPx2dip2 > 0) {
                return iPx2dip2;
            }
        }
        return iPx2dip;
    }

    @Override // X.AbstractC933230aHe
    public final void onResume() throws Resources.NotFoundException {
        InterfaceC914390ZnG liveMultiTabNewService;
        int iLIZIZ;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkShowFloatWindow called activity:");
        sb.append(LIZIZ());
        sb.append(", currentFloatRoomId:");
        sb.append(this.d);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        if (LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LIZIZ() && LIZIZ() != null) {
            FragmentActivity fragmentActivityLIZIZ = LIZIZ();
            LiveMoreEntranceFloatWindowModel liveMoreEntranceFloatWindowModel = C914380ZnF.LIZ;
            if (liveMoreEntranceFloatWindowModel != null) {
                String str2 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryShowMultiTabFloatWindow roomId:");
                sb2.append(liveMoreEntranceFloatWindowModel.getRoom().getRoomId());
                C932530aGW.LJ(str2, StringBuilderCache.release(sb2));
                if (this.e != liveMoreEntranceFloatWindowModel.getRoom().getRoomId()) {
                    this.d = liveMoreEntranceFloatWindowModel.getRoom().getRoomId();
                    this.h = liveMoreEntranceFloatWindowModel.LIZLLL;
                    String str3 = this.c;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryShowMultiTabFloatWindow ");
                    sb3.append(liveMoreEntranceFloatWindowModel);
                    sb3.append(", currentFloatRoomId:");
                    sb3.append(this.d);
                    sb3.append(", floatViewHeight: ");
                    sb3.append(this.h);
                    C932530aGW.LJ(str3, StringBuilderCache.release(sb3));
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && (liveMultiTabNewService = liveService.getLiveMultiTabNewService()) != null) {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZLLL()) {
                            if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZLLL()) {
                                iLIZIZ = LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZIZ();
                                if (iLIZIZ > 0) {
                                    map2.put("layout_right_margin_dp", String.valueOf(iLIZIZ));
                                }
                            } else {
                                iLIZIZ = -1;
                            }
                            int iLJIJ = LJIJ();
                            if (iLJIJ > 0) {
                                map2.put("layout_bottom_margin_dp", String.valueOf(iLJIJ));
                            }
                            String str4 = this.c;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("tryShowMultiTabFloatWindow , defaultRightMarginDp:");
                            sb4.append(iLIZIZ);
                            sb4.append(", validBottomMarginDp: ");
                            sb4.append(iLJIJ);
                            C932530aGW.LJ(str4, StringBuilderCache.release(sb4));
                        }
                        ((C914370ZnE) liveMultiTabNewService).LIZ(fragmentActivityLIZIZ, map, map2);
                    }
                } else {
                    C932530aGW.LJ(this.c, "tryShowMultiTabFloatWindow start same so ignore");
                }
            }
            if (this.d > 0) {
                if (LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LIZLLL()) {
                    this.b.post(new Runnable() { // from class: X.0ZvG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C919340ZvF c919340ZvF = this.a;
                            c919340ZvF.LJIJI(c919340ZvF.LIZIZ());
                        }
                    });
                } else {
                    LJIJI(LIZIZ());
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZvH] */
    public C919340ZvF(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "LiveTabFloatWindowComponent";
        this.i = new IVideoFloatManager.VideoFloatManagerListener() { // from class: X.0ZvH
            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onShow() {
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LJI() {
                IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onClick() {
                this.a.h = 0;
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onReturnClick() {
                this.a.h = 0;
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onClose(boolean z) {
                this.a.h = 0;
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
                IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
                this.a.h = i4;
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LIZIZ(int i, int i2, int i3, int i4) {
                IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
                C919340ZvF c919340ZvF = this.a;
                c919340ZvF.h = i4;
                String str = c919340ZvF.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onShow left:");
                sb.append(i);
                sb.append(", top:");
                sb.append(i2);
                sb.append(", width:");
                sb.append(i3);
                sb.append(", height:");
                sb.append(i4);
                C932530aGW.LJ(str, StringBuilderCache.release(sb));
            }
        };
    }

    public final void LJIJI(FragmentActivity fragmentActivity) {
        InterfaceC914390ZnG liveMultiTabNewService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveMultiTabNewService = liveService.getLiveMultiTabNewService()) != null) {
            ((C914370ZnE) liveMultiTabNewService).LIZIZ(fragmentActivity);
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStopMultiTabFloatWindow, currentFloatRoomId:");
        sb.append(this.d);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Long> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJIIJJI() && (liveTabFeedCommonViewModelLIZLLL = LIZLLL()) != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.q) != null) {
            mutableLiveData2.observe(LJ(), new C513390Jy2(new ALambdaS906S0100000_22(this, 716)));
        }
        if (LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZLLL()) {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL2.e) != null) {
                mutableLiveData.observe(LJ(), new C513390Jy2(new ALambdaS906S0100000_22(this, 717)));
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && liveService.getLiveMultiTabNewService() != null) {
                C919360ZvH c919360ZvH = this.i;
                ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
                if (iLiveVideoFloatWindowService != null) {
                    iLiveVideoFloatWindowService.addVideoFloatManagerListener(c919360ZvH);
                }
            }
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageEnterMethod ");
        sb.append(C932210aG0.LIZ);
        sb.append(", currentFloatRoomId:");
        sb.append(this.d);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
    }
}
