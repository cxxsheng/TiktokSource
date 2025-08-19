package X;

import Y.AObjectS153S0100000_15;
import Y.ARunnableS342S0100000_3;
import Y.ARunnableS344S0100000_6;
import android.content.Intent;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.liveinteract.radio.RadioDarkMaskView;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.BusinessDegradeStrategyConfig;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.radio.AudioLiveThemeReporter;
import com.bytedance.android.livesdk.radio.VideoThemeView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Q7A, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q7A extends LiveRecyclableWidget implements InterfaceC1574005zD, C0QAW, C0C47, C0Q7N, View.OnClickListener, InterfaceC21043117Gg, OnMessageListener, InterfaceC1573705zA {
    public static final String V = C0Q7A.class.getSimpleName();
    public C0Q71 A;
    public C0B62 B;
    public View C;
    public C666800Pyt D;
    public LiveThemeController E;
    public IVoiceLiveTheme F;
    public int G;
    public C2269111Dkw K;
    public IMessageManager M;
    public Disposable P;
    public IRoom b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public C0QAU g;
    public C0Q7I h;
    public ClipImageView i;
    public ClipImageView j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public RadioDarkMaskView f2005m;
    public boolean n;
    public VideoThemeView o;
    public HSImageView p;
    public ImageView q;
    public HSImageView r;
    public ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public View f2006t;
    public RadioTextBoardView v;
    public IRoomTextBgMessage w;
    public C0QC0 x;
    public C0Q7G y;
    public C670590QBy z;
    public int a = -1;
    public boolean u = true;
    public final CompositeDisposable H = new CompositeDisposable();
    public final BusinessDegradeStrategy I = new BusinessDegradeStrategy(new BusinessDegradeStrategyConfig.DegradeStrategyConfig("background", 1, 1));

    /* renamed from: J, reason: collision with root package name */
    public final SparseArray<Boolean> f2003J = new SparseArray<>();
    public boolean L = false;
    public final LiveSeiHelper N = new LiveSeiHelper(this, this);

    /* renamed from: O, reason: collision with root package name */
    public boolean f2004O = false;
    public C0Q97 Q = null;
    public boolean R = false;
    public final C0CA9 S = new InterfaceC2269091Dku() { // from class: X.0CA9
        public static void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs, boolean z, String str) {
            if (HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
                interfaceC639450Ovs.LJZL(z, str);
                return;
            }
            Object[] objArr = {Boolean.valueOf(z), str};
            if (HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                interfaceC639450Ovs.LJZL(z, str);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
            extraInfo.setHashTokenValue(-681613816);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            interfaceC639450Ovs.LJZL(z, str);
        }

        @Override // X.InterfaceC2269091Dku
        public final void LIZIZ(boolean z) {
        }

        @Override // X.InterfaceC2269091Dku
        public final void LIZ(boolean z) {
            if (z) {
                if (C309360Bxj.LJIIJ() != null && C309360Bxj.LJIIJ().getLiveStream() != null && C309360Bxj.LJIIJ().getLiveStream().getValue() != null) {
                    LIZJ(C309360Bxj.LJIIJ().getLiveStream().getValue(), true, "radio background pause");
                    return;
                }
                return;
            }
            if (C309360Bxj.LJIIJ() == null || C309360Bxj.LJIIJ().getLiveStream() == null || C309360Bxj.LJIIJ().getLiveStream().getValue() == null) {
                return;
            }
            LIZJ(C309360Bxj.LJIIJ().getLiveStream().getValue(), false, "radio background resume");
        }
    };
    public final AObjectS153S0100000_15 T = new AObjectS153S0100000_15(this, 40);
    public boolean U = false;

    @Override // X.InterfaceC21043117Gg
    public final void F4(String str) {
    }

    @Override // X.InterfaceC21043117Gg
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
    }

    @Override // X.InterfaceC909140Zen
    public final boolean Pd(int i, int i2) {
        return false;
    }

    @Override // X.InterfaceC21043117Gg
    public final void db(String str) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4289;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a256";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onGuestTalkStateUpdated(IBaseUser iBaseUser, boolean z) {
    }

    @Override // X.InterfaceC909140Zen
    public final void onSeiUpdated(SeiAppData seiAppData) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onSilenceStateChanged(String str, boolean z) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onTalkStateUpdated(String str, boolean z) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
    public final void onWaitingListChanged(List<ILinkPlayerInfoBridge> list) {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC21043117Gg
    public final /* synthetic */ void s7(String str) {
    }

    @Override // X.InterfaceC1574005zD, X.InterfaceC1573705zA
    public final boolean Jf() {
        return this.e;
    }

    @Override // X.InterfaceC1574005zD, X.InterfaceC1573705zA
    public final View LJJIJIIJIL() {
        return this.C;
    }

    @Override // X.InterfaceC1574005zD, X.InterfaceC1573705zA
    public final View LLILL() {
        return this.k;
    }

    @Override // X.InterfaceC1574005zD, X.InterfaceC1573705zA
    public final C0Q71 fi() {
        return this.A;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.lifecycleRegistry;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final String getNitaTag() {
        return VerticalNitaInflate.Tag.MultiLinkRadioWidgetView.name();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.v.f = -1;
    }

    public final boolean wh() {
        IRoom iRoom = this.b;
        if (iRoom == null) {
            return false;
        }
        return TextUtils.equals(iRoom.getLivePlatformSource(), "activity_auto_create");
    }

    public static int th() {
        if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LJJ() != null && C309360Bxj.LJFF().LJJ().getValue() != null) {
            return C309360Bxj.LJFF().LJJ().getValue().LJJIII().LIZ;
        }
        return 0;
    }

    public final void Jg() {
        Object obj = this.dataCenter.get("data_show_player");
        int iIntValue = ((Integer) this.dataCenter.get("feed_live_enter_ui_layout", (String) 0)).intValue();
        if ((obj instanceof Boolean) && iIntValue == 28) {
            Ig(((Boolean) obj).booleanValue());
        }
    }

    @Override // X.C0QAW
    public final void onLiveEnd() {
        if (!this.c) {
            IVoiceLiveTheme iVoiceLiveTheme = this.F;
            if (iVoiceLiveTheme != null) {
                iVoiceLiveTheme.setChangeByAnchor(true);
            }
            AudioLiveThemeReporter.Companion.getClass();
            Lazy<AudioLiveThemeReporter> lazy = AudioLiveThemeReporter.reporter$delegate;
            lazy.getValue().isAnchor = false;
            lazy.getValue().onThemeEnd(this.F);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        C0Q4F.LJ("RadioWidget", "call onStart");
        super.onStart();
        if (C0Q6W.LJFF() && (getContext() instanceof FragmentActivity) && !this.L) {
            if (this.K == null) {
                this.K = new C2269111Dkw();
                this.K.LJIIIZ(this.S);
            }
            this.K.LJIIIIZZ((FragmentActivity) getContext());
            this.L = true;
        }
        C312620C7d.LJ(1);
    }

    public final boolean vh() {
        if (this.b.getLinkerDetail() == null) {
            return false;
        }
        List<Long> featureList = this.b.getLinkerDetail().getFeatureList();
        if ((featureList == null || featureList.isEmpty() || !featureList.contains(1L)) && (this.b.getLinkerDetail() == null || this.b.getLinkerDetail().getUiLayout() != 28)) {
            return false;
        }
        return true;
    }

    public final boolean xh() {
        IRoom iRoom = this.b;
        if (iRoom != null && iRoom.isLiveTypeAudio() && this.b.getLinkMap() != null && this.b.getLinkMap().containsKey(String.valueOf(9)) && this.b.getLinkerDetail() != null && this.b.getLinkerDetail().getUiLayout() == 61) {
            return true;
        }
        return false;
    }

    public final void zh() {
        ViewGroup viewGroup;
        this.d = true;
        this.f2006t.setVisibility(8);
        C666800Pyt c666800Pyt = this.D;
        if (c666800Pyt != null) {
            c666800Pyt.LIZLLL();
        }
        if (C668970Q5s.LJJLI().LIZ() && (viewGroup = this.containerView) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new ARunnableS344S0100000_6(this, 4));
        }
    }

    public static boolean uh() {
        if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LJJ() != null && C309360Bxj.LJFF().LJJ().getValue() != null && C309360Bxj.LJFF().LJJ().getValue().LJJIII() != null) {
            int i = C309360Bxj.LJFF().LJJ().getValue().LJJIII().LIZ;
            int i2 = C309360Bxj.LJFF().LJJ().getValue().LJJIII().LIZIZ;
            if (i == 9 && i2 == 61) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Ah() {
        ViewGroup viewGroup;
        this.d = false;
        IRoom iRoom = this.b;
        if (iRoom != null && iRoom.getBasisRoomData() != null && this.b.getBasisRoomData().isCustomizeAudioRoom().booleanValue()) {
            this.f2006t.setVisibility(8);
            C666800Pyt c666800Pyt = this.D;
            if (c666800Pyt != null) {
                c666800Pyt.LIZLLL();
            }
        } else {
            this.f2006t.setVisibility(0);
            C666800Pyt c666800Pyt2 = this.D;
            if (c666800Pyt2 != null) {
                c666800Pyt2.LIZJ(this.F);
            }
        }
        if (C668970Q5s.LJJLI().LIZ() && (viewGroup = this.containerView) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new ARunnableS342S0100000_3(this, 0));
        }
    }

    public final boolean Fh() {
        IVoiceLiveTheme iVoiceLiveTheme = this.F;
        if (iVoiceLiveTheme != null && iVoiceLiveTheme.isRealTimeChorusTheme() && C0Q6X.LJIIL()) {
            return true;
        }
        if ((this.b.getLinkMap() != null && this.b.getLinkMap().containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) || th() == 9) {
            return false;
        }
        if ((this.b.getLinkMap() == null || !this.b.getLinkMap().containsKey("16")) && !vh()) {
            return true;
        }
        return false;
    }

    public final void Hh() {
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        IRoom iRoom = this.b;
        if (iRoom != null && iRoom.getBasisRoomData() != null && this.b.getBasisRoomData().isCustomizeAudioRoom().booleanValue()) {
            LiveThemeController liveThemeController = this.E;
            if (liveThemeController != null) {
                liveThemeController.unload(this.F);
            }
            C666800Pyt c666800Pyt = this.D;
            if (c666800Pyt != null) {
                c666800Pyt.LIZLLL();
            }
            this.A = null;
            this.D = null;
            this.E = null;
            C0B62 c0b62 = this.B;
            if (c0b62 != null) {
                Function1<? super Map<String, C286750B5q>, Unit> function1 = c0b62.LIZJ;
                if (function1 != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
                    multiLinkPerfAbilityManager.LJ(function1);
                }
                c0b62.LIZJ = null;
                this.B = null;
            }
        }
    }

    public final int Lg() {
        if (C309360Bxj.LJFF() != null && C309360Bxj.LJFF().LJJ() != null && C309360Bxj.LJFF().LJJ().getValue() != null) {
            int i = C309360Bxj.LJFF().LJJ().getValue().LJJIII().LIZ;
            if (i == 5) {
                if (this.G == 29) {
                    return 5;
                }
                return 2;
            }
            if (i == 9) {
                if (uh()) {
                    return 100;
                }
                return 1;
            }
            if (i == 16) {
                return 2;
            }
        }
        return 5;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        WidgetManager widgetManager;
        super.onDestroy();
        if (C0Q6W.LJFF()) {
            if (this.K == null) {
                this.K = new C2269111Dkw();
                this.K.LJIIIZ(this.S);
            }
            this.K.LJ();
            this.L = false;
        }
        C312620C7d.LIZ();
        IMessageManager iMessageManager = this.M;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.f2004O = false;
        if (C1593530rSe.ll1() != null) {
            C1593530rSe.ll1().bl1().setValue(0);
        }
        C0Q97 c0q97 = this.Q;
        if (c0q97 != null && (widgetManager = this.subWidgetManager) != null) {
            widgetManager.unload(c0q97);
            this.Q = null;
        }
        Disposable disposable = this.P;
        if (disposable != null && !disposable.isDisposed()) {
            this.P.dispose();
            this.P = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        C0QC0 c0qc0;
        C1633706Lc.LIZLLL(this);
        this.g.detachView();
        C666800Pyt c666800Pyt = this.D;
        if (c666800Pyt != null) {
            c666800Pyt.LIZLLL();
        }
        this.dataCenter.removeObserver("cmd_interact_audio", this.T);
        this.dataCenter.removeObserver("cmd_interact_real_time_chorus", this.T);
        this.dataCenter.removeObserver("cmd_voice_chat_room_show_background", this.T);
        CompositeDisposable compositeDisposable = this.H;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        if (this.c && (c0qc0 = this.x) != null) {
            c0qc0.unregisterPanelListener(this);
            if (this.x.isShowing()) {
                this.x.dismiss();
            }
            this.x = null;
        }
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("audio_animated_bg");
        if (this.z != null) {
            C1673506aA.LIZJ().LJFF(this.z, ToolbarButton.VOICE_LIVE_THEME);
        }
        LiveThemeController liveThemeController = this.E;
        if (liveThemeController != null) {
            liveThemeController.unload(this.F);
        }
        C063P.LIZLLL(getComponentContext(), InterfaceC1573705zA.class);
        this.U = false;
        C0B62 c0b62 = this.B;
        if (c0b62 != null) {
            Function1<? super Map<String, C286750B5q>, Unit> function1 = c0b62.LIZJ;
            if (function1 != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
                multiLinkPerfAbilityManager.LJ(function1);
            }
            c0b62.LIZJ = null;
            this.B = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0163  */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0Q6w] */
    /* JADX WARN: Type inference failed for: r4v12, types: [X.0Q4E] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Eh() {
        /*
            Method dump skipped, instructions count: 2018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q7A.Eh():void");
    }

    @Override // X.C0QAW
    public final void Gq(IVoiceLiveTheme iVoiceLiveTheme) {
        if (this.y != null && iVoiceLiveTheme != null) {
            iVoiceLiveTheme.setFromPush(true);
            this.y.LIZJ(iVoiceLiveTheme, iVoiceLiveTheme.getBgType());
            this.y.LJII(iVoiceLiveTheme.getBgType());
        }
    }

    @Override // X.InterfaceC21043117Gg
    public final void ca(String str) {
        if (this.a == 0 && this.G == 0) {
            C0Q9C.e.getClass();
            if (C0Q9D.LIZJ() != null) {
                C0Q9D.LIZJ().Oa(str);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Kg(this, view);
        } else {
            OperateMonitor.onClick(view, C0Q7A.class.getName());
            Kg(this, view);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        ViewGroup viewGroup;
        super.onConfigurationChanged(configuration);
        if ((FoldScreenUtils.LJFF() || PadConfigUtils.LIZ()) && (viewGroup = this.containerView) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new ARunnableS344S0100000_6(this, 4));
        }
    }

    public final void Jh(IVoiceLiveTheme iVoiceLiveTheme) {
        if (!this.n && this.f2005m != null) {
            if (iVoiceLiveTheme != null && ((iVoiceLiveTheme.getBgType() == 5 || iVoiceLiveTheme.getBgType() == 2) && iVoiceLiveTheme.isUgcImage() && C0Q6W.LJLJJLL())) {
                this.f2005m.setVisibility(0);
            } else {
                this.f2005m.setVisibility(8);
            }
        }
    }

    @Override // X.C0QAW
    public final void mc0(IVoiceLiveTheme iVoiceLiveTheme) {
        if (this.y != null) {
            iVoiceLiveTheme.setFromPush(true);
            this.y.LIZJ(iVoiceLiveTheme, iVoiceLiveTheme.getBgType());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudienceThemeChanged.theme:");
            sb.append(iVoiceLiveTheme);
            ALogger.i("[FM]RadioWidget", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC21043117Gg
    public final void oa(JSONObject jSONObject) {
        String str = V;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRadioTextSeiUpdate: ");
        sb.append(jSONObject);
        ALogger.d(str, StringBuilderCache.release(sb));
        RadioTextBoardView radioTextBoardView = this.v;
        if (radioTextBoardView != null && radioTextBoardView.getVisibility() == 0) {
            this.v.D1(jSONObject);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        C1633706Lc.LIZJ(this);
        C0Q4F.LJ("RadioWidget", "call onLoad");
        LivePluginSPIManager.LJFF.getClass();
        if (!LivePluginSPIManager.LIZIZ()) {
            Eh();
            return;
        }
        C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
        c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.0Q7D
            @Override // X.InterfaceC2320531Flg
            public final void onSuccess(String str) {
                C0Q7A c0q7a = this.LIZ;
                if (c0q7a.dataCenter != null) {
                    c0q7a.Eh();
                } else {
                    C0Q4F.LJ("RadioWidget", "load live_broadcast_plugin success, but datacenter null");
                }
            }
        });
        c2320511Fle.LIZLLL(new InterfaceC2320491Flc() { // from class: X.0Q7E
            @Override // X.InterfaceC2320491Flc
            public final void onFail(String str) {
                C0Q4F.LJ("RadioWidget", "load live_broadcast_plugin failed");
                ToastUtil.centerToast("插件加载失败");
            }
        });
        c2320511Fle.LIZIZ();
        c2320511Fle.LIZ();
        c2320511Fle.requireByUser(V);
    }

    @Override // X.InterfaceC1574005zD, X.InterfaceC1573705zA
    public final void onSei(String str) {
        boolean z;
        if (!C668970Q5s.LIZJ() && !C669130Q6i.LIZLLL(this.c)) {
            z = true;
        } else {
            z = false;
        }
        if (this.isViewValid && !z) {
            if (this.a == 0 || C309430Bxq.LJJIJLIJ()) {
                this.N.updateSei(str);
            }
        }
    }

    public final void Ig(boolean z) {
        boolean zIsTempWatchEnd;
        boolean zVh;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        int iIntValue = ((Integer) this.dataCenter.get("data_link_state", (String) 0)).intValue();
        boolean zLIZ = C270180Abd.LIZ(iIntValue, 4);
        boolean zLIZ2 = C270180Abd.LIZ(iIntValue, 64);
        C07U5 c07u5Rg = C07NN.LIZLLL(this.dataCenter).rg(PaidSceneEnum.PAID_ROOM);
        if (c07u5Rg != null) {
            zIsTempWatchEnd = c07u5Rg.al1().getValue().isTempWatchEnd();
        } else {
            zIsTempWatchEnd = false;
        }
        Object obj = null;
        boolean zBooleanValue = ((Boolean) C0Q6W.F2.getValue(null, C0Q6W.LIZ[419])).booleanValue();
        if (!z && zBooleanValue && !zLIZ && !zIsTempWatchEnd && !zLIZ2) {
            UIUtils.setViewVisibility(viewGroup, 0);
            return;
        }
        if (viewGroup.getVisibility() == 8) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            obj = dataCenter.get("data_hamlet_avatar_status");
        }
        if (obj instanceof Boolean) {
            zVh = ((Boolean) obj).booleanValue();
        } else {
            zVh = vh();
        }
        if (zVh) {
            UIUtils.setViewVisibility(viewGroup, 8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        C0Q4F.LJ("RadioWidget", "call onInit");
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zkg);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vby);
        this.i = (ClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vbn);
        this.j = (ClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vbg);
        this.o = (VideoThemeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vcd);
        this.p = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vbu);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vbh);
        this.s = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.be5);
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vb2);
        this.f2006t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.amf);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vbp);
        this.f2005m = (RadioDarkMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vbt);
        this.v = (RadioTextBoardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.vb__res_0x7f0a8c27);
        if (C668970Q5s.LIZJ()) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.vbm)).setClipChildren(true);
        }
        if (C314080CCt.LIZ.getValue().booleanValue() && C309360Bxj.LJIIJ() != null && !C309360Bxj.LJIIJ().isAnchor().booleanValue() && C1503405np.LIZJ()) {
            ((ViewGroup.MarginLayoutParams) this.f2006t.getLayoutParams()).topMargin += C1503405np.LIZ(C1621630sBy.LJI());
        }
    }

    @Override // X.InterfaceC1574005zD
    public final void LLL(IRoom iRoom) {
        boolean z;
        C0Q4F.LJ("RadioWidget", "call updateRoomAfterEnter");
        this.b = iRoom;
        ALogger.i("[FM]RadioWidget", "call updateThemeBackgroundAfterEnterRoom");
        if (this.b.getBackground() != null) {
            ImageUtil.LJ(this.i, this.b.getBackground(), R.drawable.__res_0x7f0860af);
            ALogger.i("[FM]RadioWidget", "onLoad. use mRoom#background");
        } else {
            C0Q7G c0q7g = this.y;
            if (c0q7g != null) {
                c0q7g.LIZIZ();
                if ((this.b.getLinkMap() == null || (this.b.getLinkMap() != null && (this.b.getLinkMap().containsKey("5") || this.b.getLinkMap().containsKey("0") || this.b.getLinkMap().containsKey("16") || this.b.getLinkMap().size() == 0))) && IVoiceLiveThemeKt.isValid(this.b.getVoiceLiveTheme())) {
                    this.F = this.b.getVoiceLiveTheme();
                    this.y.LIZJ(this.b.getVoiceLiveTheme(), this.F.getBgType());
                }
                if (C0Q6W.LJJJZ().LIZIZ != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && this.b.getLinkMap() != null && this.b.getLinkMap().containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID) && this.b.getVoiceLiveTheme() != null && this.b.getVoiceLiveTheme().getBgType() == 1) {
                    this.y.LIZJ(this.b.getVoiceLiveTheme(), 1);
                }
                if (this.b.getLinkMap() != null && this.b.getLinkMap().containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID) && this.b.getVoiceLiveTheme() != null && this.b.getVoiceLiveTheme().getBgType() == 100) {
                    this.y.LIZJ(this.b.getVoiceLiveTheme(), 100);
                }
            }
            Jh(this.F);
            String str = V;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateThemeBackgroundAfterEnterRoom voice live theme ");
            sb.append(this.F);
            ALogger.d(str, StringBuilderCache.release(sb));
            if ((this.b.getLinkMap() == null || (this.b.getLinkMap() != null && (this.b.getLinkMap().containsKey("5") || this.b.getLinkMap().containsKey("0") || this.b.getLinkMap().containsKey("16") || this.b.getLinkMap().size() == 0))) && this.F == null) {
                this.F = LiveAudioBgConfig.defaultVoiceLiveTheme();
            }
            if (this.E != null && Fh()) {
                this.E.changeTheme(this.F);
            }
        }
        Hh();
        Jg();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String str = V;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessage: ");
        sb.append(iMessage.getIntType());
        ALogger.i(str, StringBuilderCache.release(sb));
        if ((iMessage instanceof IRoomTextBgMessage) && C668970Q5s.LIZJ()) {
            IRoomTextBgMessage iRoomTextBgMessage = (IRoomTextBgMessage) iMessage;
            if (this.a != 0) {
                if (iRoomTextBgMessage.getPlaceholder() == 1 && iRoomTextBgMessage.getTextBg() != null) {
                    this.w = iRoomTextBgMessage;
                    return;
                } else {
                    this.w = null;
                    return;
                }
            }
            if (iRoomTextBgMessage.getPlaceholder() == 1 && iRoomTextBgMessage.getTextBg() != null) {
                if (this.v.getVisibility() == 8 && this.dataCenter != null && C1593530rSe.ll1() != null) {
                    int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b0a);
                    if (C668970Q5s.LJ()) {
                        iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b0b);
                    }
                    C1593530rSe.ll1().bl1().setValue(Integer.valueOf(iLJIIIIZZ));
                    this.dataCenter.lambda$put$1("cmd_live_audio_room_request_text_message_height_change", new C1587250rIW(false, true, "RadioWidget show"));
                }
                this.v.setVisibility(0);
                this.v.H1(C259990A0s.LIZ(iRoomTextBgMessage.getTextBg()));
                Ih(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b08), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b03));
                if (this.f2004O) {
                    return;
                }
                this.f2004O = true;
                HashMap map = new HashMap();
                map.put("voice_mode", "head");
                map.put("action_type", "play");
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_text_show_play", map, IRoom.class);
                return;
            }
            if (this.v.getVisibility() == 0 && this.dataCenter != null && C1593530rSe.ll1() != null) {
                C1593530rSe.ll1().bl1().setValue(0);
                this.dataCenter.lambda$put$1("cmd_live_audio_room_request_text_message_height_change", new C1587250rIW(false, true, "RadioWidget gone"));
            }
            RadioTextBoardView radioTextBoardView = this.v;
            radioTextBoardView.E1();
            radioTextBoardView.g = null;
            this.v.setVisibility(8);
            if (this.R) {
                return;
            }
            Ih(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b05), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b02));
        }
    }

    public final void Dh(int i, ArrayList arrayList) {
        C0QC0 c0qc0;
        if (arrayList == null) {
            return;
        }
        if ((i != 1 && i != 2 && i != 5 && i != 100) || (c0qc0 = this.x) == null) {
            return;
        }
        c0qc0.refreshThemeList();
    }

    @Override // X.InterfaceC1574005zD, X.InterfaceC1573705zA
    public final void j(String str, C0C61 c0c61) {
        boolean z;
        if (!C668970Q5s.LIZJ() && !C669130Q6i.LIZLLL(this.c)) {
            z = true;
        } else {
            z = false;
        }
        if (this.isViewValid && !z) {
            this.N.LIZ(str, c0c61);
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public static void Bh(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        map.put("event_name", "voice_live_anchor_container_show_status");
        map.put("view_bg_reason", str);
        if (z) {
            str2 = "show";
        } else {
            str2 = "hide";
        }
        map.put("view_bg_status", str2);
        LiveTraceLogger.inst().LIZIZ("ttlive_link", map);
    }

    public final void Ih(int i, int i2) {
        if (!C668970Q5s.LJ()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.s.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.r.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = i;
            layoutParams2.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.q.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = i2;
            layoutParams3.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams3);
        }
    }

    @Override // X.C0C47
    public final void Ld(IVoiceLiveTheme iVoiceLiveTheme, IVoiceLiveTheme iVoiceLiveTheme2) {
        if (this.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onThemeRealSelected.preTheme:");
            sb.append(iVoiceLiveTheme.getImageUri());
            sb.append(",curTheme:");
            sb.append(iVoiceLiveTheme2.getImageUri());
            ALogger.i("[FM]RadioWidget", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Kg(C0Q7A c0q7a, View view) {
        String str;
        String str2;
        c0q7a.getClass();
        if (view.getId() == R.id.vbh) {
            if (c0q7a.d) {
                c0q7a.dataCenter.lambda$put$1("cmd_open_interact_manage_dialog_by_anchor", Boolean.TRUE);
            }
            IBaseUser owner = c0q7a.b.getOwner();
            if (owner != null) {
                if (owner.getIdString().equals(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                    str = "oneself";
                } else {
                    str = "anchor";
                }
                HashMap map = new HashMap();
                map.put("user_id", owner.getIdString());
                map.put("user_type", str);
                if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() == 2) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                map.put("is_user_guest", str2);
                MiddlewareLiveLogger.inst().sendLog("livesdk_seat_head_click", map, C274780Aj3.class, IRoom.class);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c0q7a.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rad.im.RadioWidget", "com_bytedance_android_live_liveinteract_radio_impl_RadioWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ch(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r5, int r6) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q7A.Ch(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme, int):void");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.h != null) {
            if (((Boolean) C0Q6W.o0.getValue(null, C0Q6W.LIZ[298])).booleanValue()) {
                ((C1480900oWz) this.h).LJIILJJIL(i, i2, intent);
            } else {
                ((C1480900oWz) this.h).LJIILIIL(i, i2, intent);
            }
        }
    }
}
