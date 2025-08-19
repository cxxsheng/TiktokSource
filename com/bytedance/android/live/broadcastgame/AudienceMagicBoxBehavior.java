package com.bytedance.android.live.broadcastgame;

import X.AbstractC1478190oSc;
import X.C04YG;
import X.C07Y1;
import X.C0CHE;
import X.C0CHH;
import X.C12M5;
import X.C1464410o6O;
import X.C1465310o7q;
import X.C1465630o8M;
import X.C1465830o8g;
import X.C1465950o8s;
import X.C1468340oCj;
import X.C1468480oCx;
import X.C1486650ogG;
import X.C1637570sbg;
import X.C1859907Ac;
import X.C1929207aJ;
import X.C1929307aK;
import X.C1931207ad;
import X.C1940807cB;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1460850o0e;
import X.InterfaceC1465700o8T;
import X.InterfaceC1702406ep;
import X.InterfaceC1808906w0;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.opengame.network.AudienceGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.livesdk.message.model.AudienceEntranceInfo;
import com.bytedance.android.livesdk.message.model.OpenPlatformAudienceEntranceMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS19S0300100_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS7S0400100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceMagicBoxBehavior implements InterfaceC1465700o8T, OnMessageListener {
    public final Context a;
    public final DataCenter b;
    public Room c;
    public IMessageManager d;
    public C1465830o8g e;
    public final CompositeDisposable f;
    public AbstractC1478190oSc g;
    public Disposable h;
    public Function1<? super C1465830o8g, Unit> i;
    public long j;

    public final C1465630o8M LIZJ() {
        return new C1465630o8M(this.c, "audience", 12);
    }

    public final void LJ() {
        this.h = RxBus.LIZJ().LIZIZ(C1859907Ac.class).subscribe(new AConsumerS117S0100000_30((Function1) new AudienceMagicBoxBehavior$registerShowPanelEvent$1(this), 228), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 228));
    }

    @Override // X.InterfaceC1465700o8T
    public final void onDestroy() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.c = null;
        this.e = null;
        AbstractC1478190oSc abstractC1478190oSc = this.g;
        if (abstractC1478190oSc != null) {
            abstractC1478190oSc.LJFF();
        }
        this.g = null;
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJI(this.b, C1931207ad.LJ);
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.d = null;
    }

    public final void LJFF() {
        String value;
        String str;
        Object objCreateFailure;
        String string;
        C1465310o7q.LJFF("MagicBoxBehavior", "show magic box lynx dialog");
        C1465830o8g c1465830o8g = this.e;
        if (((c1465830o8g != null && (value = c1465830o8g.LJJII) != null && value.length() != 0) || (value = C1465950o8s.LIZ.getValue()) != null) && value.length() != 0 && this.e != null) {
            C07Y1 c07y1 = new C07Y1(value);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            C1465830o8g c1465830o8g2 = this.e;
            String str2 = "";
            if (c1465830o8g2 == null || (str = c1465830o8g2.LIZ) == null) {
                str = "";
            }
            c07y1LIZLLL.LIZIZ("mini_app_id", str);
            C1465830o8g c1465830o8g3 = this.e;
            if (c1465830o8g3 != null && c1465830o8g3.LJJIFFI) {
                InterfaceC1460850o0e revenueLinkDataHolder = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevenueLinkDataHolder();
                if (revenueLinkDataHolder != null && (string = Long.valueOf(revenueLinkDataHolder.getChannelId()).toString()) != null) {
                    str2 = string;
                }
                c07y1LIZLLL.LIZIZ("channel_id", str2);
            }
            try {
                objCreateFailure = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(this.a, c07y1.LIZJ(), new CommonLifecycle() { // from class: X.0oCO
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final boolean onFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("show magic box lynx dialog failed, errorCode: ");
                        sb.append(i);
                        sb.append(", errorMesage: ");
                        sb.append(errorMessage);
                        C1465310o7q.LJ("MagicBoxBehavior", StringBuilderCache.release(sb));
                        return super.onFallback(i, errorMessage);
                    }
                });
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.aud24", "smagboxpan", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Magic box lynx start failed, cause: ");
                sb.append(thM1869exceptionOrNullimpl.getCause());
                sb.append(", message: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C1465310o7q.LJ("MagicBoxBehavior", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("show magic box lynx dialog failed, entranceMessage: ");
        sb2.append(this.e);
        sb2.append(", url: ");
        sb2.append(value);
        C1465310o7q.LJ("MagicBoxBehavior", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1465700o8T
    public final void LIZ(Function1<? super C1465830o8g, Unit> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.i = receiver;
    }

    public final C1464410o6O LIZIZ(C1465830o8g c1465830o8g) {
        String str;
        String str2;
        if (c1465830o8g != null) {
            return new C1464410o6O(c1465830o8g.LIZ, c1465830o8g.LJIIIIZZ, c1465830o8g.LJII);
        }
        C1465830o8g c1465830o8g2 = this.e;
        String str3 = null;
        if (c1465830o8g2 != null) {
            str = c1465830o8g2.LIZ;
            str2 = c1465830o8g2.LJIIIIZZ;
            str3 = c1465830o8g2.LJII;
        } else {
            str = null;
            str2 = null;
        }
        return new C1464410o6O(str, str2, str3);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<AudienceEntranceInfo> list;
        AudienceEntranceInfo audienceEntranceInfo;
        C1465830o8g c1465830o8gLIZ;
        if ((iMessage instanceof OpenPlatformAudienceEntranceMessage) && (list = ((OpenPlatformAudienceEntranceMessage) iMessage).a) != null && (audienceEntranceInfo = (AudienceEntranceInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (c1465830o8gLIZ = C1468340oCj.LIZ(audienceEntranceInfo, 0)) != null && c1465830o8gLIZ.LJIIZILJ == 2 && 1 != 0) {
            LIZLLL(c1465830o8gLIZ, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPanelEvent(X.C1859907Ac r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onPanelEvent: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            X.C1465310o7q.LJFF(r1, r0)
            java.lang.String r0 = r7.LIZ
            java.lang.String r5 = "from_toolbar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            java.lang.String r4 = "from_temp_area"
            java.lang.String r3 = "from_mini_card"
            if (r0 != 0) goto L34
            java.lang.String r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L34
            java.lang.String r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L76
        L34:
            java.lang.String r2 = r7.LIZ
            int r1 = r2.hashCode()
            r0 = -1271529498(0xffffffffb435ffe6, float:-1.6950034E-7)
            if (r1 == r0) goto Lea
            r0 = -949931101(0xffffffffc76133a3, float:-57651.637)
            if (r1 == r0) goto Le0
            r0 = 214339523(0xcc68fc3, float:3.0593254E-31)
            if (r1 != r0) goto Lf4
            boolean r0 = r2.equals(r4)
            if (r0 == 0) goto Lf4
            java.lang.String r3 = "temp_area"
        L51:
            com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils r2 = com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LIZ
            X.0o8g r0 = r6.e
            X.0o6O r1 = r6.LIZIZ(r0)
            X.0o8M r0 = r6.LIZJ()
            r2.LJI(r1, r0, r3)
            X.0o8g r0 = r6.e
            r3 = 0
            if (r0 == 0) goto Lde
            long r0 = r0.LJFF
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L6b:
            X.0o8g r1 = r6.e
            if (r1 == 0) goto Ldc
            java.lang.String r0 = r1.LJIIIIZZ
            java.lang.String r3 = r1.LJIILIIL
        L73:
            X.C1460720o0R.LIZLLL(r2, r0, r3)
        L76:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto Lf8
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r3 = r0.user()
            android.content.Context r2 = r6.a
            com.bytedance.android.livesdk.user.MiddlewareLoginParams$Builder r1 = com.bytedance.android.livesdk.user.MiddlewareLoginParams.builder()
            r0 = 2131858541(0x7f11946d, float:1.9350873E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setMsg(r0)
            java.lang.String r0 = "open_platform"
            r1.setSource(r0)
            r0 = -1
            r1.setFromType(r0)
            com.bytedance.android.livesdk.user.MiddlewareLoginParams r0 = r1.build()
            io.reactivex.Observable r4 = r3.login(r2, r0)
            kotlin.jvm.internal.ALambdaS914S0100000_30 r1 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 509(0x1fd, float:7.13E-43)
            r1.<init>(r6, r0)
            Y.AConsumerS117S0100000_30 r3 = new Y.AConsumerS117S0100000_30
            r0 = 228(0xe4, float:3.2E-43)
            r3.<init>(r1, r0)
            r0 = 95
            kotlin.jvm.internal.AFLambdaS388S0000000_30 r2 = kotlin.jvm.internal.AFLambdaS388S0000000_30.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS388S0000000_30 r2 = (kotlin.jvm.internal.AFLambdaS388S0000000_30) r2
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 228(0xe4, float:3.2E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r6.f
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            return
        Ldc:
            r0 = r3
            goto L73
        Lde:
            r2 = r3
            goto L6b
        Le0:
            boolean r0 = r2.equals(r3)
            if (r0 == 0) goto Lf4
            java.lang.String r3 = "card"
            goto L51
        Lea:
            boolean r0 = r2.equals(r5)
            if (r0 == 0) goto Lf4
            java.lang.String r3 = "toolbar"
            goto L51
        Lf4:
            java.lang.String r3 = ""
            goto L51
        Lf8:
            r6.LJFF()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior.onPanelEvent(X.07Ac):void");
    }

    public AudienceMagicBoxBehavior(Context context, DataCenter dataCenter) {
        Room value;
        InterfaceC1702406ep<InterfaceC1808906w0> interfaceC1702406epVm1;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        InterfaceC1808906w0 value2 = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.c = value;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        this.d = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.OPEN_PLATFORM_AUDIENCE_ENTRANCE_MESSAGE.getIntType(), this);
        }
        this.f = new CompositeDisposable();
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epVm1 = roomContextLIZLLL2.Vm1()) != null) {
            value2 = interfaceC1702406epVm1.getValue();
        }
        if ((value2 instanceof InterfaceC1808906w0) && value2 != null) {
            value2.gh(new C1940807cB());
        }
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJ(dataCenter, C1931207ad.LJ, new ToolbarComponentCheckInterface() { // from class: X.0oCq
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                Object objCreateFailure;
                long roomId;
                Object objCreateFailure2;
                List<AudienceEntranceInfo> list;
                AudienceEntranceInfo audienceEntranceInfo;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                AudienceMagicBoxBehavior audienceMagicBoxBehavior = this.LIZ;
                audienceMagicBoxBehavior.getClass();
                String componentExtra = model.getComponentExtra();
                audienceMagicBoxBehavior.j = SystemClock.elapsedRealtime();
                int source = model.getSource();
                Object obj = null;
                if (source != 0) {
                    if (source == 1) {
                        OpenPlatformMonitorUtils.LIZ.LJIIIZ(audienceMagicBoxBehavior.LIZIZ(audienceMagicBoxBehavior.e), audienceMagicBoxBehavior.LIZJ(), false);
                        try {
                            OpenPlatformAudienceEntranceMessage openPlatformAudienceEntranceMessage = (OpenPlatformAudienceEntranceMessage) GsonHelper.get().fromJson(componentExtra, OpenPlatformAudienceEntranceMessage.class);
                            if (openPlatformAudienceEntranceMessage != null && (list = openPlatformAudienceEntranceMessage.a) != null && (audienceEntranceInfo = (AudienceEntranceInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                objCreateFailure2 = C1468340oCj.LIZ(audienceEntranceInfo, 0);
                            } else {
                                objCreateFailure2 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.aud24", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                            obj = objCreateFailure2;
                        }
                        C1465830o8g c1465830o8g = (C1465830o8g) obj;
                        if (c1465830o8g != null) {
                            audienceMagicBoxBehavior.LIZLLL(c1465830o8g, loadButton, stopLoadCallback);
                            return true;
                        }
                        C1465310o7q.LJIIJ("MagicBoxBehavior", "entrance message to open entrance message error");
                        return true;
                    }
                } else {
                    OpenPlatformMonitorUtils.LIZ.LJIIIZ(audienceMagicBoxBehavior.LIZIZ(audienceMagicBoxBehavior.e), audienceMagicBoxBehavior.LIZJ(), true);
                    try {
                        objCreateFailure = (List) GsonHelper.get().fromJson(componentExtra, new TypeToken<List<? extends C0C2R>>() { // from class: X.0oCu
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.l.bro2.aud24", "neereenti", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    List listEmptyList = (List) obj;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C0C2R c0c2r = (C0C2R) CollectionsKt___CollectionsKt.firstOrNull(listEmptyList);
                    if (c0c2r != null && ((c0c2r.LIZLLL() == 0 || c0c2r.LIZLLL() == 1) && c0c2r.LJ() != 4)) {
                        Room room2 = audienceMagicBoxBehavior.c;
                        if (room2 != null) {
                            roomId = room2.getRoomId();
                        } else {
                            roomId = 0;
                        }
                        ALambdaS253S0300000_30 aLambdaS253S0300000_30 = new ALambdaS253S0300000_30(audienceMagicBoxBehavior, (AudienceMagicBoxBehavior) loadButton, (Function0<Unit>) stopLoadCallback, (Function1<? super String, Unit>) 15);
                        AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(94);
                        C1465310o7q.LJFF("MagicBoxBehavior", "start request entrance_info...");
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Observable<C12M5<C263270ADi>> entranceInfo = ((OpenGameApi) LiveClient.get().getService(OpenGameApi.class)).getEntranceInfo(roomId);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        RxUtilKt.LIZIZ(entranceInfo.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS56S0100100_30(jElapsedRealtime, audienceMagicBoxBehavior, 14), 9)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30((Function1) aLambdaS253S0300000_30, (Function1<? super C1465830o8g, Unit>) audienceMagicBoxBehavior, (AudienceMagicBoxBehavior) aFLambdaS388S0000000_30, (Function1<? super Throwable, Unit>) 16), 228), new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30(jElapsedRealtime, (long) audienceMagicBoxBehavior, (AudienceMagicBoxBehavior) aFLambdaS388S0000000_30, (Function1<? super Throwable, Unit>) 5), 228)), audienceMagicBoxBehavior.f);
                        return true;
                    }
                }
                return true;
            }
        });
    }

    public final void LIZLLL(C1465830o8g c1465830o8g, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        boolean z;
        boolean z2;
        InterfaceC1162704Zy<C0CHE> interfaceC1162704ZyIl1;
        InterfaceC1162704Zy<C0CHE> interfaceC1162704ZyIl12;
        long roomId;
        InterfaceC1162704Zy<C0CHH> interfaceC1162704ZyCl1;
        C1465310o7q.LJFF("MagicBoxBehavior", "receive entrance msg from anchor, name: ", c1465830o8g.LJIIIIZZ, ", appId: ", c1465830o8g.LIZ, ", status: ", Integer.valueOf(c1465830o8g.LJIIZILJ));
        if (c1465830o8g.LJIIZILJ == 1) {
            z = true;
        } else {
            z = false;
        }
        String str = (String) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), "start"), "stop");
        if (c1465830o8g.LJIJJ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        OpenPlatformMonitorUtils openPlatformMonitorUtils = OpenPlatformMonitorUtils.LIZ;
        openPlatformMonitorUtils.LJIILIIL(LIZIZ(c1465830o8g), LIZJ(), z2, str, c1465830o8g.LJIJI);
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyCl1 = interactGameContextLIZJ.cl1()) != null) {
            String str2 = c1465830o8g.LIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            long j = c1465830o8g.LJFF;
            String str4 = c1465830o8g.LJIIIIZZ;
            if (str4 != null) {
                str3 = str4;
            }
            interfaceC1162704ZyCl1.setValue(new C0CHH(j, str2, str3, c1465830o8g.LJJIII, c1465830o8g.LJJIIJ));
        }
        if (c1465830o8g.LJIIZILJ == 1) {
            if (!LiveFlavorUtils.isDouyin) {
                C1465310o7q.LJFF("MagicBoxBehavior", "not support game type");
                if (function1 != null) {
                    function1.invoke("not support game type");
                    return;
                }
                return;
            }
            ALambdaS304S0300000_30 aLambdaS304S0300000_30 = new ALambdaS304S0300000_30(c1465830o8g, (C1465830o8g) this, (AudienceMagicBoxBehavior) function0, (Function0<Unit>) 3);
            this.e = c1465830o8g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive anchor message, need check visible: ");
            sb.append(c1465830o8g.LJIJI);
            C1465310o7q.LJFF("MagicBoxBehavior", StringBuilderCache.release(sb));
            if (c1465830o8g.LJIJI) {
                ALambdaS304S0300000_30 aLambdaS304S0300000_302 = new ALambdaS304S0300000_30((Function1) function1, (Function1<? super String, Unit>) c1465830o8g, (C1465830o8g) this, (AudienceMagicBoxBehavior) 2);
                C1465310o7q.LJFF("MagicBoxBehavior", "start check entrance visible");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) LiveClient.get().getService(AudienceGameNetApi.class);
                Room room = this.c;
                if (room != null) {
                    roomId = room.getRoomId();
                } else {
                    roomId = 0;
                }
                Observable<C12M5<C1468480oCx>> entranceVisiable = audienceGameNetApi.getEntranceVisiable(roomId, 1L, c1465830o8g.LJFF);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                RxUtilKt.LIZIZ(entranceVisiable.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS7S0400100_30(jElapsedRealtime, (long) c1465830o8g, (C1465830o8g) this, (AudienceMagicBoxBehavior) aLambdaS304S0300000_30, (Function0<Unit>) aLambdaS304S0300000_302, (Function0<Unit>) 1), 228), new AConsumerS117S0100000_30((Function1) new ALambdaS19S0300100_30(jElapsedRealtime, (long) this, (AudienceMagicBoxBehavior) c1465830o8g, (C1465830o8g) aLambdaS304S0300000_302, (Function0<Unit>) 1), 228)), this.f);
            } else {
                aLambdaS304S0300000_30.invoke();
            }
            C1929207aJ.w.getClass();
            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
            if (c1929207aJLIZ != null && (interfaceC1162704ZyIl12 = c1929207aJLIZ.il1()) != null) {
                interfaceC1162704ZyIl12.setValue(new C0CHE(c1465830o8g.LIZ, c1465830o8g.LJIIIIZZ, c1465830o8g.LJIIIZ));
                return;
            }
            return;
        }
        this.b.lambda$put$1("revenue_interact", Boolean.FALSE);
        Function1<? super C1465830o8g, Unit> function12 = this.i;
        if (function12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sonicPluginMessageReceiver");
            function12 = null;
        }
        function12.invoke(c1465830o8g);
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).clearCache();
        openPlatformMonitorUtils.LJII(LIZIZ(c1465830o8g), LIZJ());
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ2 = C1929307aK.LIZ();
        if (c1929207aJLIZ2 != null && (interfaceC1162704ZyIl1 = c1929207aJLIZ2.il1()) != null) {
            interfaceC1162704ZyIl1.setValue(null);
        }
        AbstractC1478190oSc abstractC1478190oSc = this.g;
        if (abstractC1478190oSc != null) {
            abstractC1478190oSc.LJFF();
        }
    }
}
