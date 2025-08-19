package com.bytedance.android.live.liveinteract.revenue.fight.dynamic;

import X.AbstractC307930BvQ;
import X.AbstractC307990BvW;
import X.C07Y1;
import X.C0C07;
import X.C0C5M;
import X.C0C5O;
import X.C0C6Q;
import X.C0CCE;
import X.C0Q1B;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C297460BeX;
import X.C297500Beb;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306630BtK;
import X.C306680BtP;
import X.C306860Bth;
import X.C307420Bub;
import X.C307460Buf;
import X.C307490Bui;
import X.C308320Bw3;
import X.C308360Bw7;
import X.C308370Bw8;
import X.C308380Bw9;
import X.C308390BwA;
import X.C308400BwB;
import X.C308410BwC;
import X.C308420BwD;
import X.C308450BwG;
import X.C308460BwH;
import X.C308500BwL;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC306620BtJ;
import X.InterfaceC308020BvZ;
import X.InterfaceC309410Bxo;
import X.InterfaceC314510CEk;
import X.InterfaceC668180Q2r;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightConstants;
import com.bytedance.android.live.liveinteract.plantform.api.LinkProfitApi;
import com.bytedance.android.live.liveinteract.plantform.utils.OpenPanelSource;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.fight.dialog.TeamFightApplyDialog;
import com.bytedance.android.live.liveinteract.revenue.fight.dialog.TeamFightInviteDialog;
import com.bytedance.android.live.liveinteract.revenue.fight.dialog.TeamFightWaitingDialog;
import com.bytedance.android.live.liveinteract.revenue.fight.dynamic.DynamicTeamFightWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IUpdateTeamfightTeamResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.TeamFightLynxConfig;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.message.model.ITeamFightBubbleGuideContent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS14S1101000_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class DynamicTeamFightWidget extends AbstractC307930BvQ implements InterfaceC306620BtJ, OnMessageListener, Observer<KVData> {
    public final SceneType a;
    public TeamFightContext b;
    public IMessageManager c;
    public final CompositeDisposable d;
    public String e;
    public ILinkMicTeamFightInfo f;
    public C308450BwG g;
    public C308360Bw7 h;
    public ILinkMicTeamFightFinishContent i;
    public long j;
    public boolean k;
    public boolean l;

    @Override // X.InterfaceC306620BtJ
    public final void I(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    public final boolean Ig(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC306620BtJ
    public final ILinkMicTeamFightInfo LLJLILLLLZIIL() {
        return this.f;
    }

    @Override // X.InterfaceC306620BtJ
    public final String LLZLLIL() {
        return C308500BwL.LIZIZ();
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        return isTeamFightShowing();
    }

    @Override // X.InterfaceC306620BtJ
    public final TeamFightContext LLJZIJLIL() {
        TeamFightContext teamFightContext = this.b;
        if (teamFightContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("teamFightContext");
            return null;
        }
        return teamFightContext;
    }

    public final IRoom getRoom() {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
    }

    @Override // X.InterfaceC306620BtJ
    public final C307460Buf Ce() {
        C307460Buf c307460BufLJIIJ;
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ == null || (c307460BufLJIIJ = c0c5oLJ.LJIIJ(7, null)) == null) {
            return new C307460Buf(IncompatibleTag.DEFAULT, -1, true, (String) null, 24);
        }
        return c307460BufLJIIJ;
    }

    @Override // X.InterfaceC306620BtJ
    public final boolean a() {
        Integer numValueOf;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.f;
        if (iLinkMicTeamFightInfo != null && (numValueOf = Integer.valueOf(iLinkMicTeamFightInfo.getFightStatus())) != null) {
            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC306620BtJ
    public final boolean a4() {
        Integer numValueOf;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.f;
        if (iLinkMicTeamFightInfo != null && (numValueOf = Integer.valueOf(iLinkMicTeamFightInfo.getFightStatus())) != null && numValueOf.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC306620BtJ
    public final boolean ce() {
        Integer numValueOf;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.f;
        if (iLinkMicTeamFightInfo != null && (numValueOf = Integer.valueOf(iLinkMicTeamFightInfo.getFightStatus())) != null && numValueOf.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC306620BtJ
    public final boolean f4() {
        Integer numValueOf;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.f;
        if (iLinkMicTeamFightInfo != null && (numValueOf = Integer.valueOf(iLinkMicTeamFightInfo.getFightStatus())) != null && numValueOf.intValue() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d2);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(7, strLJJIII);
    }

    @Override // X.InterfaceC306620BtJ
    public final boolean isTeamFightShowing() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) == null || !interfaceC314510CEkDynamicService.n5("team_fight")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC306620BtJ
    public final C306680BtP h() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.j;
        long j2 = jCurrentTimeMillis - j;
        long j3 = 0;
        if (j2 > 0 && j > 0) {
            j3 = 0 + (j2 / 1000);
        }
        TeamFightContext teamFightContext = this.b;
        if (teamFightContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("teamFightContext");
            teamFightContext = null;
        }
        return new C306680BtP(j3, C308500BwL.LIZJ(teamFightContext.al1().getValue().intValue()));
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
        return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(incompatibleTag, 5), new C307490Bui(incompatibleTag, 16, ""), new C307490Bui(incompatibleTag, 11, ""), new C307490Bui(incompatibleTag, 17, ""), new C307490Bui(incompatibleTag, 6, ""), new C307490Bui(incompatibleTag, 29, ""), new C307490Bui(IncompatibleTag.SCENE, 9, C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0f4, C1621630sBy.LJJIII(R.string.__res_0x7f119eb9))));
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        super.onDestroy();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.i2("team_fight");
        }
        this.dataCenter.removeObserver(this);
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (a() || a4()) {
            if (!isAnchor()) {
                C308500BwL.LIZ.LJFF();
            } else {
                isAnchor();
                C308500BwL.LJ(this.i);
            }
        }
        this.d.dispose();
        C308450BwG c308450BwG = this.g;
        if (c308450BwG != null) {
            C308460BwH c308460BwH = c308450BwG.LIZLLL;
            if (c308460BwH != null) {
                c308460BwH.LIZIZ("onDestroy");
                c308460BwH.n.dispose();
                c308460BwH.h.LIZJ();
            }
            c308450BwG.LIZLLL = null;
        }
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        super.onCreate();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.c = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        TeamFightConstants.TEAM_FIGHT_TOP_OFFSET = 14;
        Pair pairLIZ = C183P.LIZ(DynamicTeamFightWidget$initDataContext$pair$1.INSTANCE);
        TeamFightContext teamFightContext = (TeamFightContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) teamFightContext.c.LIZ(teamFightContext, TeamFightContext.k[0])).LIZLLL(this);
        teamFightContext.b = true;
        C183Q.LIZ(C0C6Q.class, teamFightContext);
        this.d.add((Disposable) pairLIZ.getSecond());
        this.b = teamFightContext;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.g = new C308450BwG(this, context, dataCenter);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.Z0("team_fight", new InterfaceC668180Q2r() { // from class: X.0Bw6
                /* JADX WARN: Removed duplicated region for block: B:103:0x0267 A[PHI: r1
                  0x0267: PHI (r1v23 X.0BzE) = (r1v22 X.0BzE), (r1v24 X.0BzE) binds: [B:102:0x0265, B:98:0x0254] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:144:0x032b  */
                /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x01e5 A[PHI: r13
                  0x01e5: PHI (r13v3 X.0BzE) = (r13v2 X.0BzE), (r13v4 X.0BzE) binds: [B:73:0x01e3, B:69:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC668180Q2r
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.google.gson.JsonObject r16) {
                    /*
                        Method dump skipped, instructions count: 895
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C308350Bw6.LIZ(com.google.gson.JsonObject):void");
                }
            });
        }
        AbstractC307990BvW abstractC307990BvWLJLLLL = getStore().LJLLLL(C306860Bth.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Btn
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                this.LIZ.getStore().onDestory();
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C297460BeX.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bek
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj == null) {
                    return;
                }
                C297510Bec c297510Bec = (C297510Bec) obj;
                if (!Intrinsics.areEqual(c297510Bec.LIZIZ, OpenPanelSource.LINK_PLAYMODE_PANEL.getValue())) {
                    C308500BwL.LJI(c297510Bec.LIZ, c297510Bec.LIZIZ);
                }
                this.LIZ.LLJLLIL(c297510Bec.LIZ);
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C297500Beb.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bel
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj == null) {
                    return;
                }
                C297510Bec c297510Bec = (C297510Bec) obj;
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIILZL(c297510Bec.LIZIZ);
                C308500BwL.LJI(c297510Bec.LIZ, c297510Bec.LIZIZ);
                this.LIZ.LLJLLIL(c297510Bec.LIZ);
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C308380Bw9.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bpx
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj == null) {
                    return;
                }
                C304550Bpy c304550Bpy = (C304550Bpy) obj;
                Context context2 = this.LIZ.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                DataCenter dataCenter2 = this.LIZ.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TeamFightApplyDialog(context2, dataCenter2, c304550Bpy.LIZ, String.valueOf(c304550Bpy.LIZIZ), c304550Bpy.LIZJ));
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C308390BwA.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bpv
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj == null) {
                    return;
                }
                Context context2 = this.LIZ.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TeamFightInviteDialog(context2, (C313120C9b) obj));
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C308400BwB.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bpu
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                Context context2 = this.LIZ.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                DataCenter dataCenter2 = this.LIZ.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TeamFightWaitingDialog(context2, dataCenter2));
            }
        });
        if (this.a == SceneType.SCENE_AUDIO_TALKROOM) {
            getStore().LJLLLL(C308410BwC.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bw5
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    Intrinsics.checkNotNullParameter(store, "store");
                    if (!this.LIZ.l) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.store.TalkRoomActions.CommonPlayModeViewAttachInfo");
                        C308470BwI c308470BwI = (C308470BwI) obj;
                        C308450BwG c308450BwG = this.LIZ.g;
                        if (c308450BwG != null) {
                            c308450BwG.LIZ(c308470BwI);
                        }
                        this.LIZ.l = true;
                    }
                }
            }).LJLLLL(C308420BwD.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bw4
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    C308460BwH c308460BwH;
                    Intrinsics.checkNotNullParameter(store, "store");
                    DynamicTeamFightWidget dynamicTeamFightWidget = this.LIZ;
                    dynamicTeamFightWidget.l = false;
                    C308450BwG c308450BwG = dynamicTeamFightWidget.g;
                    if (c308450BwG != null && (c308460BwH = c308450BwG.LIZLLL) != null) {
                        c308460BwH.LIZIZ("detach");
                        c308460BwH.n.dispose();
                        c308460BwH.h.LIZJ();
                    }
                }
            });
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C308370Bw8.class).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(109), 157));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.d.add(disposableSubscribe);
        Disposable disposableLIZ = ((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber("livesdk_teamfight_data_update").observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(108), 157));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "subscribe(...)");
        this.d.add(disposableLIZ);
        Disposable disposableSubscribe2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().observeCurrentUserAttr().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 333), 157));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.d.add(disposableSubscribe2);
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public DynamicTeamFightWidget(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.a = sceneType;
        this.d = new CompositeDisposable();
        this.e = "";
    }

    @Override // X.InterfaceC306620BtJ
    public final JsonObject LLLLZIL(JsonObject jsonObject) {
        Integer numValueOf;
        JsonObject jsonObject2 = new JsonObject();
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("duration", C0C07.LLILII.LIZ());
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.f;
        if (iLinkMicTeamFightInfo != null) {
            numValueOf = Integer.valueOf(iLinkMicTeamFightInfo.getTeamBattleType());
        } else {
            numValueOf = null;
        }
        jsonObject3.addProperty("team_battle_type", numValueOf);
        jsonObject3.add("teamfight_info", GsonUtil.LIZ.toJsonTree(this.f));
        jsonObject2.add("team_fight", jsonObject3);
        return jsonObject2;
    }

    @Override // X.InterfaceC306620BtJ
    public final void b0(JsonObject jsonObject) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtBl1 = teamFightContextLIZJ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(this.e);
        }
        jsonObject.addProperty("request_page", this.e);
        Jg(jsonObject, "playmode_manage_result");
    }

    @Override // X.InterfaceC306620BtJ
    public final void ef(int i) {
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("room_id", Long.valueOf(getRoom().getId()));
        jsonObject.addProperty("duration", Integer.valueOf(i));
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ == null || (interfaceC1162204ZtBl1 = teamFightContextLIZJ.bl1()) == null || (value = interfaceC1162204ZtBl1.getValue()) == null) {
            value = "";
        }
        jsonObject.addProperty("request_page", value);
        Jg(jsonObject, "playmode_request_api_start");
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        Integer num = (Integer) map.get(MiPushCommandMessage.KEY_REASON);
        if (num != null) {
            int iIntValue = num.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try finish team fight reason=");
            sb.append(iIntValue);
            ALogger.w("DynamicTeamFightWidget", StringBuilderCache.release(sb));
            if (!isTeamFightShowing()) {
                ALogger.e("DynamicTeamFightWidget", "team fight already finished");
                return;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(MiPushCommandMessage.KEY_REASON, Integer.valueOf(iIntValue));
            jsonObject.addProperty("room_id", Long.valueOf(getRoom().getId()));
            TeamFightContext.j.getClass();
            TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
            if (teamFightContextLIZJ == null || (interfaceC1162204ZtBl1 = teamFightContextLIZJ.bl1()) == null || (value = interfaceC1162204ZtBl1.getValue()) == null) {
                value = "";
            }
            jsonObject.addProperty("request_page", value);
            Jg(jsonObject, "playmode_request_api_end");
        }
    }

    @Override // X.AbstractC307930BvQ, X.InterfaceC307520Bul
    public final C307460Buf isCanOpen(HashMap<String, Object> map) {
        boolean zBooleanValue;
        boolean z;
        if (this.a == SceneType.SCENE_VIDEO_TALKROOM) {
            Boolean boolLIZ = C0C07.LLJJJ.LIZ();
            Intrinsics.checkNotNull(boolLIZ);
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            Boolean boolLIZ2 = C0C07.LL.LIZ();
            Intrinsics.checkNotNull(boolLIZ2);
            zBooleanValue = boolLIZ2.booleanValue();
        }
        if (!zBooleanValue) {
            IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
            int playModeKey = getPlayModeKey();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0e8);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return new C307460Buf(incompatibleTag, playModeKey, false, "fail_no_gift", strLJJIII);
        }
        InterfaceC309410Bxo interfaceC309410BxoLJIIL = C1635900sYz.LJIIL();
        if (interfaceC309410BxoLJIIL != null && interfaceC309410BxoLJIIL.Q31()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IncompatibleTag incompatibleTag2 = IncompatibleTag.PLAY_MODE;
            int playModeKey2 = getPlayModeKey();
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0f4, C1621630sBy.LJJIII(R.string.__res_0x7f11a03e));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            return new C307460Buf(incompatibleTag2, playModeKey2, false, "giftVote", strLJJIIJ);
        }
        if (!getRoom().isLiveTypeAudio() && ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode()) {
            IncompatibleTag incompatibleTag3 = IncompatibleTag.PLAY_MODE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(incompatibleTag3);
            sb.append("_10");
            String strRelease = StringBuilderCache.release(sb);
            String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0f4, C1621630sBy.LJJIII(R.string.__res_0x7f11b21a));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
            return new C307460Buf(incompatibleTag3, 10, false, strRelease, strLJJIIJ2);
        }
        return super.isCanOpen(map);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IText text;
        String strLJJIII;
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            if (iLinkMicGuideMessageBridge.getGuidelineType() == 8 && iLinkMicGuideMessageBridge.getTeamFightBubbleGuideContent() != null) {
                ITeamFightBubbleGuideContent teamFightBubbleGuideContent = iLinkMicGuideMessageBridge.getTeamFightBubbleGuideContent();
                if (teamFightBubbleGuideContent != null) {
                    text = teamFightBubbleGuideContent.getText();
                } else {
                    text = null;
                }
                if (text == null || (strLJJIII = text.getDefaultPattern()) == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0dd);
                }
                IconBubbleCommand iconBubbleCommand = new IconBubbleCommand(strLJJIII, null, null, 5, null, null, 1001, 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, "grouppk")), 1, null, null, null);
                if (!getRoom().isLiveTypeAudio()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onGuideBubbleShow ");
                    sb.append(text);
                    sb.append(' ');
                    sb.append(iconBubbleCommand);
                    ALogger.w("DynamicTeamFightWidget", StringBuilderCache.release(sb));
                    this.dataCenter.lambda$put$1("cmd_show_self_bubble_on_openplatform_behavior", iconBubbleCommand);
                }
            }
        }
    }

    @Override // X.InterfaceC306620BtJ
    public final void LLJLLIL(String requestPage) {
        String strLIZ;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLLJLILLLLZIIL;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.e = requestPage;
        String string = null;
        if (isTeamFightShowing()) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ReadOnlyProperty readOnlyProperty = C0Q6W.y3;
            KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
            String schema = ((TeamFightLynxConfig) readOnlyProperty.getValue(null, kPropertyArr[463])).getSchema();
            if (schema == null) {
                schema = "sslocal://webcast_lynxview?type=popup&gravity=bottom&rate_height=271&hide_loading=0&show_error=1&radius=20/";
            }
            C07Y1 c07y1 = new C07Y1(schema);
            String url = ((TeamFightLynxConfig) readOnlyProperty.getValue(null, kPropertyArr[463])).getUrl();
            if (url == null) {
                url = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/team_fight_douyin/pages/team_fight_manager/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";
            }
            c07y1.LIZIZ("url", url);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            TeamFightContext.j.getClass();
            InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
            if (interfaceC306620BtJLIZLLL != null && (iLinkMicTeamFightInfoLLJLILLLLZIIL = interfaceC306620BtJLIZLLL.LLJLILLLLZIIL()) != null) {
                string = Integer.valueOf(iLinkMicTeamFightInfoLLJLILLLLZIIL.getFightStatus()).toString();
            }
            c07y1LIZLLL.LIZIZ("teamfight_status", string);
            c07y1LIZLLL.LIZIZ("duration", C0C07.LLILII.LIZ().toString());
            c07y1LIZLLL.LIZIZ("request_page", requestPage);
            C308320Bw3.LIZLLL(c07y1LIZLLL);
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
            return;
        }
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        ReadOnlyProperty readOnlyProperty2 = C0Q6W.x3;
        KProperty<?>[] kPropertyArr2 = C0Q6W.LIZ;
        String schema2 = ((TeamFightLynxConfig) readOnlyProperty2.getValue(null, kPropertyArr2[462])).getSchema();
        if (schema2 == null) {
            schema2 = "sslocal://webcast_lynxview?mask_alpha=0.5&type=popup&gravity=bottom&hide_loading=0&show_error=1&radius=12&height_percent=65";
        }
        C07Y1 c07y12 = new C07Y1(schema2);
        String url2 = ((TeamFightLynxConfig) readOnlyProperty2.getValue(null, kPropertyArr2[462])).getUrl();
        if (url2 == null) {
            url2 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/team_fight_douyin/pages/team_fight_open_panel/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";
        }
        c07y12.LIZIZ("url", url2);
        C07Y1 c07y1LIZLLL2 = c07y12.LIZLLL("url");
        c07y1LIZLLL2.LIZIZ("win_crown_icon", C308320Bw3.LIZJ());
        if (C0Q1B.LIZ(2) != null) {
            strLIZ = C0Q1B.LIZ(2);
            if (strLIZ == null) {
                strLIZ = "";
            }
        } else {
            strLIZ = "https://p3-webcast.douyinpic.com/img/webcast/790cc1846778234a9e87c38bc38be527.png~tplv-obj.image";
        }
        c07y1LIZLLL2.LIZIZ("loser_crown_icon", strLIZ);
        c07y1LIZLLL2.LIZIZ("duration", C0C07.LLILII.LIZ().toString());
        c07y1LIZLLL2.LIZIZ("request_page", requestPage);
        C308320Bw3.LIZLLL(c07y1LIZLLL2);
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context2, c07y12.LIZJ());
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI;
        boolean z;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        Integer num = (Integer) map.get("option");
        Long l = (Long) map.get("duration");
        Object obj = map.get("reqFrom");
        String str = (String) map.get("select_uid_list_str");
        if (str == null) {
            str = "";
        }
        if (num != null && l != null && obj != null) {
            int iIntValue = num.intValue();
            long jLongValue = l.longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TeamFight.Request.Create.Send.create team fight option=");
            sb.append(iIntValue);
            sb.append(" duration=");
            sb.append(jLongValue);
            ALogger.i("DynamicTeamFightWidget", StringBuilderCache.release(sb));
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            if (!this.k) {
                if (!isAnchor() && !zIsAdmin) {
                    return;
                }
                this.k = true;
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI2 = C309360Bxj.LJIIJJI(this);
                if ((interfaceC1591810rPsLJIIJJI2 != null && (room = interfaceC1591810rPsLJIIJJI2.getRoom()) != null && (value2 = room.getValue()) != null && value2.isLiveTypeAudio()) || ((interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this)) != null && (interfaceC1702406epLLIIZ = interfaceC1591810rPsLJIIJJI.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZJ == 4)) {
                    z = false;
                } else {
                    z = true;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", "will_create");
                Kg(jCurrentTimeMillis, jsonObject, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendWillCreateToMainLynx updateInfo=");
                sb2.append(jsonObject);
                ALogger.d("DynamicTeamFightWidget", StringBuilderCache.release(sb2));
                Jg(jsonObject, "playmode_manage_result");
                Single<C12M5<ITeamFightInfoResponse>> singleCreateTeamFight = ((LinkProfitApi) LiveClient.get().getService(LinkProfitApi.class)).createTeamFight(getRoom().getId(), jLongValue, iIntValue, z, str);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = singleCreateTeamFight.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 56), 157), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 57), 157));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.d.add(disposableSubscribe);
            }
        }
    }

    public final void Jg(JsonObject jsonObject, String str) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("team_fight", jsonObject, str, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    @Override // X.InterfaceC306620BtJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIIZ(java.lang.Object r5, com.bytedance.android.live.liveinteract.playmode.SceneType r6) {
        /*
            r4 = this;
            java.lang.String r0 = "layer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "sceneType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r4.isTeamFightShowing()
            if (r0 == 0) goto L45
            com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r0 = r4.f
            boolean r0 = X.C308510BwM.LJI(r0)
            if (r0 != 0) goto L45
            X.0BwG r3 = r4.g
            if (r3 == 0) goto L45
            boolean r0 = r5 instanceof X.C664690PvU
            if (r0 == 0) goto L46
            X.0PtE r5 = (X.AbstractC663290PtE) r5
            r0 = 2131407223(0x7f0ab177, float:1.8435491E38)
            android.view.View r2 = r5.LJIIJJI(r0)
            r1 = 0
            if (r2 == 0) goto L30
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
        L30:
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L45
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
            if (r1 == 0) goto L45
            r0 = 2131407234(0x7f0ab182, float:1.8435514E38)
            r1.bottomToTop = r0
            r0 = -1
            r1.topToBottom = r0
            if (r2 == 0) goto L45
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L45:
            return
        L46:
            boolean r0 = r5 instanceof com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.empty.MultiLinkAudioCommonEmptyMicSeatBasicLayer
            r1 = 0
            if (r0 == 0) goto L7a
            boolean r0 = X.C307660Buz.LIZLLL()
            if (r0 == 0) goto L45
            X.0PyU r5 = (X.C666550PyU) r5
            r0 = 2131407187(0x7f0ab153, float:1.8435418E38)
            android.view.View r2 = r5.LJIIJJI(r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L45
            X.0BwH r0 = r3.LIZLLL
            if (r0 == 0) goto L77
            X.0Pss r0 = r5.e
            if (r0 == 0) goto L75
            int r1 = r0.LIZ
        L68:
            r0 = 1
            int r1 = r1 - r0
            int r1 = r1 % 4
            r0 = 2
            if (r1 >= r0) goto L77
            java.lang.String r0 = "红队"
        L71:
            r2.setText(r0)
            return
        L75:
            r1 = 0
            goto L68
        L77:
            java.lang.String r0 = "蓝队"
            goto L71
        L7a:
            boolean r0 = r5 instanceof X.C664700PvV
            if (r0 == 0) goto L8e
            X.0PvV r5 = (X.C664700PvV) r5
            X.0PvG r0 = r5.e
            if (r0 == 0) goto L86
            int r1 = r0.LIZ
        L86:
            X.0BwH r0 = r3.LIZLLL
            if (r0 == 0) goto L45
            X.C308460BwH.LJFF(r5, r1)
            return
        L8e:
            boolean r0 = r5 instanceof com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkCommonEmptyMicSeatBasicLayer
            if (r0 == 0) goto L9c
            X.0BwH r0 = r3.LIZLLL
            if (r0 == 0) goto L45
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkCommonEmptyMicSeatBasicLayer r5 = (com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkCommonEmptyMicSeatBasicLayer) r5
            X.C308460BwH.LJ(r5)
            return
        L9c:
            boolean r0 = r5 instanceof X.C664580PvJ
            if (r0 == 0) goto L45
            X.0BwH r0 = r3.LIZLLL
            if (r0 == 0) goto L45
            X.0PvJ r5 = (X.C664580PvJ) r5
            X.C308460BwH.LJI(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.fight.dynamic.DynamicTeamFightWidget.LLIIIZ(java.lang.Object, com.bytedance.android.live.liveinteract.playmode.SceneType):void");
    }

    public final void Kg(long j, JsonObject jsonObject, String str) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("request_page", this.e);
        jsonObject2.addProperty("request_timestamp", Long.valueOf(j));
        jsonObject2.addProperty("option", (Number) 0);
        if (str != null) {
            jsonObject2.addProperty("log_id", str);
        }
        jsonObject.add(MiPushMessage.KEY_EXTRA, jsonObject2);
        jsonObject.add("config", new JsonObject());
        jsonObject.addProperty("request_page", this.e);
    }

    @Override // X.InterfaceC306620BtJ
    public final C307460Buf Ua(String reqFrom, List list, long j) {
        String string;
        C307460Buf c307460BufLJIIL;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        HashMap<String, Object> map = new HashMap<>();
        map.put("option", 0);
        map.put("duration", Long.valueOf(j));
        map.put("reqFrom", reqFrom);
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsJVMKt.endsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
                string = string.substring(0, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
        } else {
            string = "";
        }
        map.put("select_uid_list_str", string);
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ == null || (c307460BufLJIIL = c0c5oLJ.LJIIL(7, map)) == null) {
            return new C307460Buf(IncompatibleTag.DEFAULT, -1, true, (String) null, 24);
        }
        return c307460BufLJIIL;
    }

    @Override // X.InterfaceC306620BtJ
    public final void updateTeamFightCamp(int i, int i2, long j, String str) throws NumberFormatException {
        String str2;
        long j2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.f;
        if (iLinkMicTeamFightInfo != null) {
            String teamFightIdStr = iLinkMicTeamFightInfo.getTeamFightIdStr();
            if (teamFightIdStr != null) {
                j2 = Long.parseLong(teamFightIdStr);
            } else {
                j2 = 0;
            }
            Single<C12M5<IUpdateTeamfightTeamResponse>> singleUpdateTeamFightPlayerTeam = ((LinkProfitApi) LiveClient.get().getService(LinkProfitApi.class)).updateTeamFightPlayerTeam(getRoom().getId(), j2, i, KtExtFunsKt.parseLong(str2), str2, j, i2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = singleUpdateTeamFightPlayerTeam.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S1101000_6(this, i2, str, 1), 157), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(110), 157));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.d.add(disposableSubscribe);
        }
    }
}
