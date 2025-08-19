package com.bytedance.android.live.liveinteract.voicechat.toolbar;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C078Z;
import X.C0C3E;
import X.C0C63;
import X.C0C64;
import X.C0C65;
import X.C0C66;
import X.C0C6B;
import X.C0C7H;
import X.C0Q6W;
import X.C0XNL;
import X.C1430690nE0;
import X.C1485170ods;
import X.C1646706Qc;
import X.C1673506aA;
import X.C1815506x4;
import X.C1888507Lc;
import X.C286760B5r;
import X.C292570BSa;
import X.C293050BTw;
import X.C309360Bxj;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.FirstDiscountAnim;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class ToolbarAudioInteractBehavior implements C078W, InterfaceC1698806eF<KVData> {
    public DataCenter a;
    public TextView b;
    public View c;
    public LottieAnimationView d;
    public HSImageView e;
    public ImageView f;
    public HSImageView g;
    public boolean h;
    public C1646706Qc j;
    public boolean k;
    public boolean l;
    public LinkFollowGuideDialog n;
    public String o;
    public Context p;
    public IRoom r;
    public final C0C6B i = new InterfaceC1698806eF() { // from class: X.0C6B
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            this.a.LJII((Integer) obj);
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public FirstDiscountAnim f5975m = new FirstDiscountAnim();
    public final CompositeDisposable q = new CompositeDisposable();
    public final String s = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/fast_match.webp";

    /* renamed from: t, reason: collision with root package name */
    public final String f5976t = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/fast_json_lottie.json";

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final boolean LIZIZ() {
        C286760B5r multiLinkPerfAbilityManager;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) == null) {
            return true;
        }
        return multiLinkPerfAbilityManager.LIZ("multilink_toolbar_degrade");
    }

    public final void LJI() {
        if (C0Q6W.LJLL().LIZ()) {
            LottieAnimationView lottieAnimationView = this.d;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.e;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C0Q6W.LJLL().LIZJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(LIZIZ());
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView2 = this.e;
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setBackgroundResource(0);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.e;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.d;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        C1485170ods.LIZ(C0Q6W.LIZIZ().interactIcCallingId, this.d, null);
        LottieAnimationView lottieAnimationView3 = this.d;
        if (lottieAnimationView3 == null) {
            return;
        }
        lottieAnimationView3.setBackgroundResource(R.drawable.__res_0x7f086565);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarAudioInteractBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZLLL(int i) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickToolbarAudience, multiInternalService is null: ");
        if (C292570BSa.LIZ() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("ToolbarAudioInteractBehavior", StringBuilderCache.release(sb));
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.gh(i);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        int i;
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof C078Z) {
            LJFF(((C078Z) command).LIZ);
            return;
        }
        if (!(command instanceof C1815506x4)) {
            return;
        }
        this.k = ((C1815506x4) command).LIZ;
        if (this.l) {
            i = 0;
        } else {
            i = 8;
        }
        LJFF(i);
    }

    @Override // X.InterfaceC1698806eF
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onChanged(KVData kVData) {
        String key;
        Boolean bool;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_audio_talk_dot_with_number_show")) {
            String str = (String) kVData.getData();
            if (str != null) {
                if (TextUtils.isEmpty(str)) {
                    TextView textView = this.b;
                    if (textView != null) {
                        textView.setVisibility(8);
                        return;
                    }
                    return;
                }
                TextView textView2 = this.b;
                if (textView2 != null) {
                    textView2.setText(str);
                }
                TextView textView3 = this.b;
                if (textView3 == null) {
                    return;
                }
                textView3.setVisibility(0);
                return;
            }
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key2, "data_self_is_silenced") || (bool = (Boolean) kVData.getData()) == null) {
            return;
        }
        if (!bool.booleanValue()) {
            if (!C0C7H.LJIIJ().LJIIL()) {
                return;
            }
            LJI();
            return;
        }
        LJ(R.drawable.__res_0x7f0868bb);
    }

    public final void LJ(int i) {
        if (C0Q6W.LJLL().LIZ()) {
            LottieAnimationView lottieAnimationView = this.d;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.e;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setBackgroundResource(0);
            }
            HSImageView hSImageView2 = this.e;
            if (hSImageView2 != null) {
                hSImageView2.setActualImageResource(i);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.e;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.d;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView3 = this.d;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.clearAnimation();
        }
        LottieAnimationView lottieAnimationView4 = this.d;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setBackgroundResource(0);
        }
        LottieAnimationView lottieAnimationView5 = this.d;
        if (lottieAnimationView5 == null) {
            return;
        }
        lottieAnimationView5.setImageResource(i);
    }

    public final void LJFF(int i) {
        boolean z;
        if (ToolbarDynamicConfig.INSTANCE.isLinkmicOpenV2()) {
            ALogger.i("NewToolbarLog", "audio link mic stop view change by self.");
            return;
        }
        boolean z2 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if (!this.k) {
            if (this.j != null) {
                C1673506aA.LIZJ().LJFF(this.j, ToolbarButton.INTERACTION_MORE);
                this.j = null;
            }
            View view = this.c;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(view, this.l);
            }
        } else {
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (this.l) {
                if (this.j == null) {
                    this.j = new C1646706Qc(this);
                    C1673506aA.LIZJ().LIZJ(this.j, ToolbarButton.INTERACTION_MORE);
                }
            } else if (this.j != null) {
                C1673506aA.LIZJ().LJFF(this.j, ToolbarButton.INTERACTION_MORE);
                this.j = null;
            }
        }
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            if (!this.l || !this.k) {
                z2 = false;
            }
            dataCenter.lambda$put$1("data_has_interact_more", Boolean.valueOf(z2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.Integer r9) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.toolbar.ToolbarAudioInteractBehavior.LJII(java.lang.Integer):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior, View v) {
        toolbarAudioInteractBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        T t2 = C0C7H.LJIIJ().LIZIZ;
        Intrinsics.checkNotNullExpressionValue(t2, "getData(...)");
        toolbarAudioInteractBehavior.LIZLLL(((Number) t2).intValue());
        RxBus.LIZJ().LIZ(new C293050BTw());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarAudioInteractBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.to.ToolbarAudioInteractBehavior", "com_bytedance_android_live_liveinteract_voicechat_toolbar_ToolbarAudioInteractBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Long lValueOf;
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioBehavior#onUnload, roomId = ");
        IRoom iRoom = this.r;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.e("dzy-toolbar", StringBuilderCache.release(sb));
        C0C7H.LJIIJ().LJIIIZ(this.i);
        String str = this.o;
        if (str != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LIZLLL("multilink_toolbar_degrade", str);
        }
        this.o = null;
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(new C0C66(this));
        }
        this.a = null;
        this.p = null;
        this.r = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.j = null;
        this.k = false;
        this.l = false;
        this.f5975m.LIZ();
        this.f5975m = new FirstDiscountAnim();
        this.q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        TextView textView;
        LottieAnimationView lottieAnimationView;
        HSImageView hSImageView;
        ImageView imageView;
        HSImageView hSImageView2;
        String anchorId;
        String string;
        C286760B5r multiLinkPerfAbilityManager;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c = view;
        this.p = view.getContext();
        View view2 = this.c;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        }
        Long lValueOf = null;
        IRoom iRoom = (IRoom) dataCenter.get("data_enter_room", (String) null);
        this.r = iRoom;
        if (iRoom == null) {
            this.r = (IRoom) dataCenter.get("data_room", (String) null);
        }
        View view3 = this.c;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.sgb);
        } else {
            textView = null;
        }
        this.b = textView;
        View view4 = this.c;
        if (view4 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.image);
        } else {
            lottieAnimationView = null;
        }
        this.d = lottieAnimationView;
        View view5 = this.c;
        if (view5 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4_l_res_0x7f0aca72);
        } else {
            hSImageView = null;
        }
        this.e = hSImageView;
        View view6 = this.c;
        if (view6 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4_i_res_0x7f0aca6f);
        } else {
            imageView = null;
        }
        this.f = imageView;
        View view7 = this.c;
        if (view7 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4_k_res_0x7f0aca71);
        } else {
            hSImageView2 = null;
        }
        this.g = hSImageView2;
        LJII((Integer) C0C7H.LJIIJ().LIZIZ);
        this.h = DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isAnchor();
        this.a = dataCenter;
        dataCenter.observeForever("data_audio_talk_dot_with_number_show", new C0C63(this));
        dataCenter.observe("cmd_finish_voice_talk_room_result", new C0C64(this));
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_self_is_silenced", new C0C65(this));
        }
        C0C7H.LJIIJ().LJI(this.i);
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 436), 209));
        if (disposableSubscribe2 != null) {
            this.q.add(disposableSubscribe2);
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0C6A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
            }
        });
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 437), 209))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.q);
        }
        String strLIZJ = this.o;
        if (strLIZJ == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) != null) {
                strLIZJ = multiLinkPerfAbilityManager.LIZJ("multilink_toolbar_degrade", new ALambdaS890S0100000_6(this, 438));
            } else {
                strLIZJ = null;
            }
        }
        this.o = strLIZJ;
        FirstDiscountAnim firstDiscountAnim = this.f5975m;
        HSImageView hSImageView3 = this.g;
        boolean z = this.h;
        IRoom iRoom2 = this.r;
        if (iRoom2 == null || (anchorId = iRoom2.getAnchorId()) == null) {
            anchorId = null;
        }
        IRoom iRoom3 = this.r;
        if (iRoom3 != null) {
            string = Long.valueOf(iRoom3.getRoomId()).toString();
        } else {
            string = null;
        }
        firstDiscountAnim.LIZIZ(hSImageView3, z, anchorId, string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioBehavior#onLoad, roomId = ");
        IRoom iRoom4 = this.r;
        if (iRoom4 != null) {
            lValueOf = Long.valueOf(iRoom4.getId());
        }
        sb.append(lValueOf);
        ALogger.e("dzy-toolbar", StringBuilderCache.release(sb));
    }
}
