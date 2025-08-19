package X;

import X.C0C07;
import X.C0C58;
import X.C0C5M;
import X.C0C62;
import X.C0C6W;
import X.C0C7H;
import X.C0CB7;
import X.C0CCE;
import X.C12M5;
import X.C1417120ms7;
import X.C289910BHu;
import X.C292570BSa;
import X.C309360Bxj;
import X.C312360C6d;
import X.InterfaceC1702406ep;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.OneButtonOpenSceneAndPlayModeResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.schema.OpenPlayModePanelActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0C6W, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6W extends C0C6X<C0C6Y, OneButtonOpenSceneAndPlayModeResultModel> {
    public final CompositeDisposable a = new CompositeDisposable();
    public boolean b;

    public final int LJIIIIZZ() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    public static void LJIIIZ(C0C6W c0c6w) {
        c0c6w.getClass();
        OneButtonOpenSceneAndPlayModeResultModel oneButtonOpenSceneAndPlayModeResultModel = new OneButtonOpenSceneAndPlayModeResultModel();
        oneButtonOpenSceneAndPlayModeResultModel.LIZ(OneButtonOpenSceneAndPlayModeResultModel.Code.Success);
        oneButtonOpenSceneAndPlayModeResultModel.LIZIZ("");
        c0c6w.finishWithResult(oneButtonOpenSceneAndPlayModeResultModel);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        C0C6Y params = (C0C6Y) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            OneButtonOpenSceneAndPlayModeResultModel oneButtonOpenSceneAndPlayModeResultModel = new OneButtonOpenSceneAndPlayModeResultModel();
            oneButtonOpenSceneAndPlayModeResultModel.LIZ(OneButtonOpenSceneAndPlayModeResultModel.Code.Failed);
            oneButtonOpenSceneAndPlayModeResultModel.LIZIZ("你不是主播不能更改场景和玩法");
            finishWithResult(oneButtonOpenSceneAndPlayModeResultModel);
            return;
        }
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            return;
        }
        LJIIIIZZ();
        int iHashCode = strLIZ.hashCode();
        if (iHashCode != 408060947) {
            switch (iHashCode) {
                case 49:
                    if (strLIZ.equals(ProfileManager.VERSION)) {
                        ALogger.d("OneKeyOpenSceneAndPlayModeMethod", "openDoubleChat.invoked");
                        if (C292570BSa.LIZ() != null) {
                            C292570BSa.LIZ().eh("right_away");
                        }
                        this.a.add(Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 163), 90)));
                        break;
                    }
                    break;
                case 50:
                    if (strLIZ.equals("2")) {
                        ALogger.d("OneKeyOpenSceneAndPlayModeMethod", "open1v6Window.invoked");
                        if (LJIIIIZZ() == 0) {
                            LJIIJ(8, 0, true, new ALambdaS890S0100000_6(this, 159));
                            break;
                        } else {
                            LJIIL(this, LJIIIIZZ(), 8, 0);
                            this.a.add(Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, BalanceExecutionNormalLow.ID), 90)));
                            break;
                        }
                    }
                    break;
                case 51:
                    if (strLIZ.equals("3")) {
                        ALogger.d("OneKeyOpenSceneAndPlayModeMethod", "openFloat1V6Window.invoked");
                        if (LJIIIIZZ() == 0) {
                            LJIIJ(8, 7, true, new ALambdaS890S0100000_6(this, 164));
                            break;
                        } else {
                            LJIIL(this, LJIIIIZZ(), 8, 7);
                            this.a.add(Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 165), 90)));
                            break;
                        }
                    }
                    break;
                case 52:
                    if (strLIZ.equals("4")) {
                        ALogger.d("OneKeyOpenSceneAndPlayModeMethod", "open3x3Window.invoked");
                        if (LJIIIIZZ() == 0) {
                            LJIIJ(12, 5, true, new ALambdaS890S0100000_6(this, 161));
                            break;
                        } else {
                            LJIIL(this, LJIIIIZZ(), 12, 5);
                            this.a.add(Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 162), 90)));
                            break;
                        }
                    }
                    break;
                case 53:
                    if (strLIZ.equals("5")) {
                        ALogger.d("OneKeyOpenSceneAndPlayModeMethod", "openFloat3x3Window.invoked");
                        if (LJIIIIZZ() == 0) {
                            LJIIJ(12, 7, true, new ALambdaS890S0100000_6(this, 166));
                            break;
                        } else {
                            LJIIL(this, LJIIIIZZ(), 12, 7);
                            this.a.add(Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 167), 90)));
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        if (!strLIZ.equals(OpenPlayModePanelActionHandler.LINK_ROOM_FIGHT_PANEL)) {
            return;
        }
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).clickLinkRoomFightIcon(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "activity")));
        LJIIIZ(this);
    }

    public static void LJIIL(C0C6W c0c6w, int i, int i2, int i3) {
        c0c6w.getClass();
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).switchScene(i, i2, "", Integer.valueOf(i3));
    }

    public final void LJIIJ(final int i, final int i2, final boolean z, final Function1 function1) throws JSONException {
        final IRoom value;
        Single<C12M5<ILinkInitResult>> singleInitV2;
        LiveMode value2;
        final String str = "tool_fast_open";
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLIIIJJI(i, i2, "tool_fast_open");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
                TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_pk");
                return;
            }
            if (this.b) {
                return;
            }
            this.b = true;
            final Integer numLIZ = C0C07.LLJJIII.LIZ();
            final String str2 = "8,12";
            Intrinsics.checkNotNull(numLIZ);
            InteractLinkFullLinkMonitor.LJIIIIZZ(numLIZ.intValue(), "8,12", "tool_fast_open");
            if (z) {
                singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(value.getId(), 4, 16, false, numLIZ.intValue(), "8,12", 0, i2, 1);
                Intrinsics.checkNotNull(singleInitV2);
            } else {
                singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(value.getId(), 4, false, numLIZ.intValue(), "8,12");
                Intrinsics.checkNotNull(singleInitV2);
            }
            InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJ().getLiveMode();
            if (liveMode != null) {
                value2 = liveMode.getValue();
            } else {
                value2 = null;
            }
            C0C6P.LIZ(value2);
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).setDynamicFromAudience(false);
            Intrinsics.checkNotNullExpressionValue(singleInitV2.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ILinkInitResult>, Unit>() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.OneKeyOpenSceneAndPlayModeMethod$openTalkRoom$disp$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<ILinkInitResult> c12m5) throws Throwable {
                    Single<? extends IBaseUser> singleUpdateCurrentUser;
                    InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
                    C0CCE value3;
                    C0CCE value4;
                    C12M5<ILinkInitResult> c12m52 = c12m5;
                    Intrinsics.checkNotNull(c12m52);
                    C312360C6d.LIZLLL(c12m52.LIZJ, c12m52.logId);
                    this.this$0.b = false;
                    C0C58 c0c58LJIIL = C0C58.LJIIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initV2Success reqScene=");
                    sb.append(numLIZ);
                    sb.append(" initResult=");
                    sb.append(c12m52.LIZJ);
                    ALogger.w("ttlive_link_video", StringBuilderCache.release(sb));
                    C0C58.LJIIL().LJJIIZ = c12m52.LIZJ.isSupportVideo();
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null && (interfaceC1702406epLLIIZ = c0c62LJFF.LLIIZ()) != null && interfaceC1702406epLLIIZ.getValue() != null) {
                        if (c12m52.LIZJ.getScene() != 0) {
                            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = c0c62LJFF.LLIIZ();
                            if (interfaceC1702406epLLIIZ2 != null && (value4 = interfaceC1702406epLLIIZ2.getValue()) != null) {
                                value4.gj(new C0C5M(c12m52.LIZJ.getScene(), c12m52.LIZJ.getPlayModes(), c12m52.LIZJ.getUiLayout(), (ClientUIInfo) null, 24));
                            }
                            PluginProperty<Integer> pluginProperty = C0C07.LLJJIII;
                            Integer numValueOf = Integer.valueOf(c12m52.LIZJ.getScene());
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, numValueOf);
                        } else {
                            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ3 = c0c62LJFF.LLIIZ();
                            if (interfaceC1702406epLLIIZ3 != null && (value3 = interfaceC1702406epLLIIZ3.getValue()) != null) {
                                Integer num = numLIZ;
                                Intrinsics.checkNotNull(num);
                                value3.gj(new C0C5M(num.intValue(), c12m52.LIZJ.getPlayModes(), c12m52.LIZJ.getUiLayout(), (ClientUIInfo) null, 24));
                            }
                        }
                    }
                    value.setLinkInitResult(c12m52.LIZJ);
                    c0c58LJIIL.LJIIJ = c12m52.LIZJ.getRtcExtInfo();
                    c0c58LJIIL.LJIIL = c12m52.LIZJ.getLiveCoreExtInfo();
                    c0c58LJIIL.LJIIZILJ = c12m52.LIZJ.getMultiLiveCoreInfo();
                    c0c58LJIIL.LJIILIIL = c12m52.LIZJ.getMultiRtcInfo();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C0CB7.LJLLILLLL(jCurrentTimeMillis2);
                    InteractLinkFullLinkMonitor.LJIIJ(str2, 0, c12m52.LIZJ.getScene(), c12m52.LIZJ, jCurrentTimeMillis2, c12m52.logId, "OneKeyOpenSceneAndPlayModeMethod");
                    ILinkInitResult iLinkInitResult = c12m52.LIZJ;
                    if (TextUtils.isEmpty(iLinkInitResult.getLinkMicIdStr())) {
                        c0c58LJIIL.LJFF = String.valueOf(iLinkInitResult.getLinkMicId());
                        c0c58LJIIL.LJ = String.valueOf(iLinkInitResult.getLinkMicId());
                    } else {
                        c0c58LJIIL.LJ = iLinkInitResult.getLinkMicIdStr();
                        c0c58LJIIL.LJFF = iLinkInitResult.getLinkMicIdStr();
                    }
                    c0c58LJIIL.LJIIIZ = iLinkInitResult.getVendor();
                    c0c58LJIIL.LJIIJ = iLinkInitResult.getRtcExtInfo();
                    if (C292570BSa.LIZ() != null) {
                        C292570BSa.LIZ().mh(32, "initV2_innerTools");
                    }
                    C0C7H.LJIIJ().LJIILL(2);
                    if (UserSetting.LIZIZ()) {
                        IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
                        if (iUserServiceV2 != null && (singleUpdateCurrentUser = iUserServiceV2.updateCurrentUser(null, "OneKeyOpenSceneAndPlayModeMethod")) != null) {
                            singleUpdateCurrentUser.subscribe(new LiveEmptyObserver());
                        }
                    } else {
                        ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().updateCurrentUser().subscribe(new LiveEmptyObserver());
                    }
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                    return Unit.INSTANCE;
                }
            }, 90), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.OneKeyOpenSceneAndPlayModeMethod$openTalkRoom$disp$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                    int i3;
                    Throwable th2 = th;
                    final int i4 = i2;
                    final int i5 = i;
                    if (i5 == 8) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    final C0C6W c0c6w = this;
                    final boolean z2 = z;
                    final Function1<Boolean, Unit> function12 = function1;
                    new C1417120ms7(i3, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.jsbridge.method.OneKeyOpenSceneAndPlayModeMethod$openTalkRoom$disp$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                            c0c6w.LJIIJ(i5, i4, z2, function12);
                            return Unit.INSTANCE;
                        }
                    }, AFLambdaS302S0000000_6.get$arr$(130)).LIZJ(th2);
                    this.b = false;
                    InteractLinkFullLinkMonitor.LJIIIZ(0, System.currentTimeMillis() - jCurrentTimeMillis, str2, str, th2);
                    return Unit.INSTANCE;
                }
            }, 90)), "subscribe(...)");
        }
    }
}
