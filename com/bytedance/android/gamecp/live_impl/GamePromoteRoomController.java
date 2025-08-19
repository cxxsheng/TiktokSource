package com.bytedance.android.gamecp.live_impl;

import X.AbstractC19830312ba;
import X.C06KZ;
import X.C0AED;
import X.C0UVK;
import X.C12IT;
import X.C1627510sLS;
import X.C183P;
import X.C19598611fJ;
import X.C19647111n8;
import X.C19647211n9;
import X.C19650211nd;
import X.C19650311ne;
import X.C19650511ng;
import X.C19692511uS;
import X.C19692911uW;
import X.C19699211vX;
import X.C19699911ve;
import X.C1EWE;
import X.C406870Fqc;
import X.C637502Ty;
import X.C646030PFm;
import X.C929920aCJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC19606011gV;
import X.InterfaceC19641011m9;
import X.InterfaceC19700111vg;
import X.InterfaceC19703311wC;
import X.InterfaceC2344361Gj1;
import X.InterfaceC919060Zun;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.toolbar.AnchorToolbarView;
import com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView;
import com.bytedance.android.gamecp.live_impl.toolbar.GameCpToolbarButton;
import com.bytedance.android.gamecp.live_impl.utils.CardDynamicReporter;
import com.bytedance.android.gamecp.live_impl.utils.GamePromoteCardMonitor;
import com.bytedance.android.gamecp.live_impl.utils.MessageUtils;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOpt;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOptV2;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GamePromoteRoomController extends C12IT implements C06KZ {
    public boolean A;
    public boolean B;
    public final CardDynamicReporter C;
    public final Lazy D;
    public final String g;
    public final String h;
    public final ILiveRoomControllerProvider.ProviderSource i;
    public final String j;
    public Disposable k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public int f5514m;
    public InterfaceC19700111vg n;
    public Disposable o;
    public C19699211vX p;
    public Disposable q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5515t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "GamePromoteRoomController";
    }

    public final boolean LJIIZILJ() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated ");
        sb.append(this.j);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GameCpToolbarButton LJIILJJIL() {
        AnchorToolbarView anchorToolbarView;
        boolean zIsAnchor = HostProxy.getHostService().getLiveService().isAnchor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("创建小手柄组件 ");
        sb.append(this.j);
        sb.append(" ,是否是主播：");
        sb.append(zIsAnchor);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        Context contextLJIIIZ = LJIIIZ();
        if (contextLJIIIZ == null) {
            return null;
        }
        if (!zIsAnchor) {
            if (!LJIIZILJ()) {
                LJIILL();
            }
            AudienceToolbarView audienceToolbarView = new AudienceToolbarView(contextLJIIIZ, this.h, this.i, this.g);
            IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler = this.d;
            anchorToolbarView = audienceToolbarView;
            if (iBaseLiveRoomFunctionHandler != null) {
                audienceToolbarView.LIZLLL(iBaseLiveRoomFunctionHandler);
                anchorToolbarView = audienceToolbarView;
            }
        } else {
            anchorToolbarView = new AnchorToolbarView(contextLJIIIZ, this.h, this.i, this.g);
        }
        this.l = anchorToolbarView;
        return new GameCpToolbarButton(contextLJIIIZ, anchorToolbarView, this.h, this.i, this.g);
    }

    public final void LJIJJLI() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        InterfaceC19700111vg interfaceC19700111vg = this.n;
        if (interfaceC19700111vg != null) {
            C19650511ng c19650511ng = RoomContext.g1;
            String str = this.g;
            String str2 = this.h;
            String strName = this.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            GameCPLogger.LIZJ("CardLoadOpt", "onSpecificWidgetLoadFinished");
            if (roomContextLIZIZ != null && (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) != null && interfaceC1162204ZtHl1.getValue().booleanValue()) {
                interfaceC19700111vg.LJIILJJIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GamePromoteCardV2: ");
                sb.append(interfaceC19700111vg.getView().hashCode());
                GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
                interfaceC19700111vg.LJIILL().LJ().LIZLLL(Boolean.TRUE);
                InterfaceC2344361Gj1 interfaceC2344361Gj1LJIIJ = LJIIJ();
                if (interfaceC2344361Gj1LJIIJ != null) {
                    interfaceC2344361Gj1LJIIJ.requestShow(interfaceC19700111vg);
                }
                this.A = true;
            }
        }
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        Bundle extra;
        IRoomState iRoomStateLJI;
        Bundle extra2;
        Bundle bundle;
        C19699211vX c19699211vX;
        InterfaceC1162204Zt<Bundle> interfaceC1162204ZtCl1;
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
        IRoomState iRoomStateLJI2 = LJI();
        if (iRoomStateLJI2 != null && (extra = iRoomStateLJI2.getExtra()) != null && !extra.getBoolean("EXTRA_BOOL_SLIDED_IN_VIEW_PAGER") && (iRoomStateLJI = LJI()) != null && (extra2 = iRoomStateLJI.getExtra()) != null && (bundle = extra2.getBundle("game_promote_enter_room")) != null && (c19699211vX = this.p) != null && (interfaceC1162204ZtCl1 = c19699211vX.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(bundle);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" onEnterRoomPrepared,");
        sb.append(LJI());
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" onExitRoom");
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        this.r = true;
        this.f5515t = false;
        String roomId = this.g;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("exit room roomId= ");
        sb2.append(roomId);
        C1EWE.LIZIZ(4, "game-promote-backend", StringBuilderCache.release(sb2));
        PromoteCardLoadOpt promoteCardLoadOptRemove = PromoteCardLoadOpt.LJIIIIZZ.remove(roomId);
        if (promoteCardLoadOptRemove != null) {
            promoteCardLoadOptRemove.LIZLLL = null;
            promoteCardLoadOptRemove.LIZJ.clear();
            promoteCardLoadOptRemove.LJII = null;
        }
        C19699211vX c19699211vX = this.p;
        if (c19699211vX != null) {
            c19699211vX.V = this.r;
            if (!this.s) {
                c19699211vX.W = "leave_live";
                c19699211vX.f3993X = true;
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJIJIIJIL(c19699211vX.Zk1());
            }
        }
        LJIJJ();
        LJIILIIL();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" onWidgetLoadFinished, all widget loaded,isLoadCardWidget=");
        sb.append(this.f5515t);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        if (GameCpTargetUtils.isSaaS()) {
            LJIJ(Boolean.FALSE);
        } else if (!C406870Fqc.LIZ.getValue().booleanValue()) {
            LJIJ(Boolean.FALSE);
        } else {
            if (this.f5515t) {
                return;
            }
            LJIJ(Boolean.FALSE);
        }
    }

    public final void LJIILIIL() {
        String strRelease;
        String roomId = this.g;
        String uniqueKey = this.h;
        ILiveRoomControllerProvider.ProviderSource source = this.i;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (C19650311ne.LIZIZ(source)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uniqueKey);
            sb.append('-');
            sb.append(source);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(roomId);
            sb2.append('-');
            sb2.append(source);
            strRelease = StringBuilderCache.release(sb2);
        }
        PromoteCardLoadOptV2 promoteCardLoadOptV2Remove = PromoteCardLoadOptV2.LJI.remove(strRelease);
        if (promoteCardLoadOptV2Remove != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("clearData isCleard =");
            sb3.append(promoteCardLoadOptV2Remove.LIZLLL);
            sb3.append(' ');
            C1EWE.LIZIZ(4, "PromoteCardLoadOptV2", StringBuilderCache.release(sb3));
            if (!promoteCardLoadOptV2Remove.LIZLLL) {
                promoteCardLoadOptV2Remove.LIZLLL = true;
                promoteCardLoadOptV2Remove.LIZIZ = false;
                promoteCardLoadOptV2Remove.LIZJ = false;
                promoteCardLoadOptV2Remove.LJ = null;
                promoteCardLoadOptV2Remove.LJFF = null;
            }
        }
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("clearData ");
        sb4.append(this.j);
        sb4.append(' ');
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb4));
    }

    public final void LJIILL() {
        String str;
        String str2;
        Room roomLIZJ;
        LiveToolbarData toolbarData;
        List<ToolbarComponentData> toolbarDataList;
        if (!this.u) {
            return;
        }
        this.u = false;
        C19650511ng c19650511ng = RoomContext.g1;
        String str3 = this.g;
        String str4 = this.h;
        String strName = this.i.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str3, str4, strName);
        if (roomContextLIZIZ != null) {
            if (!roomContextLIZIZ.E) {
                return;
            }
            roomContextLIZIZ.E = false;
            if (roomContextLIZIZ.B) {
                return;
            }
        }
        C0AED c0aedLJII = C19650211nd.LJII(this.g, this.h, this.i.name());
        if (c0aedLJII == null || (str = c0aedLJII.c) == null) {
            str = "";
        }
        Boolean boolValueOf = null;
        if (roomContextLIZIZ != null) {
            str2 = roomContextLIZIZ.C;
        } else {
            str2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str2, "live");
        if (!zAreEqual) {
            if (C19650311ne.LIZIZ(this.i)) {
                roomLIZJ = HostProxy.getHostService().getLiveService().LJJJJZ(Long.parseLong(this.g), this.h, this.i.name());
            } else {
                roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            }
            if (roomLIZJ != null && (toolbarData = roomLIZJ.getToolbarData()) != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
                for (Object obj : toolbarDataList) {
                    if (((ToolbarComponentData) obj).getId() == 5) {
                        if (obj == null) {
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (roomContextLIZIZ != null) {
            boolValueOf = Boolean.valueOf(roomContextLIZIZ.B);
        }
        C19692511uS.LIZ(str, zAreEqual, boolValueOf, this.i);
        this.v = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" createToolbarButton->doReportIconNeedShowIfNeed 上报埋点 need_show gameId=");
        sb.append(str);
        sb.append(", isFromIm=");
        sb.append(zAreEqual);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
    }

    public final void LJIILLIIL() {
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.g;
        String str2 = this.h;
        String strName = this.i.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.j);
            sb.append(" initRoomContextCheckDisposable if-> roomContext==null");
            C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
            Pair pairLIZ = C183P.LIZ(new ALambdaS870S0100000_39(this, 156));
            ((RoomContext) pairLIZ.getFirst()).d = (Disposable) pairLIZ.getSecond();
            this.q = (Disposable) pairLIZ.getSecond();
            if (UtilsKt.LIZIZ(this.h)) {
                RoomContext roomContext = (RoomContext) pairLIZ.getFirst();
                String str3 = this.h;
                roomContext.getClass();
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                roomContext.l = str3;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.j);
            sb2.append(" initRoomContext");
            C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb2));
            return;
        }
        if (this.q == null) {
            this.q = roomContextLIZIZ.d;
        }
        if (UtilsKt.LIZIZ(this.h)) {
            String str4 = this.h;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            roomContextLIZIZ.l = str4;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.j);
        sb3.append(" initRoomContextCheckDisposable else-> roomContext=");
        sb3.append(roomContextLIZIZ);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb3));
    }

    public final void LJIJJ() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        GameIntroduceCardItem value;
        String str;
        IntroduceShowType introduceShowType;
        String type;
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl1;
        if (C929920aCJ.LIZ.getValue().LIZ()) {
            C19650511ng c19650511ng = RoomContext.g1;
            String str2 = this.g;
            String str3 = this.h;
            String strName = this.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str2, str3, strName);
            int i = 0;
            if ((roomContextLIZIZ != null && roomContextLIZIZ.isCleared()) || HostProxy.getHostService().getLiveService().isAnchor()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportIntroduceCardCancelEvent：start-->");
            IntroduceShowType introduceShowType2 = null;
            if (roomContextLIZIZ != null) {
                boolValueOf = Boolean.valueOf(roomContextLIZIZ.e);
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(" will_show-->");
            if (roomContextLIZIZ != null) {
                boolValueOf2 = Boolean.valueOf(roomContextLIZIZ.f);
            } else {
                boolValueOf2 = null;
            }
            sb.append(boolValueOf2);
            sb.append(" cancel-->");
            if (roomContextLIZIZ != null) {
                boolValueOf3 = Boolean.valueOf(roomContextLIZIZ.h);
            } else {
                boolValueOf3 = null;
            }
            sb.append(boolValueOf3);
            sb.append(" end-->");
            if (roomContextLIZIZ != null) {
                boolValueOf4 = Boolean.valueOf(roomContextLIZIZ.i);
            } else {
                boolValueOf4 = null;
            }
            sb.append(boolValueOf4);
            GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
            C19699211vX c19699211vX = this.p;
            if (c19699211vX != null && (interfaceC1162204ZtFl1 = c19699211vX.fl1()) != null) {
                value = interfaceC1162204ZtFl1.getValue();
            } else {
                value = null;
            }
            if (roomContextLIZIZ == null || !roomContextLIZIZ.e || roomContextLIZIZ.f || roomContextLIZIZ.h || roomContextLIZIZ.g) {
                return;
            }
            if (value != null) {
                introduceShowType2 = value.g;
            }
            if (introduceShowType2 == IntroduceShowType.AUTO) {
                return;
            }
            C19699211vX c19699211vX2 = this.p;
            String str4 = "";
            if (c19699211vX2 == null || (str = c19699211vX2.r) == null) {
                str = "";
            }
            if (value != null) {
                i = value.e;
            }
            if (value != null && (introduceShowType = value.g) != null && (type = introduceShowType.getType()) != null) {
                str4 = type;
            }
            GamePromoteCardMonitor.LIZ(str, i, "enter", str4, GamePromoteCardMonitor.Status.CANCEL_V2, "user_exit_room_status_exception", -1, "", "", "", this.i, "", "");
            roomContextLIZIZ.h = true;
            GameCPLogger.LIZJ("CardLoadOpt", "reportIntroduceCardCancelEvent：user_exit_room_status_exception");
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() {
        ILiveMergeRoomController.DefaultImpls.onCreate(this);
        this.r = false;
        this.s = false;
        C19647211n9 c19647211n9 = C19699211vX.P0;
        String str = this.g;
        String str2 = this.h;
        c19647211n9.getClass();
        String strLIZ = C19647211n9.LIZ(str, str2);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(strLIZ);
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
        this.p = c19699211vX;
        if (c19699211vX == null) {
            Pair pairLIZ = C183P.LIZ(new ALambdaS132S1000000_39(strLIZ, 9));
            C19699211vX c19699211vX2 = (C19699211vX) pairLIZ.getFirst();
            this.p = c19699211vX2;
            if (c19699211vX2 != null) {
                c19699211vX2.h = (Disposable) pairLIZ.getSecond();
            }
            this.o = (Disposable) pairLIZ.getSecond();
        } else {
            this.o = c19699211vX.h;
        }
        C19699211vX c19699211vX3 = this.p;
        if (c19699211vX3 != null) {
            c19699211vX3.V = this.r;
        }
        C1EWE.LIZIZ(4, "game-promote-controller", this.j + " initGamePromoteContext,store_key=" + strLIZ + ",dataContext=" + this.p);
        LJIILLIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate  ");
        sb.append(this.j);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        System.currentTimeMillis();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onPause() {
        Boolean boolValueOf;
        IRoomState iRoomStateLJI;
        IGameCPService iGameCPService;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyGl1;
        this.z = false;
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.g;
        String str2 = this.h;
        String strName = this.i.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null && (interfaceC1162704ZyGl1 = roomContextLIZIZ.gl1()) != null) {
            interfaceC1162704ZyGl1.setValue(Boolean.FALSE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause ");
        sb.append(this.j);
        sb.append(',');
        if (roomContextLIZIZ != null) {
            boolValueOf = Boolean.valueOf(roomContextLIZIZ.b);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(',');
        sb.append(LJIIIIZZ());
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        if (LJIIIIZZ() && C19650311ne.LIZIZ(this.i) && (iRoomStateLJI = LJI()) != null && iRoomStateLJI.isGameRoom() && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null) {
            iGameCPService.m(this.g, this.h, this.i.name());
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onResume() {
        Boolean boolValueOf;
        IRoomState iRoomStateLJI;
        Context contextLJIIIZ;
        IGameCPService iGameCPService;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyGl1;
        this.z = true;
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.g;
        String str2 = this.h;
        String strName = this.i.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null && (interfaceC1162704ZyGl1 = roomContextLIZIZ.gl1()) != null) {
            interfaceC1162704ZyGl1.setValue(Boolean.TRUE);
        }
        if (LJIIIIZZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume ");
            sb.append(this.j);
            sb.append(',');
            IRoomState iRoomStateLJI2 = LJI();
            if (iRoomStateLJI2 != null) {
                boolValueOf = Boolean.valueOf(iRoomStateLJI2.isGameRoom());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
            C19699911ve c19699911ve = C19699911ve.LIZIZ;
            String roomId = this.g;
            String uniqueKey = this.h;
            ILiveRoomControllerProvider.ProviderSource source = this.i;
            c19699911ve.getClass();
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(source, "source");
            if (!Intrinsics.areEqual(C19699911ve.LIZJ, roomId) || !Intrinsics.areEqual(C19699911ve.LIZLLL, uniqueKey) || C19699911ve.LJ != source) {
                C19699911ve.LIZJ = roomId;
                C19699911ve.LIZLLL = uniqueKey;
                C19699911ve.LJ = source;
            }
            if (LJIIJJI() && C19650311ne.LIZIZ(this.i) && (iRoomStateLJI = LJI()) != null && iRoomStateLJI.isGameRoom() && (contextLJIIIZ = LJIIIZ()) != null && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null) {
                iGameCPService.d(contextLJIIIZ, this.g, this.h, this.i.name());
            }
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        boolean hasSHow;
        AudienceToolbarView audienceToolbarView;
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        InterfaceC19700111vg interfaceC19700111vg = this.n;
        if (interfaceC19700111vg != null) {
            interfaceC19700111vg.LJFF();
        }
        this.n = null;
        this.f5515t = false;
        this.w = false;
        this.A = false;
        this.y = false;
        this.B = false;
        this.x = false;
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.g;
        String str2 = this.h;
        String strName = this.i.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null) {
            roomContextLIZIZ.y = 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy ");
        sb.append(this.j);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        if (this.r || this.s || HostProxy.getHostService().getLiveService().isAnchor()) {
            long timeStamp = HostProxy.getHostService().getLiveService().getTimeStamp("enter_room", "start") + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis());
            View view = this.l;
            if ((view instanceof AudienceToolbarView) && (audienceToolbarView = (AudienceToolbarView) view) != null) {
                hasSHow = audienceToolbarView.getHasSHow();
            } else {
                hasSHow = false;
            }
            if (!this.C.LIZJ && hasSHow) {
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJII("dygame_tech_explain_dynamic_jsb_invoke", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "cancel"), TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - timeStamp))));
            }
            LJIILIIL();
            if (GameCpTargetUtils.isSaaS()) {
                C19699911ve c19699911ve = C19699911ve.LIZIZ;
                String roomId = this.g;
                String uniqueKey = this.h;
                ILiveRoomControllerProvider.ProviderSource source = this.i;
                c19699911ve.getClass();
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                Intrinsics.checkNotNullParameter(source, "source");
                c19699911ve.substituteClearLiveRoomController(roomId, uniqueKey, source);
            }
            this.v = false;
        }
        if (C19650311ne.LIZIZ(this.i)) {
            InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
            if (interfaceC19641011m9 != null) {
                interfaceC19641011m9.clearHybridCard(this.g, this.h, this.i.name());
            }
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLZLLLL(this.g, this.h, this.i.name());
            }
        }
        this.l = null;
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        super.LIZLLL(functionHandler);
        View view = this.l;
        if (view instanceof AudienceToolbarView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView");
            ((AudienceToolbarView) view).LIZLLL(functionHandler);
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.e = messageHandler;
        MessageUtils.injectMessage();
        messageHandler.LIZ(6001, this);
        messageHandler.LIZ(6003, this);
        messageHandler.LIZ(6004, this);
        messageHandler.LIZ(6005, this);
        messageHandler.LIZ(MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType(), this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("注入 toolbar 消息 ");
        sb.append(this.j);
        C1EWE.LIZIZ(4, "game-promote-message", StringBuilderCache.release(sb));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(state, "state");
        super.LJFF(state);
        if (this.w && !this.x) {
            C19650511ng c19650511ng = RoomContext.g1;
            String str = this.g;
            String str2 = this.h;
            String strName = this.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.w = HostProxy.getHostService().getLiveService().getTimeStamp("enter_room", "start") + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis());
                try {
                    jSONObjectOptJSONObject = new JSONObject(state.getExtra().getString("live.intent.extra.LIVE_JUMP_EXTRA")).optJSONObject("gamecp_context");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.gam85", "parseJumpExtra", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    jSONObjectOptJSONObject = null;
                }
                roomContextLIZIZ.f5517O = jSONObjectOptJSONObject;
            }
            this.x = true;
        }
    }

    public final void LJIJI(ToolBarControlMessage toolBarControlMessage) {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objLJFF = C637502Ty.LJFF(toolBarControlMessage.extraData, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sd
        }.getType());
        if (objLJFF == null) {
            objLJFF = new LinkedHashMap();
        }
        linkedHashMap.put("uniqueKey", this.h);
        boolean z2 = false;
        if (toolBarControlMessage.eventType == 1) {
            z = true;
        } else {
            z = false;
        }
        linkedHashMap.put("visibleStatus", Boolean.valueOf(z));
        linkedHashMap.put("isFromIM", Boolean.TRUE);
        if (toolBarControlMessage.opType == 1) {
            z2 = true;
        }
        linkedHashMap.put("isMore", Boolean.valueOf(z2));
        linkedHashMap.put("toolbarData", objLJFF);
        InterfaceC19700111vg interfaceC19700111vg = this.n;
        if (interfaceC19700111vg != null) {
            interfaceC19700111vg.LIZ(linkedHashMap);
        }
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, widgetClassName);
        if (!C406870Fqc.LIZ.getValue().booleanValue() || !Intrinsics.areEqual(widgetClassName, "3")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" onSpecificWidgetLoadFinished widgetClassName=");
        sb.append(widgetClassName);
        sb.append(" matched");
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        if (!LJIIZILJ()) {
            LJIJ(Boolean.FALSE);
        } else {
            LJIJJLI();
        }
        this.B = true;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.android.gamecp.live_impl.toolbar.GameCpToolbarButton] */
    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) throws JSONException {
        InterfaceC19700111vg interfaceC19700111vg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        ITrackService iTrackServiceLLLILZ;
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LIZIZ(handler);
        boolean z = true;
        this.w = true;
        this.u = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHandlerAttached ");
        sb.append(this.j);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (LJIIZILJ() && this.i != ILiveRoomControllerProvider.ProviderSource.PREVIEW && LJIIJJI()) {
            if (this.l != null) {
                return;
            }
            objectRef.element = LJIILJJIL();
            View view = this.l;
            if (view != null) {
                IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                if (iGameCPService != null) {
                    iTrackServiceLLLILZ = iGameCPService.LLLILZ();
                } else {
                    iTrackServiceLLLILZ = null;
                }
                C19647111n8.LIZ(view, iTrackServiceLLLILZ, false, this.g, this.h, this.i);
            }
            LJIJ(Boolean.TRUE);
            if (this.B) {
                LJIJJLI();
            }
            C19650511ng c19650511ng = RoomContext.g1;
            String str = this.g;
            String str2 = this.h;
            String strName = this.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            if (roomContextLIZIZ == null || (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) == null || !interfaceC1162204ZtHl1.getValue().booleanValue()) {
                z = false;
            }
            if (this.y && !z && (interfaceC19700111vg = this.n) != null) {
                interfaceC19700111vg.LJIILLIIL();
            }
            GameCPLogger.LIZJ("CardLoadOpt", "onPlaceHolderWidgetReady");
        }
        handler.LJI(NewToolbarButtonConstants.GamePromote.LJ, new ToolbarComponentCheckInterface() { // from class: com.bytedance.android.gamecp.live_impl.GamePromoteRoomController$onViewHandlerAttached$2
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                String str3;
                Object obj;
                String string;
                JSONObject jSONObject;
                Iterator<String> itKeys;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                this.LIZ.getClass();
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(model.getComponentExtra()).optJSONArray("game_info");
                    String str4 = "";
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray(new JSONObject(model.getComponentExtra()).optString("game_info", ""));
                    }
                    if (jSONArrayOptJSONArray.length() >= 0) {
                        final LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Object obj2 = jSONArrayOptJSONArray.get(0);
                        if ((obj2 instanceof JSONObject) && (jSONObject = (JSONObject) obj2) != null && (itKeys = jSONObject.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                linkedHashMap.put(next, jSONObject.get(next).toString());
                            }
                        }
                        Map<String, Object> adLogExtra = HostProxy.getHostService().getLogService().getAdLogExtra();
                        if (adLogExtra != null && (obj = adLogExtra.get("creativeId")) != null && (string = obj.toString()) != null) {
                            str4 = string;
                        }
                        if (str4.length() == 0) {
                            str3 = "0";
                        } else {
                            str3 = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_ad", str3);
                        if (model.getSource() == 1) {
                            if (new SettingKey<C0UVK>() { // from class: X.11w5
                                {
                                    new C0UVK(false, false);
                                    new C0UVK(false, false);
                                }
                            }.getValue(new InterfaceC919060Zun() { // from class: X.0Zuq
                                @Override // X.InterfaceC919060Zun
                                public final Map<String, String> get() {
                                    return linkedHashMap;
                                }
                            }).LIZ()) {
                                C1EWE.LIZIZ(4, "game-promote-controller", "屏蔽中途挂载的小手柄");
                                return false;
                            }
                        } else if (new SettingKey<C0UVK>() { // from class: X.11w5
                            {
                                new C0UVK(false, false);
                                new C0UVK(false, false);
                            }
                        }.getValue(new InterfaceC919060Zun() { // from class: X.0Zuq
                            @Override // X.InterfaceC919060Zun
                            public final Map<String, String> get() {
                                return linkedHashMap;
                            }
                        }).LIZJ()) {
                            C1EWE.LIZIZ(4, "game-promote-controller", "屏蔽进房挂载的小手柄");
                            return false;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.gam85", "canShowToolbar", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (C19692911uW.LIZ.getValue().LIZJ() == 0) {
                    return false;
                }
                if (model.getSource() == 1) {
                    String componentExtra = model.getComponentExtra();
                    if (this.LIZ.f5514m == 2 || componentExtra.length() == 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("messageEventType =");
                        sb2.append(this.LIZ.f5514m);
                        sb2.append(" is DOWN 事件 ");
                        sb2.append(this.LIZ.j);
                        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb2));
                        return false;
                    }
                }
                ALambdaS158S0400000_39 aLambdaS158S0400000_39 = new ALambdaS158S0400000_39((Ref.ObjectRef) objectRef, (Ref.ObjectRef<AbstractC19830312ba>) model, (ToolbarMatchInterface) this.LIZ, (GamePromoteRoomController) loadButton, (Function0<Unit>) 3);
                if (this.LIZ.i == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
                    InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                    if (interfaceC19606011gV != null && interfaceC19606011gV.isPreviewMergeInteract()) {
                        aLambdaS158S0400000_39.invoke();
                    }
                    return true;
                }
                aLambdaS158S0400000_39.invoke();
                return true;
            }
        });
    }

    public final void LJIJ(Boolean bool) {
        InterfaceC19700111vg interfaceC19700111vg;
        String str;
        InterfaceC2344361Gj1 interfaceC2344361Gj1LJIIJ;
        IRoomState iRoomStateLJI;
        Map<String, String> adLiveParams;
        boolean zLJIIJJI = LJIIJJI();
        boolean zLJIIL = LJIIL();
        boolean zLJIIIIZZ = LJIIIIZZ();
        if (!zLJIIJJI || !zLJIIL || (!zLJIIIIZZ && !LJIIZILJ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.j);
            sb.append(" onPlaceHolderWidgetReady 状态非法 ,isContextAttached=");
            sb.append(zLJIIJJI);
            sb.append(", isViewHandlerAttached=");
            sb.append(zLJIIL);
            sb.append(",isRoomStateAttached=");
            sb.append(zLJIIIIZZ);
            C1EWE.LIZIZ(6, "game-promote-controller", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.j);
        sb2.append(" onPlaceHolderWidgetReady");
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb2));
        if (!HostProxy.getHostService().getLiveService().isAnchor()) {
            C19699211vX c19699211vX = this.p;
            if (c19699211vX != null) {
                c19699211vX.D = SystemClock.elapsedRealtime();
            }
            C19692911uW c19692911uW = C19692911uW.LIZ;
            if (c19692911uW.getValue().LIZ() != 0 && c19692911uW.getValue().LIZJ() != 0) {
                if (!LJIIIIZZ() && !LJIIZILJ()) {
                    return;
                }
                if (C406870Fqc.LIZ.getValue().booleanValue()) {
                    if (this.f5515t) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.j);
                        sb3.append(" loadBottomRightWidget isLoadCardWidget=true");
                        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb3));
                        return;
                    }
                    this.f5515t = true;
                }
                C19699211vX c19699211vX2 = this.p;
                if (c19699211vX2 != null) {
                    if (LJIIZILJ() || (iRoomStateLJI = LJI()) == null || (adLiveParams = iRoomStateLJI.getAdLiveParams()) == null || (str = adLiveParams.get("is_auto_download")) == null) {
                        str = "false";
                    }
                    Context contextLJIIIZ = LJIIIZ();
                    if (contextLJIIIZ != null && (interfaceC2344361Gj1LJIIJ = LJIIJ()) != null) {
                        if (C19598611fJ.LIZ.getValue().booleanValue()) {
                            this.n = new GamePromoteCardWidgetV2(contextLJIIIZ, c19699211vX2, interfaceC2344361Gj1LJIIJ, str, this.g, this.h, this.i);
                        } else {
                            this.n = new GamePromoteCardWidget(contextLJIIIZ, c19699211vX2, interfaceC2344361Gj1LJIIJ, str, this.g, this.h, this.i);
                        }
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.j);
                sb4.append(" loadBottomRightWidget gamePromoteWidget = ");
                sb4.append(this.n);
                sb4.append(",dataContext=");
                sb4.append(this.p);
                C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb4));
                if (this.i == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
                    InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                    if (interfaceC19606011gV == null || !interfaceC19606011gV.isPreviewMergeInteract() || (interfaceC19700111vg = this.n) == null) {
                        return;
                    }
                    interfaceC19700111vg.LJIIL(bool);
                    return;
                }
                InterfaceC19700111vg interfaceC19700111vg2 = this.n;
                if (interfaceC19700111vg2 == null) {
                    return;
                }
                interfaceC19700111vg2.LJIIL(bool);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(2:92|(5:94|(3:97|(2:189|99)(1:190)|95)|188|101|100)(2:101|100))|(2:182|103)|(1:119)(9:109|(0)(1:117)|118|178|121|(3:(1:127)(1:126)|128|(1:138))|139|144|(1:146))|120|118|178|121|(0)|139|144|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0369, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x036c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.b.a.g.liv8.gam85", "otoo2con10me", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r5 = kotlin.ResultKt.createFailure(r10);
        kotlin.Result.m1866constructorimpl(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0407  */
    @Override // X.C06KZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.GamePromoteRoomController.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        super.LJII(context, iRoomState);
        C1EWE.LIZIZ(4, "game-promote-controller", "GamePromoteRoomController onLiveFinished");
        this.s = true;
        C19699211vX c19699211vX = this.p;
        if (c19699211vX != null) {
            c19699211vX.W = "anchor_close_live";
            c19699211vX.f3993X = true;
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJIJIIJIL(c19699211vX.Zk1());
        }
        LJIJJ();
        LJIILIIL();
    }

    public GamePromoteRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.g = roomId;
        this.h = uniqueKey;
        this.i = source;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uniqueKey);
        sb.append('-');
        sb.append(source);
        String strRelease = StringBuilderCache.release(sb);
        this.j = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init  ");
        sb2.append(strRelease);
        C1EWE.LIZIZ(4, "game-promote-controller", StringBuilderCache.release(sb2));
        this.C = new CardDynamicReporter(roomId, uniqueKey);
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(130));
    }

    public final void LJIL(GameIntroduceCardItem info, String updateFrom, boolean z) {
        String simpleName;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(updateFrom, "updateFrom");
        InterfaceC19700111vg interfaceC19700111vg = this.n;
        if (interfaceC19700111vg instanceof GamePromoteCardWidgetV2) {
            Intrinsics.checkNotNull(interfaceC19700111vg, "null cannot be cast to non-null type com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2");
            GamePromoteCardWidgetV2 gamePromoteCardWidgetV2 = (GamePromoteCardWidgetV2) interfaceC19700111vg;
            gamePromoteCardWidgetV2.getClass();
            String str = info.z;
            if (str == null) {
                str = "";
            }
            GamePromoteCardMonitor.LIZ(str, info.e, "live", info.g.getType(), GamePromoteCardMonitor.Status.START, "", -1, "", "", "", gamePromoteCardWidgetV2.g, "", "");
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                HashMap map = new HashMap();
                map.put("status", "tech start");
                map.put("from", "jsb");
                map.put("show_type", info.g.getType());
                map.put("introduce_type", String.valueOf(info.e));
                interfaceC19606011gV.reportFullLinkEvent(map);
            }
            CardAnimationControllerPreView.LJIJJ(gamePromoteCardWidgetV2.n, info, updateFrom, Boolean.valueOf(z), "jsb", 16);
            return;
        }
        CardDynamicReporter cardDynamicReporter = this.C;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("status", "widget error");
        map2.put("from", "jsb");
        InterfaceC19700111vg interfaceC19700111vg2 = this.n;
        if (interfaceC19700111vg2 == null) {
            simpleName = "widget is null";
        } else {
            simpleName = interfaceC19700111vg2.getClass().getSimpleName();
        }
        map2.put(MiPushCommandMessage.KEY_REASON, simpleName);
        cardDynamicReporter.LIZ(map2);
    }
}
