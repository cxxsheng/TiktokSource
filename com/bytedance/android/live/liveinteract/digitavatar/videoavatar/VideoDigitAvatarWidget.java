package com.bytedance.android.live.liveinteract.digitavatar.videoavatar;

import X.C0C07;
import X.C0C3Q;
import X.C0C7H;
import X.C0C8M;
import X.C0CB7;
import X.C0CBI;
import X.C0CF0;
import X.C0CKT;
import X.C0Q6W;
import X.C289910BHu;
import X.C309360Bxj;
import X.C310650Bzo;
import X.C311320C2d;
import X.C311340C2f;
import X.C314780CFl;
import X.C314790CFm;
import X.C314820CFp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC314330CDs;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarWidget;
import com.bytedance.android.live.liveinteract.voicechat.api.KtvDigitAvatarApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAvatarAuditContent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class VideoDigitAvatarWidget extends MiddlewareRoomWidget implements OnMessageListener {
    public Disposable b;
    public Disposable c;
    public Disposable d;
    public C314780CFl e;
    public DigitAvatarMsgController f;
    public DigitAvatarEmojiController g;
    public InterfaceC314330CDs i;
    public boolean j;
    public final CompositeDisposable a = new CompositeDisposable();
    public final C314820CFp h = new C314820CFp();
    public final C314790CFm k = new InterfaceC1698806eF() { // from class: X.0CFm
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            String str;
            AvatarGender avatarGenderLIZJ;
            InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
            C311340C2f value;
            InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl12;
            C311340C2f value2;
            boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
            VideoDigitAvatarWidget videoDigitAvatarWidget = this.a;
            if (videoDigitAvatarWidget.j != zLJIIL) {
                videoDigitAvatarWidget.j = zLJIIL;
                if (zLJIIL) {
                    str = "我上麦位了";
                } else {
                    str = "我下麦位了";
                }
                ALogger.i("KtvDigitAvatar", str);
                if (zLJIIL) {
                    ALogger.i("KtvDigitAvatar", "start pre download digit avatar stickers");
                    C314820CFp c314820CFp = videoDigitAvatarWidget.h;
                    c314820CFp.getClass();
                    ALogger.i("KtvDigitAvatar", "fire preDownloadDigitAvatarStickers()");
                    if (C314990CGg.LIZIZ == null) {
                        ALogger.i("KtvDigitAvatar", "开始预下载recognition识别道具。stick");
                        c314820CFp.LIZIZ = System.currentTimeMillis();
                        C314990CGg.LIZ(c314820CFp.LIZJ);
                    } else {
                        ALogger.i("KtvDigitAvatar", "recognition识别道具已经下载好了，不需要预下载");
                    }
                    int gender = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getGender();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("当前用户性别(1: 男， 2： 女)：gender = ");
                    sb.append(gender);
                    sb.append(' ');
                    ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ == null || (interfaceC1162204ZtCl12 = c311320C2dLIZ.cl1()) == null || (value2 = interfaceC1162204ZtCl12.getValue()) == null || (avatarGenderLIZJ = value2.LIZIZ) == null) {
                        avatarGenderLIZJ = C311350C2g.LIZJ();
                    }
                    c314820CFp.LIZ(avatarGenderLIZJ);
                    for (AvatarGender avatarGender : AvatarGender.values()) {
                        if (avatarGender != avatarGenderLIZJ) {
                            c314820CFp.LIZ(avatarGender);
                        }
                    }
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null && (interfaceC1162204ZtCl1 = c311320C2dLIZ2.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && (value.LJ || value.LIZ || !value.LIZIZ())) {
                        ALogger.i("KtvDigitAvatar", "getAvatarAuditResult：用户已经审核过了，或者没有设置自定义形象，so不用真正发请求");
                    } else {
                        ALogger.i("KtvDigitAvatar", "fire getAvatarAuditResult(), 开始从server请求avatar审核结果");
                        Observable<C12M5<C0A8Y>> avatarAuditResult = ((KtvDigitAvatarApi) LiveClient.get().getService(KtvDigitAvatarApi.class)).getAvatarAuditResult();
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        videoDigitAvatarWidget.a.add(avatarAuditResult.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(videoDigitAvatarWidget, 100), 50), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(44), 50)));
                    }
                    C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ3 != null) {
                        c311320C2dLIZ3.al1();
                        return;
                    }
                    return;
                }
            } else if (zLJIIL) {
                return;
            }
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ4 = C310650Bzo.LIZ();
            if (c311320C2dLIZ4 != null) {
                c311320C2dLIZ4.ml1(false);
            }
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.d;
        if (disposable != null) {
            this.a.remove(disposable);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        VideoShowMode videoShowModeBl1;
        super.onResume();
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null) {
            videoShowModeBl1 = c311320C2dLIZ.bl1();
        } else {
            videoShowModeBl1 = null;
        }
        Lg(videoShowModeBl1);
    }

    public final IMiddlewareLiveComposerManager Ig() {
        InterfaceC1591810rPs interfaceC1591810rPsLJIILIIL = C309360Bxj.LJIILIIL(getRoomContext());
        if (interfaceC1591810rPsLJIILIIL != null && Intrinsics.areEqual(interfaceC1591810rPsLJIILIIL.isAnchor(), Boolean.TRUE)) {
            return ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(LiveEffectContextFactoryType.DEFAULT).getComposerManager();
        }
        return ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(LiveEffectContextFactoryType.LINK).getComposerManager();
    }

    public final void Jg() {
        VideoShowMode videoShowModeBl1;
        VideoShowMode videoShowModeEl1;
        C0CBI c0cbiLLZ;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        VideoShowMode videoShowModeEl12 = null;
        if (c311320C2dLIZ != null) {
            videoShowModeBl1 = c311320C2dLIZ.bl1();
        } else {
            videoShowModeBl1 = null;
        }
        if (videoShowModeBl1 == VideoShowMode.DIGIT_AVATAR) {
            C0C3Q.Q3.getClass();
            C0C3Q c0c3qLIZ = C0C8M.LIZ();
            if (c0c3qLIZ == null || (c0cbiLLZ = c0c3qLIZ.LLZ()) == null || !Intrinsics.areEqual(c0cbiLLZ.LJIILLIIL(), Boolean.TRUE)) {
                C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                if (c311320C2dLIZ2 != null) {
                    videoShowModeEl1 = c311320C2dLIZ2.el1();
                } else {
                    videoShowModeEl1 = null;
                }
                if (videoShowModeEl1 != VideoShowMode.VIDEO) {
                    if (Intrinsics.areEqual(C0CF0.LIZ.getValue(), Boolean.TRUE)) {
                        C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                        if (c311320C2dLIZ3 != null) {
                            videoShowModeEl12 = c311320C2dLIZ3.el1();
                        }
                        if (videoShowModeEl12 != VideoShowMode.AUDIO) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            InterfaceC314330CDs interfaceC314330CDs = this.i;
            if (interfaceC314330CDs != null) {
                interfaceC314330CDs.d6();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        VideoShowMode videoShowModeBl1;
        super.onDestroy();
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (videoShowModeBl1 = c311320C2dLIZ.bl1()) != null) {
            PluginProperty<Integer> pluginProperty = C0C07.LLIILZL;
            Integer numValueOf = Integer.valueOf(videoShowModeBl1.getType());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
        }
        this.dataCenter.lambda$put$1("data_self_is_camera_on", Boolean.FALSE);
        C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
        if (c311320C2dLIZ2 != null) {
            c311320C2dLIZ2.kl1();
        }
        DigitAvatarMsgController digitAvatarMsgController = this.f;
        DigitAvatarEmojiController digitAvatarEmojiController = null;
        if (digitAvatarMsgController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarMsgController");
            digitAvatarMsgController = null;
        }
        digitAvatarMsgController.c = null;
        this.h.LIZ = null;
        this.a.clear();
        DigitAvatarMsgController digitAvatarMsgController2 = this.f;
        if (digitAvatarMsgController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarMsgController");
            digitAvatarMsgController2 = null;
        }
        digitAvatarMsgController2.getClass();
        MessageCenter.removeListener(digitAvatarMsgController2);
        QmiHandler.removeCallbacksAndMessages2(digitAvatarMsgController2.b, null);
        C314780CFl c314780CFl = this.e;
        if (c314780CFl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showModeProcessor");
            c314780CFl = null;
        }
        if (!c314780CFl.LIZ) {
            C0C7H.LJIIJ().LJIIIZ(c314780CFl.LJIILJJIL);
        }
        VideoDigitAvatarBgController videoDigitAvatarBgController = c314780CFl.LJIIIZ;
        DownloadTask downloadTask = videoDigitAvatarBgController.LIZLLL;
        if (downloadTask != null) {
            downloadTask.subThreadListener(null);
        }
        videoDigitAvatarBgController.LIZJ = false;
        videoDigitAvatarBgController.LJ = null;
        videoDigitAvatarBgController.LJFF.clear();
        c314780CFl.LJIIJ.LIZJ.clear();
        c314780CFl.LJFF.clear();
        c314780CFl.LIZ();
        DigitAvatarEmojiController digitAvatarEmojiController2 = this.g;
        if (digitAvatarEmojiController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarEmojiController");
        } else {
            digitAvatarEmojiController = digitAvatarEmojiController2;
        }
        digitAvatarEmojiController.getClass();
        C0C7H.LJIIJ().LJIIIZ(this.k);
        Ig().removeCurrentPanelSticker("livedigitavatar", "VideoDigitAvatarWidget_onDestroy");
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x02bd  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarWidget.onCreate():void");
    }

    public final void Lg(VideoShowMode videoShowMode) {
        if (C0Q6W.LJJII()) {
            if (videoShowMode == VideoShowMode.DIGIT_AVATAR) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && c311320C2dLIZ.dl1()) {
                    Disposable disposable = this.d;
                    if (disposable != null) {
                        this.a.remove(disposable);
                    }
                    Disposable disposableSubscribe = Observable.timer(((Number) C0Q6W.LLZILL.getValue(null, C0Q6W.LIZ[221])).longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(47), 50), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(48), 50));
                    this.d = disposableSubscribe;
                    if (disposableSubscribe != null) {
                        this.a.add(disposableSubscribe);
                        return;
                    }
                    return;
                }
            }
            Disposable disposable2 = this.d;
            if (disposable2 == null) {
                return;
            }
            this.a.remove(disposable2);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            if (iLinkerMessageBridge.getMType() == 20) {
                LinkerAvatarAuditContent avatarAuditContent = iLinkerMessageBridge.getAvatarAuditContent();
                if (avatarAuditContent != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("收到server审核结果消息。auditId=");
                    sb.append(avatarAuditContent.getAuditId());
                    sb.append(", result=");
                    sb.append(avatarAuditContent.getAuditResult());
                    sb.append(", reason=");
                    sb.append(avatarAuditContent.getReason());
                    sb.append('}');
                    ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
                    if (avatarAuditContent.getAuditResult() == 2) {
                        ToastUtil.centerToast(R.string.__res_0x7f119d74);
                    }
                    Kg(avatarAuditContent.getAuditId(), avatarAuditContent.getAuditResult(), avatarAuditContent.getReason());
                    return;
                }
                ALogger.w("KtvDigitAvatar", "收到server审核结果消息,但是avatarAuditContent=null");
            }
        }
    }

    public final void Kg(long j, long j2, String str) {
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        C311340C2f value;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl12;
        C311340C2f value2;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl13;
        C311340C2f value3;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl14;
        C311340C2f value4;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl15;
        C311340C2f value5;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl16;
        C311340C2f value6;
        String str2;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl17;
        C311340C2f value7;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl18;
        C311340C2f value8;
        C310650Bzo c310650Bzo = C311320C2d.q;
        c310650Bzo.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1162204ZtCl1 = c311320C2dLIZ.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && value.LIZIZ() && !value.LJ) {
            long j3 = value.LJFF;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("audit_id", Long.valueOf(j));
            linkedHashMap.put("local_audit_id", Long.valueOf(j3));
            linkedHashMap.put("audit_result", Long.valueOf(j2));
            linkedHashMap.put("error_msg", String.valueOf(str));
            C0CB7.LJLJJL("digit_avatar_on_audit_result", linkedHashMap);
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            long j4 = value.LJFF;
            talkRoomBusinessFullLinkMonitor.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("audit_id", j);
            jSONObject.put("local_audit_id", j4);
            jSONObject.put("audit_result", j2);
            jSONObject.put("error_msg", String.valueOf(str));
            C0CKT.LJIJJ(LinkMonitorData.AvatarOnAuditResultMonitorData, jSONObject, 0, null, false, 28);
            C314780CFl c314780CFl = null;
            if (j == value.LJFF) {
                if (j2 == 1) {
                    ToastUtil.centerToast(R.string.__res_0x7f11953f);
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null && (interfaceC1162204ZtCl18 = c311320C2dLIZ2.cl1()) != null && (value8 = interfaceC1162204ZtCl18.getValue()) != null) {
                        value8.LIZJ = true;
                    }
                    C311320C2d c311320C2dLIZ3 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ3 != null && (interfaceC1162204ZtCl17 = c311320C2dLIZ3.cl1()) != null && (value7 = interfaceC1162204ZtCl17.getValue()) != null) {
                        value7.LJ = true;
                    }
                    C314780CFl c314780CFl2 = this.e;
                    if (c314780CFl2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showModeProcessor");
                    } else {
                        c314780CFl = c314780CFl2;
                    }
                    if (c314780CFl.LIZJ && c314780CFl.LIZIZ == VideoShowMode.DIGIT_AVATAR) {
                        c310650Bzo.getClass();
                        C311320C2d c311320C2dLIZ4 = C310650Bzo.LIZ();
                        if (c311320C2dLIZ4 != null && (interfaceC1162204ZtCl16 = c311320C2dLIZ4.cl1()) != null && (value6 = interfaceC1162204ZtCl16.getValue()) != null && (str2 = value6.LIZLLL) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("收到avatar审核通过的消息，而我正在用avatar展示，so 向道具发消息更新形象使用审核过后的形象，avatarData=");
                            sb.append(str2);
                            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
                            c314780CFl.LIZLLL.LJ(str2);
                        }
                    }
                    C311320C2d c311320C2dLIZ5 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ5 != null) {
                        c311320C2dLIZ5.kl1();
                        return;
                    }
                    return;
                }
                if (j2 != 2) {
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11953e);
                C311320C2d c311320C2dLIZ6 = C310650Bzo.LIZ();
                if (c311320C2dLIZ6 != null && (interfaceC1162204ZtCl15 = c311320C2dLIZ6.cl1()) != null && (value5 = interfaceC1162204ZtCl15.getValue()) != null) {
                    value5.LIZJ = false;
                }
                C311320C2d c311320C2dLIZ7 = C310650Bzo.LIZ();
                if (c311320C2dLIZ7 != null && (interfaceC1162204ZtCl14 = c311320C2dLIZ7.cl1()) != null && (value4 = interfaceC1162204ZtCl14.getValue()) != null) {
                    value4.LJ = true;
                }
                C314780CFl c314780CFl3 = this.e;
                if (c314780CFl3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showModeProcessor");
                } else {
                    c314780CFl = c314780CFl3;
                }
                c314780CFl.getClass();
                C311320C2d c311320C2dLIZ8 = C310650Bzo.LIZ();
                if (c311320C2dLIZ8 == null) {
                    return;
                }
                c311320C2dLIZ8.kl1();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("收到的审核auditID(");
            sb2.append(j);
            sb2.append(")和本地avatar保存的id(");
            sb2.append(value.LJFF);
            sb2.append(")不一致");
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb2));
            if (value.LIZ || value.LJ) {
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11953e);
            C311320C2d c311320C2dLIZ9 = C310650Bzo.LIZ();
            if (c311320C2dLIZ9 != null && (interfaceC1162204ZtCl13 = c311320C2dLIZ9.cl1()) != null && (value3 = interfaceC1162204ZtCl13.getValue()) != null) {
                value3.LIZJ = false;
            }
            C311320C2d c311320C2dLIZ10 = C310650Bzo.LIZ();
            if (c311320C2dLIZ10 != null && (interfaceC1162204ZtCl12 = c311320C2dLIZ10.cl1()) != null && (value2 = interfaceC1162204ZtCl12.getValue()) != null) {
                value2.LJ = true;
            }
            C314780CFl c314780CFl4 = this.e;
            if (c314780CFl4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showModeProcessor");
            } else {
                c314780CFl = c314780CFl4;
            }
            c314780CFl.getClass();
            C311320C2d c311320C2dLIZ11 = C310650Bzo.LIZ();
            if (c311320C2dLIZ11 == null) {
                return;
            }
            c311320C2dLIZ11.kl1();
        }
    }
}
