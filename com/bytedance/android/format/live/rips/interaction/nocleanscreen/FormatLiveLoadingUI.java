package com.bytedance.android.format.live.rips.interaction.nocleanscreen;

import X.C1708080uRP;
import X.C2277931DzA;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveLoadingApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveLoadingUI extends RipsUI<NothingLogic, C1708080uRP> implements IFormatLiveLoadingApi {
    public View containerView;
    public boolean isVisible;
    public PopupToast loadingToast;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b88;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    private final void handleShowLoading() {
        C2277931DzA c2277931DzA;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        String value = null;
        FormatLiveServiceLogic formatLiveServiceLogic = (FormatLiveServiceLogic) RipsDslKt.getRipsService((Context) getInjectionAware().get(Context.class, null), FormatLiveServiceLogic.class, RipsScene.FamiliarList);
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1702306eoMl1 = c2277931DzA.ml1()) != null) {
            value = interfaceC1702306eoMl1.getValue();
        }
        if (!Intrinsics.areEqual(value, "homepage_hot")) {
            showLoading(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        handleShowLoading();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveLoadingUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.containerView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.mtc);
        return viewOnCreateView;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveLoadingApi
    public void showLoading(boolean z) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        if (z == this.isVisible) {
            return;
        }
        if (z) {
            View view = this.containerView;
            if (view != null) {
                view.setVisibility(0);
            }
            Context context = (Context) getInjectionAware().get(Context.class, null);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1226, (ViewGroup) null);
            PopupToast popupToast = new PopupToast(context, viewInflate);
            popupToast.showToast();
            try {
                if (!popupToast.LJIIIZ && (doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fnp)) != null && doubleColorBallAnimationView.LIZJ()) {
                    doubleColorBallAnimationView.setVisibility(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.for.ut.FormatToastUtils", "showDoubleBallLoadingWithoutCancel", "java/lang/Exception", ProfileManager.VERSION);
            }
            DuxToast.lastShownPopup = new WeakReference<>(popupToast);
            this.loadingToast = popupToast;
        } else {
            View view2 = this.containerView;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            PopupToast popupToast2 = this.loadingToast;
            if (popupToast2 != null) {
                popupToast2.dismiss();
            }
        }
        this.isVisible = z;
    }
}
