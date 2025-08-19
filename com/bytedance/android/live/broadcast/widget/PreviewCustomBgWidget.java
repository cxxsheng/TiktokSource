package com.bytedance.android.live.broadcast.widget;

import X.C0C7G;
import X.C0Q7B;
import X.C0Q7G;
import X.C0Q7I;
import X.C0QC0;
import X.C1441490nVQ;
import X.C1454900nr3;
import X.C1480900oWz;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C280670AsY;
import X.C303170Bnk;
import X.C671310QEs;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1480980oX7;
import X.InterfaceC1702406ep;
import X.InterfaceC671370QEy;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.VoiceLiveThemeApi;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.theme.IMiddlewareVoiceLiveThemeManager$CC;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewCustomBgWidget;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.theme.ThemeRedDotUtilKt;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.audio.GetLatestBGResponse;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "AUDIO_THEME")
/* loaded from: classes8.dex */
public final class PreviewCustomBgWidget extends AbsPreviewWidget implements IEntranceContext, InterfaceC671370QEy {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final IInteractService B;
    public View p;
    public C0QC0 q;
    public C0Q7I r;
    public C0Q7G s;

    /* renamed from: t, reason: collision with root package name */
    public Fragment f5678t;
    public HSImageView u;
    public boolean v;
    public final Map<Integer, VoiceLiveTheme> w = new LinkedHashMap();
    public final Lazy x = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 45));
    public final Lazy y = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 48));
    public final AObjectS153S0100000_15 z = new AObjectS153S0100000_15(this, 6);
    public final Map<String, String> A = new LinkedHashMap();

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewCustomBgWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d387a;
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final boolean isPreviewScene() {
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.y, this, C[1]);
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final String getLiveType() {
        return C0C7G.LIZ(Jg().gl1().getValue());
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> pc() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.A);
        ((LinkedHashMap) this.A).clear();
        return linkedHashMap;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCustomBgWidget.class, "eventViewModel", "getEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewCustomBgWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final int Ah() {
        Object obj;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        PreviewAudioInteractModeViewModel value;
        PropertyOwner propertyOwner;
        StartLiveViewModel startLiveViewModelZh = zh();
        if (startLiveViewModelZh == null || (interfaceC1702406epAl1 = startLiveViewModelZh.al1()) == null || (value = interfaceC1702406epAl1.getValue()) == null || (propertyOwner = value.b) == null || (obj = propertyOwner.c) == null) {
            obj = AudioInteractMode.Radio;
        }
        if (obj == AudioInteractMode.KTV) {
            return 1;
        }
        if (obj == AudioInteractMode.Chorus) {
            return 100;
        }
        if (obj == AudioInteractMode.Chat) {
            return 2;
        }
        return 5;
    }

    public final void Eh() {
        View view = this.p;
        if (view != null) {
            view.setVisibility(8);
        }
        LiveImageUtils.LJIIJJI(this.u, R.drawable.__res_0x7f087041);
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, false);
        }
        C1441490nVQ c1441490nVQ2 = this.h;
        if (c1441490nVQ2 != null) {
            c1441490nVQ2.LJIIL(null, R.drawable.__res_0x7f087041, null, false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0QC0 c0qc0 = this.q;
        if (c0qc0 != null && c0qc0.isShowing()) {
            C0QC0 c0qc02 = this.q;
            if (c0qc02 != null) {
                c0qc02.dismiss();
            }
            this.q = null;
        }
        C0Q7G c0q7g = this.s;
        if (c0q7g != null) {
            c0q7g.LIZLLL(this.z, Ah());
        }
    }

    public PreviewCustomBgWidget() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        this.B = (IInteractService) iServiceLJIIJ;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0Q7B themeManager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HSImageView hSImageView;
        LiveMode value;
        C280670AsY c280670AsYLIZIZ;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        Observable<LiveMode> observableOnValueChanged;
        Disposable disposableSubscribe;
        PreviewAudioInteractModeViewModel value2;
        PropertyOwner propertyOwner;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl12;
        super.onCreate();
        BroadcastService.Companion.getClass();
        ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        IInteractService iInteractService = this.B;
        FragmentActivity activity = null;
        if (iInteractService != null) {
            themeManager = iInteractService.getThemeManager(true);
        } else {
            themeManager = null;
        }
        Intrinsics.checkNotNull(themeManager, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.theme.IVoiceLiveThemeManager");
        C0Q7G c0q7g = (C0Q7G) themeManager;
        this.s = c0q7g;
        if (c0q7g != null) {
            IMiddlewareVoiceLiveThemeManager$CC.requestThemeList$default(c0q7g, 5, null, 2, null);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gax);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.kze);
        } else {
            hSImageView = null;
        }
        this.u = hSImageView;
        if (hSImageView != null) {
            hSImageView.setActualImageResource(R.drawable.__res_0x7f087041);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIL(null, R.drawable.__res_0x7f087041, null, false);
        }
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ != null && (interfaceC1162204ZtGl12 = previewWidgetContextLIZ.gl1()) != null) {
            value = interfaceC1162204ZtGl12.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.AUDIO && (value2 = zh().al1().getValue()) != null && (propertyOwner = value2.b) != null && propertyOwner.c != 0) {
            Bh(Ah());
        }
        PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ2 != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ2.gl1()) != null && (observableOnValueChanged = interfaceC1162204ZtGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 59), 29))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class);
        Fragment fragment = this.f5678t;
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        this.r = iLiveSDKService.createImagePicker(activity, this.f5678t, "PreviewTheme", 9, 16, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, new InterfaceC1480980oX7() { // from class: X.0QEr
            @Override // X.InterfaceC1480980oX7
            public final void onCanceled() {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onError(String str) {
            }

            @Override // X.InterfaceC1480980oX7
            public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
            }

            @Override // X.InterfaceC1480980oX7
            public final void onPicked(String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) {
                FragmentActivity activity2;
                if (!new File(str).exists()) {
                    String str3 = VoiceLiveTheme.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ugc background don't exists in path ");
                    sb.append(str);
                    ALogger.e(str3, StringBuilderCache.release(sb));
                    return;
                }
                if (i == -1) {
                    return;
                }
                C671310QEs.LIZIZ();
                PreviewCustomBgWidget previewCustomBgWidget = this.a;
                C0Q7G c0q7g2 = previewCustomBgWidget.s;
                if (c0q7g2 != null) {
                    Fragment fragment2 = previewCustomBgWidget.f5678t;
                    if (fragment2 != null) {
                        activity2 = fragment2.getActivity();
                    } else {
                        activity2 = null;
                    }
                    Intrinsics.checkNotNull(str);
                    c0q7g2.LJIIL(activity2, 0L, str, iThemeShowArea, i, c0qaj);
                }
            }
        }, this, null);
        this.k = new ALambdaS899S0100000_15(this, 60);
        this.l = new ALambdaS846S0100000_15(this, 46);
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC671370QEy.class, this);
        }
        zh().al1().LIZ(new ALambdaS899S0100000_15(this, 62));
    }

    public final void Bh(int i) {
        VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) ((LinkedHashMap) this.w).get(Integer.valueOf(i));
        if (voiceLiveTheme != null) {
            Ch(i, voiceLiveTheme);
            return;
        }
        ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 47);
        ALambdaS119S0101000_15 aLambdaS119S0101000_15 = new ALambdaS119S0101000_15(this, i, 3);
        aLambdaS846S0100000_15.invoke();
        Observable<C941030aUE<GetLatestBGResponse>> latestOfficeBg = ((VoiceLiveThemeApi) LiveBroadcastBaseClient.LIZ(VoiceLiveThemeApi.class)).getLatestOfficeBg(i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        getCompositeDisposable().add(latestOfficeBg.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(aLambdaS119S0101000_15, (Function1<? super InterfaceC1445140nbJ, Unit>) 63), 29), new AConsumerS102S0100000_15((Function1) new ALambdaS477S0200000_4(this, (PreviewCustomBgWidget) aLambdaS119S0101000_15, (Function1<? super VoiceLiveTheme, Unit>) 3), 29)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC671370QEy
    public final void W11(String eventPage) {
        Object mode;
        String str;
        boolean z;
        boolean z2;
        String str2;
        C0QC0 c0qc0OpenVoiceLiveThemeDialog;
        Dialog dialog;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        PreviewAudioInteractModeViewModel value;
        PropertyOwner propertyOwner;
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        final int iAh = Ah();
        C0Q7G c0q7g = this.s;
        if (c0q7g != null) {
            c0q7g.LIZ(iAh, this, this.z);
        }
        StartLiveViewModel startLiveViewModelZh = zh();
        if (startLiveViewModelZh == null || (interfaceC1702406epAl1 = startLiveViewModelZh.al1()) == null || (value = interfaceC1702406epAl1.getValue()) == null || (propertyOwner = value.b) == null || (mode = propertyOwner.c) == null) {
            mode = AudioInteractMode.Radio;
        }
        boolean z3 = this.v;
        Intrinsics.checkNotNullParameter(mode, "mode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mode == AudioInteractMode.KTV) {
            linkedHashMap.put("function_type", "ktv");
        } else if (mode == AudioInteractMode.Chorus) {
            linkedHashMap.put("function_type", "chorus");
        } else if (mode == AudioInteractMode.Radio) {
            linkedHashMap.put("function_type", "live");
        } else if (mode == AudioInteractMode.Chat) {
            linkedHashMap.put("function_type", "radio");
            if (C671310QEs.LIZ()) {
                linkedHashMap.put("function_type", "party");
            }
        }
        linkedHashMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("event_page", eventPage);
        linkedHashMap.put("live_type", "voice_live");
        if (z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("if_dot", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_theme_entrance_click", linkedHashMap, new Object[0]);
        if (this.q == null) {
            z = true;
        } else {
            z = false;
        }
        IInteractService iInteractService = this.B;
        if (iInteractService != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str3 = null;
        if (z & z2) {
            if (iInteractService != null) {
                c0qc0OpenVoiceLiveThemeDialog = iInteractService.openVoiceLiveThemeDialog(this.context, true, eventPage, this.r, iAh);
            } else {
                c0qc0OpenVoiceLiveThemeDialog = 0;
            }
            this.q = c0qc0OpenVoiceLiveThemeDialog;
            if ((c0qc0OpenVoiceLiveThemeDialog instanceof Dialog) && (dialog = (Dialog) c0qc0OpenVoiceLiveThemeDialog) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new DialogInterface.OnDismissListener() { // from class: X.0QEv
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        PreviewCustomBgWidget previewCustomBgWidget = this.a;
                        ((LiveData) ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(previewCustomBgWidget.x, previewCustomBgWidget, PreviewCustomBgWidget.C[0])).n.getValue()).postValue(Boolean.FALSE);
                        PreviewCustomBgWidget previewCustomBgWidget2 = this.a;
                        C0Q7G c0q7g2 = previewCustomBgWidget2.s;
                        if (c0q7g2 != null) {
                            c0q7g2.LIZLLL(previewCustomBgWidget2.z, iAh);
                        }
                    }
                });
            }
        }
        C0QC0 c0qc0 = this.q;
        if (c0qc0 != null) {
            c0qc0.setEventPage(eventPage);
            ((LiveData) ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.x, this, C[0])).n.getValue()).postValue(Boolean.TRUE);
            c0qc0.updateBgType(iAh);
            c0qc0.show();
        }
        this.v = false;
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, true);
        }
        Eh();
        VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) ((LinkedHashMap) this.w).get(Integer.valueOf(iAh));
        if (voiceLiveTheme != null) {
            str2 = voiceLiveTheme.imageUri;
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            if (voiceLiveTheme != null) {
                str3 = voiceLiveTheme.imageUri;
            }
            ThemeRedDotUtilKt.increaseThemeRedDotCount("pre", iAh, str3, 2.0d);
        }
    }

    public static boolean Dh(int i, VoiceLiveTheme voiceLiveTheme) {
        if (voiceLiveTheme == null || TextUtils.isEmpty(voiceLiveTheme.imageUri) || !VoiceLiveTheme.isImageModelValid(voiceLiveTheme.staticBackground)) {
            return false;
        }
        return ThemeRedDotUtilKt.shouldShowThemeRedDot("pre", i, voiceLiveTheme.imageUri, 3.0d);
    }

    public final void Ch(int i, VoiceLiveTheme voiceLiveTheme) {
        if (Dh(i, voiceLiveTheme)) {
            View view = this.p;
            if (view != null) {
                view.setVisibility(0);
            }
            ImageLoader.bindImage(this.u, voiceLiveTheme.thumbnailBackground, R.drawable.__res_0x7f087041);
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIILL(true, false);
            }
            C1441490nVQ c1441490nVQ2 = this.h;
            if (c1441490nVQ2 != null) {
                c1441490nVQ2.LJIIL((ImageModel) ModelXCastToKt.toModel(voiceLiveTheme.thumbnailBackground), R.drawable.__res_0x7f087041, null, false);
                return;
            }
            return;
        }
        Eh();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (Intrinsics.areEqual(LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            C0Q7I c0q7i = this.r;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LJIILJJIL(i, i2, intent);
                return;
            }
            return;
        }
        C0Q7I c0q7i2 = this.r;
        if (c0q7i2 == null) {
            return;
        }
        ((C1480900oWz) c0q7i2).LJIILIIL(i, i2, intent);
    }
}
