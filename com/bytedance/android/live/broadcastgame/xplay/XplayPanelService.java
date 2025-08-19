package com.bytedance.android.live.broadcastgame.xplay;

import X.AbstractC1466910oAQ;
import X.C07VH;
import X.C07Y1;
import X.C08CH;
import X.C0PAZ;
import X.C0PDI;
import X.C0QFO;
import X.C0QFP;
import X.C1430680nDz;
import X.C1430760nE7;
import X.C1458540nwv;
import X.C1461820o2D;
import X.C1461840o2F;
import X.C1462970o44;
import X.C1464420o6P;
import X.C1464610o6i;
import X.C1465390o7y;
import X.C1465740o8X;
import X.C1465780o8b;
import X.C1466860oAL;
import X.C1466920oAR;
import X.C1466930oAS;
import X.C1466940oAT;
import X.C1466970oAW;
import X.C1467060oAf;
import X.C1467260oAz;
import X.C1467400oBD;
import X.C1467430oBG;
import X.C1474060oLx;
import X.C1859907Ac;
import X.C1929407aL;
import X.C968270bCA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1467050oAe;
import X.InterfaceC1467090oAi;
import X.InterfaceC1616790s4A;
import Y.ACListenerS554S0100000_30;
import Y.ACallableS417S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class XplayPanelService implements C07VH, InterfaceC1467090oAi {
    public final C1464610o6i a;
    public final C1461840o2F b;
    public final IXplayCoreService c;
    public final InterfaceC1467050oAe d;
    public final C1464420o6P e;
    public final C1465390o7y f;
    public final XplayMonitorSession g;
    public String h;
    public C0PAZ i;
    public final PublishSubject<Integer> j;
    public final C1465780o8b k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f5733m;
    public final Observable<Unit> n;
    public final C1466860oAL o;
    public XplayMoreDialog p;
    public HybridDialog q;
    public final CompositeDisposable r;

    @Override // X.C07VH
    public final void onStart() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GameLaunchSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameLaunchSource[] $VALUES;
        public static final GameLaunchSource GamePromote;
        public static final GameLaunchSource Invite;
        public static final GameLaunchSource Panel;
        public static final GameLaunchSource Scan;
        public final long source;

        public static EnumEntries<GameLaunchSource> getEntries() {
            return $ENTRIES;
        }

        public final long getSource() {
            return this.source;
        }

        public static GameLaunchSource[] values() {
            return (GameLaunchSource[]) $VALUES.clone();
        }

        static {
            GameLaunchSource gameLaunchSource = new GameLaunchSource("Panel", 0, 1L);
            Panel = gameLaunchSource;
            GameLaunchSource gameLaunchSource2 = new GameLaunchSource("Scan", 1, 2L);
            Scan = gameLaunchSource2;
            GameLaunchSource gameLaunchSource3 = new GameLaunchSource("GamePromote", 2, 3L);
            GamePromote = gameLaunchSource3;
            GameLaunchSource gameLaunchSource4 = new GameLaunchSource("Invite", 3, 9L);
            Invite = gameLaunchSource4;
            GameLaunchSource[] gameLaunchSourceArr = {gameLaunchSource, gameLaunchSource2, gameLaunchSource3, gameLaunchSource4};
            $VALUES = gameLaunchSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameLaunchSourceArr);
        }

        public static GameLaunchSource valueOf(String str) {
            return (GameLaunchSource) Enum.valueOf(GameLaunchSource.class, str);
        }

        public GameLaunchSource(String str, int i, long j) {
            this.source = j;
        }
    }

    @Override // X.InterfaceC1467090oAi
    public final Observable<Unit> LIZLLL() {
        return this.n;
    }

    @Override // X.InterfaceC1467090oAi
    public final C0PAZ getRtcInfo() {
        return this.i;
    }

    @Override // X.InterfaceC1467090oAi
    public final Completable LJJLIIJ() {
        Completable completableDefer = Completable.defer(new ACallableS417S0100000_30(this, 1));
        Intrinsics.checkNotNullExpressionValue(completableDefer, "defer(...)");
        return completableDefer;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.j.onComplete();
        XplayMoreDialog xplayMoreDialog = this.p;
        if (xplayMoreDialog != null) {
            xplayMoreDialog.dismiss();
        }
        this.p = null;
        this.r.dispose();
    }

    @Override // X.InterfaceC1467090oAi
    public final Completable LJFF() {
        final ViewGroup view = this.o.LIZJ;
        final ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30(this, view, 67);
        PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.live.broadcastgame.xplay.XplayUtilsKt$completableDeferUntilMeasured$1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                emitter.setDisposable(compositeDisposable);
                C08CH c08ch = new C08CH(new ALambdaS306S0300000_32((Function0) aLambdaS555S0200000_30, (Function0<? extends Completable>) compositeDisposable, (CompositeDisposable) emitter, (CompletableEmitter) 0));
                RxUtilKt.LIZIZ(c08ch, compositeDisposable);
                TimonTransmit.android_view_View_post(view, c08ch);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public final void LJII() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1859907Ac.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 722), 313), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 723), 313)), this.r);
    }

    @Override // X.InterfaceC1467090oAi
    public final Completable LIZIZ() {
        boolean z;
        if (this.h.length() > 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        XplayApi xplayApi = (XplayApi) C1458540nwv.LIZ().LIZ(XplayApi.class);
        C1464610o6i c1464610o6i = this.a;
        String str = c1464610o6i.LJII.LIZIZ;
        long j = c1464610o6i.LIZIZ;
        boolean z2 = c1464610o6i.LIZLLL;
        C1465740o8X c1465740o8X = c1464610o6i.LJIIIZ;
        if (c1465740o8X != null && c1465740o8X.LJFF) {
            z = true;
        } else {
            z = false;
        }
        Single<ExtraResponse<C0PDI, OpenPlatformRespExtra>> singleOnErrorResumeNext = xplayApi.getToken(str, j, z2, z).onErrorResumeNext(new AFunctionS463S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 21), 18));
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "onErrorResumeNext(...)");
        return RxUtilKt.LJFF(singleOnErrorResumeNext).doOnSuccess(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 22), 313)).ignoreElement();
    }

    @Override // X.InterfaceC1467090oAi
    public final Completable LIZJ() throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
        C1464610o6i c1464610o6i = this.a;
        long j = c1464610o6i.LIZIZ;
        String str = c1464610o6i.LJII.LIZIZ;
        long source = GameLaunchSource.Panel.getSource();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.APP_ID, this.a.LJII.LIZIZ);
        jSONObject.put("room_id", this.a.LIZIZ);
        jSONObject.put("schema", this.a.LJII.LJFF);
        jSONObject.put("business_type", this.a.LJII.LJI);
        jSONObject.put("developer", this.a.LJII.LJII);
        jSONObject.put("seq", this.k.LIZIZ.getAndIncrement());
        jSONObject.put("time_stamp", System.currentTimeMillis());
        jSONObject.put("conn_id", this.k.LIZ);
        jSONObject.put("is_debug_unity", this.a.LJII.LJIIJ);
        if (this.b.Zk1().getValue() == XplayScene.RevenueLink) {
            jSONObject.put("enter_from", "revenue_interact");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("unity_version", this.a.LJII.LJIIIZ);
        jSONObject2.put("is_debug_unity", this.a.LJII.LJIIJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        Single<C1430760nE7<C1474060oLx, OpenPlatformRespExtra>> singleOnErrorResumeNext = anchorGameNetApi.sendAppStart(j, str, source, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, "", "", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).singleOrError().onErrorResumeNext(new AFunctionS463S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 19), 18));
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "onErrorResumeNext(...)");
        Completable completableIgnoreElement = RxUtilKt.LJFF(singleOnErrorResumeNext).doOnSuccess(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 20), 313)).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "ignoreElement(...)");
        return completableIgnoreElement;
    }

    /* renamed from: com.bytedance.android.live.broadcastgame.xplay.XplayPanelService$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IXplayCoreService.State, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, XplayPanelService.class, "onXplayStateChanged", "onXplayStateChanged(Lcom/bytedance/android/live/broadcastgame/xplay/IXplayCoreService$State;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IXplayCoreService.State state) {
            invoke2(state);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IXplayCoreService.State p0) {
            ViewGroup viewGroupLJIILLIIL;
            Intrinsics.checkNotNullParameter(p0, "p0");
            XplayPanelService xplayPanelService = (XplayPanelService) this.receiver;
            xplayPanelService.getClass();
            View view = null;
            switch (C1467400oBD.LIZ[p0.ordinal()]) {
                case 1:
                    XplayLog.LIZJ("XplayPanelService", "configuring Xplay container");
                    View xplayView = xplayPanelService.c.getXplayView();
                    Intrinsics.checkNotNull(xplayView);
                    xplayPanelService.l = xplayView;
                    if (xplayView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hostXplayView");
                        xplayView = null;
                    }
                    ViewGroup viewGroupLJIILLIIL2 = UtilityKotlinExtentionsKt.LJIILLIIL(xplayView);
                    if (viewGroupLJIILLIIL2 != null) {
                        View view2 = xplayPanelService.l;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("hostXplayView");
                            view2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL2, view2);
                    }
                    LiveViewStub liveViewStub = (LiveViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(xplayPanelService.o.LIZJ, R.id._5cv_res_0x7f0acb6d);
                    View view3 = xplayPanelService.l;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hostXplayView");
                    } else {
                        view = view3;
                    }
                    liveViewStub.inflateWithView(view);
                    return;
                case 2:
                case 5:
                    return;
                case 3:
                    XplayLog.LIZJ("XplayPanelService", "switch to guide view");
                    View viewLJJZZI = xplayPanelService.c.LJJZZI();
                    Intrinsics.checkNotNull(viewLJJZZI);
                    xplayPanelService.f5733m = viewLJJZZI;
                    View view4 = xplayPanelService.l;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hostXplayView");
                        view4 = null;
                    }
                    View view5 = xplayPanelService.f5733m;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guideXplayView");
                    } else {
                        view = view5;
                    }
                    XplayPanelService.LJIIIIZZ(view4, view);
                    return;
                case 4:
                    XplayLog.LIZJ("XplayPanelService", "switch to host view");
                    View xplayView2 = xplayPanelService.c.getXplayView();
                    Intrinsics.checkNotNull(xplayView2);
                    xplayPanelService.l = xplayView2;
                    View view6 = xplayPanelService.f5733m;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guideXplayView");
                        view6 = null;
                    }
                    View view7 = xplayPanelService.l;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hostXplayView");
                    } else {
                        view = view7;
                    }
                    XplayPanelService.LJIIIIZZ(view6, view);
                    return;
                case 6:
                    View xplayView3 = xplayPanelService.c.getXplayView();
                    if (xplayView3 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(xplayView3)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, xplayView3);
                        return;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final Completable LJIIJJI(IXplayCoreService.State state) {
        Completable completableFlatMapCompletable = Observable.merge(this.c.LJJLJ().filter(new C1466940oAT(new ALambdaS914S0100000_30(state, 726))), this.c.getOnError().flatMap(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(151), 18))).take(1L).flatMapCompletable(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(152), 18));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    @Override // X.InterfaceC1467090oAi
    public final void LIZ(AbstractC1466910oAQ state) {
        String userHint;
        Intrinsics.checkNotNullParameter(state, "state");
        C1466860oAL c1466860oAL = this.o;
        if (c1466860oAL == null) {
            return;
        }
        if (state instanceof C1466920oAR) {
            c1466860oAL.LIZLLL.setVisibility(0);
            c1466860oAL.LJII.setVisibility(8);
            c1466860oAL.LIZ((int) Math.floor(((C1466920oAR) state).LIZ * 100.0d));
            return;
        }
        if (Intrinsics.areEqual(state, C1466970oAW.LIZ)) {
            c1466860oAL.LJ.setProgress(100);
            c1466860oAL.LIZLLL.setVisibility(8);
            c1466860oAL.LJII.setVisibility(8);
            return;
        }
        if (state instanceof C1466930oAS) {
            c1466860oAL.LIZLLL.setVisibility(8);
            c1466860oAL.LJII.setVisibility(0);
            C1466930oAS c1466930oAS = (C1466930oAS) state;
            Throwable th = c1466930oAS.LIZ;
            TextView textView = c1466860oAL.LJIIIIZZ;
            if (th instanceof XplayException) {
                XplayException xplayException = (XplayException) th;
                userHint = xplayException.getUserHint();
                if (userHint.length() <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) c1466860oAL.LJIIJJI.getValue());
                    sb.append(" [");
                    sb.append(xplayException.getCode());
                    sb.append(']');
                    userHint = StringBuilderCache.release(sb);
                }
            } else {
                userHint = (String) c1466860oAL.LJIIJJI.getValue();
            }
            textView.setText(userHint);
            Throwable th2 = c1466930oAS.LIZ;
            if ((th2 instanceof XplayException) && !((XplayException) th2).getRetryable()) {
                c1466860oAL.LJIIIZ.setVisibility(8);
                c1466860oAL.LJIIJ.setVisibility(0);
            } else {
                c1466860oAL.LJIIIZ.setVisibility(0);
                c1466860oAL.LJIIJ.setVisibility(8);
            }
            Throwable th3 = c1466930oAS.LIZ;
            if (!(th3 instanceof XplayException)) {
                LJIIJ(new XplayException(C1467260oAz.LIZJ(null, th, 3), true, ""));
                return;
            } else {
                LJIIJ((XplayException) th3);
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LJIIIZ(String str) {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && !iInteractService.isTalkRoomLoaded()) {
            String strLJ = C1467430oBG.LIZ.getValue().LJ();
            if (strLJ == null) {
                strLJ = "sslocal://webcast_lynxview/?url=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fmicro_game%2Flynx%2Funiversal%2Fmicro_game_lynx_universal_webcast%2Fpages%2Fplay_joystick%2Ftemplate.js&use_xbridge3=1&use_bullet_container=1&disable_swipe=0&width_percent=100&height_percent=70&mix_container_type=annie&containerKey=annie_x_live&engine_type=new&pad_adapter=width_percent&bdhm_bid=ies_game_hybrid&pad_use_phone_size=1&hide_status_bar=1&pid=play_joystick&type=popup&gravity=bottom&enable_prefetch=1&force_show_top=1&landscape_custom_gravity=0&margin_right=0&margin_bottom=0";
            }
            C07Y1 c07y1 = new C07Y1(strLJ);
            c07y1.LIZIZ(Constants.APP_ID, this.a.LJII.LIZIZ);
            c07y1.LIZIZ("room_id", String.valueOf(this.a.LIZIZ));
            c07y1.LIZIZ("unity_version", this.a.LJII.LJIIIZ);
            c07y1.LIZIZ("game_name", this.a.LJII.LIZJ);
            if (str != null) {
                String strDecode = Uri.decode(str);
                C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                Intrinsics.checkNotNull(strDecode);
                for (String str2 : (String[]) StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                    String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (strArr.length == 2) {
                        c07y1LIZLLL.LIZIZ(strArr[0], strArr[1]);
                    }
                }
            }
            this.q = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(this.a.LIZ, c07y1.LIZJ(), null);
            return;
        }
        if (this.p == null) {
            C1464610o6i c1464610o6i = this.a;
            this.p = new XplayMoreDialog(c1464610o6i.LIZ, c1464610o6i, this.b, new ALambdaS861S0100000_30(this, 444));
        }
        XplayMoreDialog xplayMoreDialog = this.p;
        if (xplayMoreDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(xplayMoreDialog);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.live.broadcastgame.xplay.XplayException r8) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayPanelService.LJIIJ(com.bytedance.android.live.broadcastgame.xplay.XplayException):void");
    }

    public static void LJIIIIZZ(View view, View view2) {
        int iIndexOfChild;
        ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view);
        if (viewGroupLJIILLIIL != null) {
            iIndexOfChild = viewGroupLJIILLIIL.indexOfChild(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroupLJIILLIIL, view);
        } else {
            iIndexOfChild = 0;
        }
        view2.setId(view.getId());
        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.live.broadcastgame.xplay.XplayPanelService.replaceXplayView()");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (viewGroupLJIILLIIL != null) {
                viewGroupLJIILLIIL.addView(view2, iIndexOfChild, layoutParams);
            }
        } else {
            if (viewGroupLJIILLIIL == null) {
                return;
            }
            viewGroupLJIILLIIL.addView(view2, iIndexOfChild);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1467090oAi
    public final void handleAnchorPanelJSBInvoke(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        JsonElement jsonElement;
        String asString;
        String asString2;
        InterfaceC1162704Zy interfaceC1162704Zy;
        boolean z;
        C1465740o8X c1465740o8X;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        String asString3 = null;
        boolean z2 = false;
        switch (method.hashCode()) {
            case 595377332:
                if (method.equals("getPanelSettingStatus") && function1 != null) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("camera_status", this.b.al1().getValue());
                    C0QFP.f.getClass();
                    C0QFP c0qfpLIZ = C0QFO.LIZ();
                    if (c0qfpLIZ != null && (interfaceC1162204ZtZk1 = c0qfpLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jsonObject.addProperty("float_window_status", Boolean.valueOf(z));
                    Boolean bool = Boolean.TRUE;
                    jsonObject.addProperty("show_switch_button", bool);
                    if (this.a.LIZLLL && C1461820o2D.LIZ.getValue().booleanValue() && ((c1465740o8X = this.a.LJIIIZ) == null || !c1465740o8X.LJII)) {
                        z2 = true;
                    }
                    jsonObject.addProperty("show_camera_button", Boolean.valueOf(z2));
                    jsonObject.addProperty("is_casting", bool);
                    function1.invoke(jsonObject);
                    break;
                }
                break;
            case 1019240161:
                if (method.equals("openLynxDetailPage")) {
                    try {
                        JsonElement jsonElement2 = param.get(MiPushMessage.KEY_EXTRA);
                        if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                            asString2 = "";
                        }
                        C1462970o44.P.getClass();
                        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                        if (c1462970o44LIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c1462970o44LIZ.N.LIZ(c1462970o44LIZ, C1462970o44.Q[25])) != null) {
                            interfaceC1162704Zy.setValue(asString2);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.xpl10", "handleAnchorPanelJSBInvoke", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    RxBus.LIZJ().LIZ(new C968270bCA(Long.valueOf(this.a.LJII.LIZLLL), null, null, 6));
                    break;
                }
                break;
            case 1111778759:
                if (method.equals("operateSettings") && (jsonElement = param.get("item")) != null && (asString = jsonElement.getAsString()) != null) {
                    JsonElement jsonElement3 = param.get("action");
                    if (jsonElement3 != null) {
                        asString3 = jsonElement3.getAsString();
                    }
                    boolean zAreEqual = Intrinsics.areEqual("open", asString3);
                    if (Intrinsics.areEqual(asString, "float_window")) {
                        if (zAreEqual) {
                            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = this.b.bl1();
                            Boolean bool2 = Boolean.TRUE;
                            interfaceC1162204ZtBl1.setValue(bool2);
                            C0QFP.f.getClass();
                            C0QFP c0qfpLIZ2 = C0QFO.LIZ();
                            if (c0qfpLIZ2 != null) {
                                c0qfpLIZ2.Zk1().setValue(bool2);
                            }
                            ToastUtil.centerToast("悬浮窗已开启");
                        } else {
                            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl12 = this.b.bl1();
                            Boolean bool3 = Boolean.FALSE;
                            interfaceC1162204ZtBl12.setValue(bool3);
                            C0QFP.f.getClass();
                            C0QFP c0qfpLIZ3 = C0QFO.LIZ();
                            if (c0qfpLIZ3 != null) {
                                c0qfpLIZ3.Zk1().setValue(bool3);
                            }
                            ToastUtil.centerToast("悬浮窗已关闭，恢复直播间展示");
                        }
                    } else if (Intrinsics.areEqual(asString, "camera")) {
                        this.b.al1().setValue(Boolean.valueOf(zAreEqual));
                        if (function1 != null) {
                            JsonObject jsonObject2 = new JsonObject();
                            jsonObject2.addProperty("success", Boolean.TRUE);
                            jsonObject2.addProperty("current_status", Boolean.valueOf(zAreEqual));
                            function1.invoke(jsonObject2);
                        }
                    }
                    HybridDialog hybridDialog = this.q;
                    if (hybridDialog != null) {
                        hybridDialog.dismiss();
                        break;
                    }
                }
                break;
            case 1967609240:
                if (method.equals("clickExitButton")) {
                    LiveDialog.Builder builder = new LiveDialog.Builder(this.a.LIZ, 4);
                    builder.LJFF(R.string.__res_0x7f11b3dd);
                    builder.LIZIZ(1, R.string.__res_0x7f11a859, new DialogInterface.OnClickListener() { // from class: X.0oAV
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.LIZIZ(0, R.string.__res_0x7f11a85a, new ACListenerS554S0100000_30(this, 36));
                    builder.LIZLLL(0, true);
                    builder.LJII();
                    break;
                }
                break;
            case 1991156014:
                if (method.equals("clickSwitchButton")) {
                    HybridDialog hybridDialog2 = this.q;
                    if (hybridDialog2 != null) {
                        hybridDialog2.dismiss();
                    }
                    RxBus.LIZJ().LIZ(new C1430680nDz(CollectionsKt__CollectionsKt.emptyList()));
                    break;
                }
                break;
        }
    }

    public XplayPanelService(C1464610o6i newEnv, C1461840o2F xplayInternalContext, IXplayCoreService xplayCoreService, InterfaceC1467050oAe interactPlayContainerService, C1464420o6P xplayLogService, C1465390o7y xplayTerminateService, XplayMonitorSession xplayMonitorSession) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(xplayCoreService, "xplayCoreService");
        Intrinsics.checkNotNullParameter(interactPlayContainerService, "interactPlayContainerService");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        Intrinsics.checkNotNullParameter(xplayTerminateService, "xplayTerminateService");
        Intrinsics.checkNotNullParameter(xplayMonitorSession, "xplayMonitorSession");
        this.a = newEnv;
        this.b = xplayInternalContext;
        this.c = xplayCoreService;
        this.d = interactPlayContainerService;
        this.e = xplayLogService;
        this.f = xplayTerminateService;
        this.g = xplayMonitorSession;
        this.h = "";
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.j = publishSubjectCreate;
        this.k = new C1465780o8b();
        Observable map = publishSubjectCreate.filter(new C1466940oAT((XplayPanelService$onRetryClicked$1) new Function1<Integer, Boolean>() { // from class: com.bytedance.android.live.broadcastgame.xplay.XplayPanelService$onRetryClicked$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z = true;
                if (it.intValue() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).map(new AFunctionS463S0100000_30((Function1) AFLambdaS365S0000000_12.get$arr$(23), 18));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.n = map;
        this.o = new C1466860oAL(interactPlayContainerService.LJII(), publishSubjectCreate, newEnv.LJII);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.r = compositeDisposable;
        xplayCoreService.LJJLJ().subscribe(new AConsumerS117S0100000_30((Function1) new AnonymousClass1(this), 313), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(149), 313));
        publishSubjectCreate.filter(new C1466940oAT((AnonymousClass3) new Function1<Integer, Boolean>() { // from class: com.bytedance.android.live.broadcastgame.xplay.XplayPanelService.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                boolean z;
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 719), 313));
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c0qfpLIZ.e.LIZ(c0qfpLIZ, C0QFP.g[3])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, OpenOptimizeTakePhotoMaxW.OPTION_W), 313))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) xplayInternalContext.f.LIZ(xplayInternalContext, C1461840o2F.j[4])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 721), 313)), compositeDisposable);
        LJII();
    }
}
