package com.bytedance.android.live.broadcast.widget;

import X.C0Q7B;
import X.C12M5;
import X.C1454900nr3;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1443860nZF;
import X.InterfaceC653400PdH;
import X.ViewTreeObserverOnGlobalLayoutListenerC1443850nZE;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PreviewAudioRoomLayoutWidget extends AbsPreviewWidget {
    public static final /* synthetic */ int C = 0;
    public Boolean B;
    public final View p;
    public View r;
    public InterfaceC653400PdH s;

    /* renamed from: t, reason: collision with root package name */
    public View f5674t;
    public InterfaceC1443860nZF u;
    public IVoiceLiveTheme y;
    public IInitInfoSetting z;
    public final String q = "PreviewAudioRoomLayoutWidget";
    public final Map<AudioInteractMode, View> v = new LinkedHashMap();
    public final int w = UtilityKotlinExtentionsKt.LJIIJ(355);
    public final float x = 0.7f;
    public final ViewTreeObserverOnGlobalLayoutListenerC1443850nZE A = new ViewTreeObserverOnGlobalLayoutListenerC1443850nZE(this);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d386c;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.q;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        InterfaceC653400PdH interfaceC653400PdH = this.s;
        if (interfaceC653400PdH != null) {
            interfaceC653400PdH.release();
        }
        View view = this.p;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.A);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0Q7B themeManager;
        ViewTreeObserver viewTreeObserver;
        super.onCreate();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<C12M5<IAudienceSetting>> setting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).getSetting(0L, secUid);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(setting.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 11), 183), new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(jCurrentTimeMillis, this, 12), 183)));
        BroadcastService.Companion.getClass();
        ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        ViewTreeObserverOnGlobalLayoutListenerC1443850nZE viewTreeObserverOnGlobalLayoutListenerC1443850nZE = this.A;
        viewTreeObserverOnGlobalLayoutListenerC1443850nZE.a = new int[0];
        viewTreeObserverOnGlobalLayoutListenerC1443850nZE.onGlobalLayout();
        View view = this.p;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.A);
        }
        ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class).getValue()).al1().LIZ(new ALambdaS914S0100000_30(this, 364));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(true)) != null) {
            themeManager.LJIILIIL(2, this, new AObjectS167S0100000_30(this, 27));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode == LiveMode.AUDIO) {
            View view = this.contentView;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.contentView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public PreviewAudioRoomLayoutWidget(ConstraintLayout constraintLayout) {
        this.p = constraintLayout;
    }

    public static boolean zh(PreviewSourceParam previewSourceParam) {
        Integer scene = previewSourceParam.getScene();
        if (scene != null && scene.intValue() == 5) {
            Integer uiLayout = previewSourceParam.getUiLayout();
            if (uiLayout == null || uiLayout.intValue() != 21) {
                Integer uiLayout2 = previewSourceParam.getUiLayout();
                if (uiLayout2 == null || uiLayout2.intValue() != 22) {
                    Integer uiLayout3 = previewSourceParam.getUiLayout();
                    if (uiLayout3 == null || uiLayout3.intValue() != 26) {
                        Integer uiLayout4 = previewSourceParam.getUiLayout();
                        if (uiLayout4 == null || uiLayout4.intValue() != 27) {
                            Integer uiLayout5 = previewSourceParam.getUiLayout();
                            if (uiLayout5 != null && uiLayout5.intValue() == 30) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ah(com.bytedance.android.live.broadcast.model.AudioInteractMode r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewAudioRoomLayoutWidget.Ah(com.bytedance.android.live.broadcast.model.AudioInteractMode, boolean):void");
    }
}
