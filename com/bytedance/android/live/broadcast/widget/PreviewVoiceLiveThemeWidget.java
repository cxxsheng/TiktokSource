package com.bytedance.android.live.broadcast.widget;

import X.C04YG;
import X.C0C7G;
import X.C0Q7B;
import X.C0Q7G;
import X.C0Q7I;
import X.C0QC0;
import X.C1454900nr3;
import X.C1480900oWz;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1480980oX7;
import X.InterfaceC1702406ep;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.theme.IMiddlewareVoiceLiveThemeManager$CC;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewVoiceLiveThemeWidget;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.radio.RadioDarkMaskView;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.LIVE_AUDIO_LIVE_WEBP;
import com.bytedance.android.livesdk.config.LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_KTV_LIVE_THEME_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_KTV_USE_FULL_SCREEN_THEME;
import com.bytedance.android.livesdk.config.LIVE_RADIO_DARK_MASK_OPT;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.radio.VideoThemeView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.AnimatedBgInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class PreviewVoiceLiveThemeWidget extends AbsPreviewWidget implements IEntranceContext {
    public static final /* synthetic */ KProperty<Object>[] G;
    public C0Q7G A;
    public Fragment B;
    public View C;
    public final IInteractService F;
    public HSImageView p;
    public HSImageView q;
    public VideoThemeView r;
    public HSImageView s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5702t;
    public C0QC0 u;
    public C0Q7I v;
    public HSImageView w;
    public RadioDarkMaskView x;
    public final Lazy y = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy z = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final AObjectS153S0100000_15 D = new AObjectS153S0100000_15(this, 9);
    public final AObjectS153S0100000_15 E = new AObjectS153S0100000_15(this, 7);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewVoiceLiveThemeWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38a9;
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final boolean isPreviewScene() {
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveEventViewModel zh() {
        return (StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.z, this, G[1]);
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final String getLiveType() {
        return C0C7G.LIZ(Jg().gl1().getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewVoiceLiveThemeWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewVoiceLiveThemeWidget.class, "eventViewModel", "getEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public PreviewVoiceLiveThemeWidget() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        this.F = (IInteractService) iServiceLJIIJ;
    }

    public final int Ah() {
        Object obj;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        PreviewAudioInteractModeViewModel value;
        PropertyOwner propertyOwner;
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.y, this, G[0]);
        if (startLiveViewModel == null || (interfaceC1702406epAl1 = startLiveViewModel.al1()) == null || (value = interfaceC1702406epAl1.getValue()) == null || (propertyOwner = value.b) == null || (obj = propertyOwner.c) == null) {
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

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0QC0 c0qc0 = this.u;
        if (c0qc0 != null && c0qc0.isShowing()) {
            C0QC0 c0qc02 = this.u;
            if (c0qc02 != null) {
                c0qc02.dismiss();
            }
            this.u = null;
        }
        Eh(2);
        Eh(5);
        Eh(1);
        Eh(100);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0Q7B themeManager;
        super.onCreate();
        BroadcastService.Companion.getClass();
        ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        IInteractService iInteractService = this.F;
        boolean z = true;
        FragmentActivity activity = null;
        if (iInteractService != null) {
            themeManager = iInteractService.getThemeManager(true);
        } else {
            themeManager = null;
        }
        Intrinsics.checkNotNull(themeManager, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.theme.IVoiceLiveThemeManager");
        this.A = (C0Q7G) themeManager;
        this.s = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.uly);
        this.f5702t = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ugs);
        if (LIVE_KTV_LIVE_THEME_CONFIG.INSTANCE.getValue().LIZ()) {
            Dh(1);
        }
        Dh(100);
        Dh(5);
        Dh(2);
        Fragment fragment = this.B;
        if (fragment != null && fragment.getActivity() != null) {
            ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class);
            Fragment fragment2 = this.B;
            if (fragment2 != null) {
                activity = fragment2.getActivity();
            }
            this.v = iLiveSDKService.createImagePicker(activity, this.B, "PreviewTheme", 9, 16, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, new InterfaceC1480980oX7() { // from class: X.0QEq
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
                public final void onPicked(String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ listener, int i) {
                    FragmentActivity activity2;
                    Intrinsics.checkNotNullParameter(listener, "listener");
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
                    PreviewVoiceLiveThemeWidget previewVoiceLiveThemeWidget = this.a;
                    C0Q7G c0q7g = previewVoiceLiveThemeWidget.A;
                    if (c0q7g != null) {
                        Fragment fragment3 = previewVoiceLiveThemeWidget.B;
                        if (fragment3 != null) {
                            activity2 = fragment3.getActivity();
                        } else {
                            activity2 = null;
                        }
                        Intrinsics.checkNotNull(str);
                        c0q7g.LJIIL(activity2, 0L, str, iThemeShowArea, i, listener);
                    }
                }
            }, this, null);
            zh().dl1().observe(this, new AObjectS153S0100000_15(this, 8));
            Lazy lazy = this.y;
            KProperty<Object>[] kPropertyArr = G;
            Disposable disposableSubscribe = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(lazy, this, kPropertyArr[0])).getRoom().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 69), 32));
            if (disposableSubscribe != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
            }
            ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.y, this, kPropertyArr[0])).al1().LIZ(new ALambdaS899S0100000_15(this, 71));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewVoiceLiveThemeWidget_activity_is_null_");
        if (this.B != null) {
            z = false;
        }
        sb.append(z);
        SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    public final void Eh(int i) {
        C0Q7G c0q7g = this.A;
        if (c0q7g != null) {
            c0q7g.LIZLLL(this.D, i);
        }
        C0Q7G c0q7g2 = this.A;
        if (c0q7g2 != null) {
            c0q7g2.LJFF(this.E, i);
        }
    }

    public final void Dh(int i) {
        if (i == 100) {
            C0Q7G c0q7g = this.A;
            if (c0q7g != null) {
                c0q7g.LJIIZILJ(i, null);
            }
        } else {
            C0Q7G c0q7g2 = this.A;
            if (c0q7g2 != null) {
                IMiddlewareVoiceLiveThemeManager$CC.requestThemeList$default(c0q7g2, i, null, 2, null);
            }
        }
        C0Q7G c0q7g3 = this.A;
        if (c0q7g3 != null) {
            c0q7g3.LIZ(i, this, this.D);
        }
        C0Q7G c0q7g4 = this.A;
        if (c0q7g4 != null) {
            c0q7g4.LJIILIIL(i, this, this.E);
        }
    }

    public final void Bh(VoiceLiveTheme voiceLiveTheme) {
        ImageLoader.LJFF(this.s, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getAvatarLarge());
        HSImageView hSImageView = this.s;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView);
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (!voiceLiveTheme.isUgcImage() && VoiceLiveTheme.isImageModelValid(voiceLiveTheme.effectAvatarTalk)) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, voiceLiveTheme.effectAvatarTalk));
        } else {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(LIVE_AUDIO_LIVE_WEBP.INSTANCE.getValue()));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        HSImageView hSImageView2 = this.f5702t;
        if (hSImageView2 != null) {
            hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        HSImageView hSImageView3 = this.f5702t;
        if (hSImageView3 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView3);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ;
        if (liveMode == null) {
            return;
        }
        if (liveMode != LiveMode.AUDIO) {
            HSImageView hSImageView = this.s;
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView);
            }
            HSImageView hSImageView2 = this.f5702t;
            if (hSImageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView2);
            }
            dc();
            HSImageView hSImageView3 = this.p;
            if (hSImageView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView3);
            }
            HSImageView hSImageView4 = this.q;
            if (hSImageView4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView4);
            }
            View view = this.C;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            VideoThemeView videoThemeView = this.r;
            if (videoThemeView != null) {
                UtilityKotlinExtentionsKt.LJIJI(videoThemeView);
                return;
            }
            return;
        }
        int iAh = Ah();
        C0Q7G c0q7g = this.A;
        if (c0q7g == null || (iVoiceLiveThemeLJIIIZ = c0q7g.LJIIIZ(iAh)) == null) {
            return;
        }
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iVoiceLiveThemeLJIIIZ);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme");
        Ch(iAh, (VoiceLiveTheme) flexOriginInstance);
    }

    public final void Ch(int i, final VoiceLiveTheme voiceLiveTheme) {
        String str;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        String str2;
        String uri;
        IImageModel animatedBg;
        IImageModel animatedBg2;
        List<String> urls;
        IThemeShowArea themeShowArea;
        Room value;
        InterfaceC1162204Zt<Room> room;
        String str3 = VoiceLiveTheme.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBackgroundPreview : ");
        sb.append(i);
        ALogger.d(str3, StringBuilderCache.release(sb));
        if (voiceLiveTheme.bgStatus == 1) {
            HSImageView hSImageView = this.w;
            if (hSImageView != null) {
                hSImageView.setActualImageResource(R.drawable.__res_0x7f085ffc);
            }
            HSImageView hSImageView2 = this.w;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
        } else {
            HSImageView hSImageView3 = this.w;
            if (hSImageView3 != null) {
                hSImageView3.setVisibility(8);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("pic_uri", voiceLiveTheme.getImageUri());
        linkedHashMap.put("template_id", String.valueOf(voiceLiveTheme.getId()));
        linkedHashMap.put("is_default", ProfileManager.VERSION);
        linkedHashMap.put("event_page", "live_take_page");
        int formatType = voiceLiveTheme.getFormatType();
        if (formatType != 1) {
            if (formatType != 2) {
                str = "";
            } else {
                str = "dynamic";
            }
        } else {
            str = "static";
        }
        linkedHashMap.put("pic_type", str);
        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(voiceLiveTheme.getId())));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 100) {
                                linkedHashMap.put("function_type", "chorus");
                                linkedHashMap.put("live_type", "voice_live");
                            }
                        } else {
                            linkedHashMap.put("function_type", "live");
                            linkedHashMap.put("live_type", "voice_live");
                        }
                    } else {
                        linkedHashMap.put("live_type", "video_live");
                        linkedHashMap.put("function_type", "ktv");
                    }
                } else {
                    linkedHashMap.put("live_type", "video_live");
                    linkedHashMap.put("function_type", "radio");
                }
            } else {
                linkedHashMap.put("function_type", "radio");
                linkedHashMap.put("live_type", "voice_live");
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (LinkMicPlayMode.isEqualOnVoice(value)) {
                    linkedHashMap.put("function_type", "party");
                }
            }
        } else {
            linkedHashMap.put("function_type", "ktv");
            linkedHashMap.put("live_type", "voice_live");
        }
        linkedHashMap.put("template_id", String.valueOf(Long.valueOf(voiceLiveTheme.getId())));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_theme_select", linkedHashMap, Room.class);
        VideoThemeView videoThemeView = this.r;
        if (videoThemeView != null) {
            videoThemeView.tryStopPlay();
        }
        VideoThemeView videoThemeView2 = this.r;
        if (videoThemeView2 != null) {
            videoThemeView2.setVisibility(8);
        }
        if (i == 1) {
            long j = voiceLiveTheme.id;
            Long value2 = LIVE_KTV_USE_FULL_SCREEN_THEME.INSTANCE.getValue();
            if (value2 != null && j == value2.longValue()) {
                View view = this.C;
                if (view != null) {
                    view.setVisibility(0);
                }
                HSImageView hSImageView4 = this.p;
                if (hSImageView4 != null) {
                    hSImageView4.setVisibility(8);
                }
                HSImageView hSImageView5 = this.q;
                if (hSImageView5 != null) {
                    hSImageView5.setVisibility(8);
                    return;
                }
                return;
            }
        }
        View view2 = this.C;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (voiceLiveTheme.isUgcImage()) {
            if (voiceLiveTheme.animatedBgInfo != null) {
                HSImageView hSImageView6 = this.p;
                if (hSImageView6 != null) {
                    hSImageView6.setVisibility(8);
                }
                HSImageView hSImageView7 = this.q;
                if (hSImageView7 != null) {
                    hSImageView7.setVisibility(8);
                }
                VideoThemeView videoThemeView3 = this.r;
                if (videoThemeView3 != null) {
                    videoThemeView3.setVisibility(0);
                }
                VideoThemeView videoThemeView4 = this.r;
                if (videoThemeView4 != null) {
                    AnimatedBgInfo animatedBgInfo = voiceLiveTheme.animatedBgInfo;
                    if (animatedBgInfo != null) {
                        themeShowArea = animatedBgInfo.getThemeShowArea();
                    } else {
                        themeShowArea = null;
                    }
                    videoThemeView4.setShowArea(themeShowArea);
                }
                String str4 = voiceLiveTheme.localPath;
                if (str4 != null) {
                    VideoThemeView videoThemeView5 = this.r;
                    if (videoThemeView5 != null) {
                        IVideoThemeView.DefaultImpls.startPlay$default(videoThemeView5, str4, "", null, 4, null);
                    }
                } else {
                    VideoThemeView videoThemeView6 = this.r;
                    if (videoThemeView6 != null) {
                        AnimatedBgInfo animatedBgInfo2 = voiceLiveTheme.animatedBgInfo;
                        if (animatedBgInfo2 != null && (animatedBg2 = animatedBgInfo2.getAnimatedBg()) != null && (urls = animatedBg2.getUrls()) != null) {
                            str2 = urls.get(0);
                        } else {
                            str2 = null;
                        }
                        AnimatedBgInfo animatedBgInfo3 = voiceLiveTheme.animatedBgInfo;
                        if (animatedBgInfo3 != null && (animatedBg = animatedBgInfo3.getAnimatedBg()) != null) {
                            uri = animatedBg.getUri();
                        } else {
                            uri = null;
                        }
                        IVideoThemeView.DefaultImpls.startPlay$default(videoThemeView6, str2, uri, null, 4, null);
                    }
                }
            } else {
                IImageModel iImageModel = voiceLiveTheme.staticBackground;
                if (iImageModel != null) {
                    ImageLoader.bindImage(this.p, iImageModel, R.drawable.__res_0x7f0860ae);
                } else {
                    ImageLoader.LJIJJLI(this.p, voiceLiveTheme.localPath);
                }
                if (LIVE_RADIO_DARK_MASK_OPT.INSTANCE.getValue().booleanValue()) {
                    RadioDarkMaskView radioDarkMaskView = this.x;
                    if (radioDarkMaskView != null) {
                        UtilityKotlinExtentionsKt.LJIL(radioDarkMaskView);
                    }
                } else {
                    HSImageView hSImageView8 = this.p;
                    if (hSImageView8 != null && (hierarchy2 = hSImageView8.getHierarchy()) != null) {
                        hierarchy2.setOverlayImage(new ColorDrawable(Integer.MIN_VALUE));
                    }
                }
                HSImageView hSImageView9 = this.p;
                if (hSImageView9 != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView9);
                }
            }
            HSImageView hSImageView10 = this.q;
            if (hSImageView10 != null) {
                hSImageView10.setController(null);
            }
            HSImageView hSImageView11 = this.q;
            if (hSImageView11 != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView11);
                return;
            }
            return;
        }
        HSImageView hSImageView12 = this.p;
        if (hSImageView12 != null && (hierarchy = hSImageView12.getHierarchy()) != null) {
            hierarchy.setOverlayImage(null);
        }
        RadioDarkMaskView radioDarkMaskView2 = this.x;
        if (radioDarkMaskView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(radioDarkMaskView2);
        }
        HSImageView hSImageView13 = this.p;
        if (hSImageView13 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView13);
        }
        if (LiveAudioBgConfig.useStaticBackground(true)) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, voiceLiveTheme.singleStaticBackground));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QEV
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str5, Throwable th) throws JSONException {
                    C671380QEz.LIZJ(voiceLiveTheme, false, System.currentTimeMillis() - jCurrentTimeMillis, th);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String id, Object obj, Animatable animatable) throws JSONException {
                    Intrinsics.checkNotNullParameter(id, "id");
                    C671380QEz.LIZJ(voiceLiveTheme, true, System.currentTimeMillis() - jCurrentTimeMillis, null);
                }
            });
            HSImageView hSImageView14 = this.p;
            if (hSImageView14 != null) {
                hSImageView14.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                return;
            }
            return;
        }
        ImageLoader.bindImage(this.p, voiceLiveTheme.staticBackground, R.drawable.__res_0x7f0860ae);
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, voiceLiveTheme.animatedBackground));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QEW
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str5, Throwable th) throws JSONException {
                C671380QEz.LIZIZ(voiceLiveTheme, false, System.currentTimeMillis() - jCurrentTimeMillis2, th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) throws JSONException {
                Intrinsics.checkNotNullParameter(id, "id");
                C671380QEz.LIZIZ(voiceLiveTheme, true, System.currentTimeMillis() - jCurrentTimeMillis2, null);
            }
        });
        HSImageView hSImageView15 = this.q;
        if (hSImageView15 != null) {
            hSImageView15.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
        HSImageView hSImageView16 = this.q;
        if (hSImageView16 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView16);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (Intrinsics.areEqual(LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            C0Q7I c0q7i = this.v;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LJIILJJIL(i, i2, intent);
                return;
            }
            return;
        }
        C0Q7I c0q7i2 = this.v;
        if (c0q7i2 == null) {
            return;
        }
        ((C1480900oWz) c0q7i2).LJIILIIL(i, i2, intent);
    }
}
