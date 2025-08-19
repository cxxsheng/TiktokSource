package com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0C2G;
import X.C0C58;
import X.C0C7H;
import X.C0C8B;
import X.C0C8C;
import X.C0CC0;
import X.C0CC1;
import X.C0CCT;
import X.C0CDK;
import X.C0CEG;
import X.C0CHZ;
import X.C0PU8;
import X.C0PUB;
import X.C0PUC;
import X.C0PV5;
import X.C0PVZ;
import X.C0Q6W;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C294650Ba0;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310880C0l;
import X.C313870CBy;
import X.C315090CGq;
import X.C315150CGw;
import X.C649690PTo;
import X.C650040PUx;
import X.C650050PUy;
import X.C650240PVr;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC292650BSi;
import X.InterfaceC310990C0w;
import X.InterfaceC314030CCo;
import X.InterfaceC639450Ovs;
import X.InterfaceC659200Pmd;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.opengl.GLSurfaceView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.gl.common.CommonTextureAnimationScene;
import com.bytedance.android.live.core.gl.core.FpsStabilizer;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.event.LinkInRoomAudioEvent;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestApplyDialog;
import com.bytedance.android.live.liveinteract.linkpanel.model.InviteFriendsBody;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.MuteStateChecker;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvRoomSeatDataDispatcher;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public class KtvRoomContainerBaseWidget extends C0PU8 implements InterfaceC659200Pmd {
    public final C315090CGq A;
    public final C650050PUy B;
    public KtvCoreViewModel C;
    public RecyclableWidgetManager D;
    public Pair<C650040PUx, ? extends Disposable> E;
    public final C0CEG F;
    public KtvSingerViewModel G;
    public KtvRoomSeatDataDispatcher H;
    public InterfaceC639450Ovs c;
    public WidgetManager d;
    public C0CHZ e;
    public RadioStateCallback f;
    public LinkUserInfoCenterV2 g;
    public InteractAnimationController h;
    public final C0C8C i;
    public C650240PVr k;
    public C0CCT l;

    /* renamed from: m, reason: collision with root package name */
    public Widget f6741m;
    public Widget n;
    public MiddlewareRoomWidget o;
    public CommonTextureAnimationScene p;
    public GuestApplyDialog q;
    public InterfaceC310990C0w r;
    public C0CDK s;

    /* renamed from: t, reason: collision with root package name */
    public LinkInRoomGuestManageDialog f6742t;
    public FpsStabilizer v;
    public GLSurfaceView w;
    public final KtvContext x;
    public final C0PV5 y;
    public final C0PUC z;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(242));
    public final CompositeDisposable u = new CompositeDisposable();

    public void Kg(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
    }

    @Override // X.C0PU8, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final DataCenter Ig() {
        return this.y.getDataCenter();
    }

    public final IRoom getMRoom() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof IRoom)) {
            return null;
        }
        return value;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            return R.layout.__res_0x7f0d4284;
        }
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        if (KtvCommonSettingHelper.LIZ(this.y.getRoomEntity().getAnchorAbMap())) {
            return R.layout.__res_0x7f0d4283;
        }
        return R.layout.__res_0x7f0d4285;
    }

    @Override // X.InterfaceC659200Pmd
    public final void O5() {
        if (!LinkPanelUtilKt.LJIJ(this.y.isAnchor())) {
            return;
        }
        IService service = ServiceManager.getService(IMiddlewareUserService.class);
        Intrinsics.checkNotNull(service);
        if (((IMiddlewareUserService) service).user().isTalkRoomAdmin()) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ != null) {
                interfaceC314030CCoLIZ.showInviteAndPermitDialog(false, "", -1);
                return;
            }
            return;
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return;
        }
        c0cc1LIZ.showInviteDialog(false, "", -1);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        C0CDK c0cdk;
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog;
        InterfaceC310990C0w interfaceC310990C0w;
        InterfaceC310990C0w interfaceC310990C0w2 = this.r;
        if (interfaceC310990C0w2 != null && interfaceC310990C0w2.isDialogShowing() && (interfaceC310990C0w = this.r) != null) {
            interfaceC310990C0w.dismissDialog();
        }
        GuestApplyDialog guestApplyDialog = this.q;
        if (guestApplyDialog != null) {
            guestApplyDialog.dismissAllowingStateLoss();
        }
        this.q = null;
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog2 = this.f6742t;
        if (linkInRoomGuestManageDialog2 != null && linkInRoomGuestManageDialog2.isShowing() && (linkInRoomGuestManageDialog = this.f6742t) != null) {
            linkInRoomGuestManageDialog.dismiss();
        }
        C0CDK c0cdk2 = this.s;
        if (c0cdk2 != null && c0cdk2.isDialogShowing() && (c0cdk = this.s) != null) {
            c0cdk.dismissDialog();
        }
        LinkInRoomAudioEvent linkInRoomAudioEvent = new LinkInRoomAudioEvent(false);
        RxBus.LIZJ().LIZ(linkInRoomAudioEvent);
        DataCenter dataCenterIg = Ig();
        if (dataCenterIg != null) {
            dataCenterIg.lambda$put$1("cmd_interact_audio", linkInRoomAudioEvent);
        }
        C0CCT c0cct = this.l;
        if (c0cct != null) {
            c0cct.end();
        }
        if (!this.u.isDisposed()) {
            this.u.clear();
        }
        super.onDestroy();
    }

    public final void uh() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJIIIIZZ;
        DataCenter dataCenterIg;
        boolean z;
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.g;
        if (linkUserInfoCenterV2 != null) {
            iLinkPlayerInfoBridgeLJIIIIZZ = linkUserInfoCenterV2.S(LinkPanelUtilKt.LJJIJIL(), C0C58.LJIIL().LJFF);
        } else {
            iLinkPlayerInfoBridgeLJIIIIZZ = null;
        }
        LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) iLinkPlayerInfoBridgeLJIIIIZZ;
        if (linkPlayerInfo != null && (dataCenterIg = Ig()) != null) {
            if (linkPlayerInfo.silenceStatus != 0) {
                z = true;
            } else {
                z = false;
            }
            dataCenterIg.lambda$put$1("data_self_is_silenced", Boolean.valueOf(z));
        }
        C0C2G c0c2g = new C0C2G();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        c0c2g.LIZIZ(context);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c0c2g.LIZJ(dataCenter);
        c0c2g.LIZJ = Boolean.TRUE;
        c0c2g.LIZLLL = "seat";
        InterfaceC310990C0w interfaceC310990C0wLIZ = c0c2g.LIZ();
        this.r = interfaceC310990C0wLIZ;
        Intrinsics.checkNotNull(interfaceC310990C0wLIZ);
        interfaceC310990C0wLIZ.showDialog();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager Jg() {
        /*
            r5 = this;
            kotlin.Lazy r0 = com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper.LIZ
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = r5.D
            if (r0 != 0) goto L37
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJII()
            r3 = 0
            if (r0 == 0) goto L89
            android.content.Context r4 = r5.context
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7f
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto L7f
        L17:
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7d
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        L1d:
            androidx.fragment.app.Fragment r2 = X.C0CFI.LIZ(r4)
            if (r2 == 0) goto L3a
            com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper r1 = com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper.INSTANCE
            androidx.fragment.app.FragmentManager r0 = r2.getChildFragmentManager()
            boolean r0 = r1.isExecutingActions(r0)
            if (r0 != 0) goto L3a
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.GV(r2, r0)
        L35:
            r5.D = r3
        L37:
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = r5.D
            return r0
        L3a:
            if (r4 == 0) goto L4f
            com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper r1 = com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper.INSTANCE
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            boolean r0 = r1.isExecutingActions(r0)
            if (r0 != 0) goto L4f
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.of(r4, r0)
            goto L35
        L4f:
            if (r2 == 0) goto L7b
            androidx.fragment.app.FragmentManager r0 = r2.getChildFragmentManager()
            if (r0 == 0) goto L7b
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto L7b
            java.util.Iterator r2 = r0.iterator()
        L61:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager
            if (r0 == 0) goto L61
        L6f:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
        L71:
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager
            if (r0 == 0) goto L35
            r3 = r1
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = (com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager) r3
            goto L35
        L79:
            r1 = r3
            goto L6f
        L7b:
            r1 = r3
            goto L71
        L7d:
            r4 = r3
            goto L1d
        L7f:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r4 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            goto L17
        L89:
            android.content.Context r1 = r5.context
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La3
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto La3
        L93:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L9a
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        L9a:
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.of(r3, r0)
            r5.D = r0
            goto L37
        La3:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r1 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget.Jg():com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager");
    }

    @Override // X.InterfaceC659200Pmd
    public final void LJJLIIIJLLLLLLLZ(ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_show_dynamic_emoji_in_comment", iLinkMicDynamicEmojiMessage);
        }
    }

    public static boolean Lg(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        IBaseUser user;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(idString, LinkPanelUtilKt.LJJIJIL());
    }

    @Override // X.C0PU8, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(244));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        C183Q.LIZ("GuestApplyViewModel", c1627510sLS);
        this.u.add(disposable);
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(243));
        C1627510sLS c1627510sLS2 = (C1627510sLS) pairLIZ2.getFirst();
        Disposable disposable2 = (Disposable) pairLIZ2.getSecond();
        C183Q.LIZ("AdminInviteAndApplyViewModel", c1627510sLS2);
        this.u.add(disposable2);
    }

    public final void th(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        String str;
        String idString2;
        String ownerUserIdString = null;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null) {
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            IRoom mRoom = getMRoom();
            if (mRoom != null) {
                ownerUserIdString = mRoom.getOwnerUserIdString();
            }
            boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
            if (Lg(iLinkPlayerInfoBridge)) {
                str = "oneself";
            } else if (zAreEqual) {
                str = "anchor";
            } else {
                str = "audience";
            }
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            if (user2 == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            TalkRoomLogUtils.LIZLLL(ILinkPlayerInfoBridgeKt.getLinkMicPosTagType(iLinkPlayerInfoBridge), idString2, str);
        }
    }

    @Override // X.InterfaceC659200Pmd
    public final void d2(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        String ownerUserIdString;
        boolean z;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        InterfaceC1162204Zt<Integer> cleanMode;
        if (iLinkPlayerInfoBridge == null) {
            return;
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null && !c0cc1LIZ.isEngineOn() && (interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && (cleanMode = interfaceC1591810rPsLJIIJ.getCleanMode()) != null && cleanMode.getValue().intValue() == 2 && C0Q6W.LJJLIIIJLLLLLLLZ()) {
            ALogger.w("KtvRoomContainerBaseWidget", "rejected guest stub click for pure clean mode");
            return;
        }
        IBaseUser user = iLinkPlayerInfoBridge.getUser();
        String idString2 = null;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        IRoom mRoom = getMRoom();
        if (mRoom != null) {
            ownerUserIdString = mRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(idString, ownerUserIdString)) {
            DataCenter dataCenterIg = Ig();
            if (dataCenterIg != null) {
                dataCenterIg.lambda$put$1("cmd_open_interact_manage_dialog_by_anchor", Boolean.TRUE);
            }
            th(iLinkPlayerInfoBridge);
            return;
        }
        th(iLinkPlayerInfoBridge);
        if (Lg(iLinkPlayerInfoBridge)) {
            IService service = ServiceManager.getService(IInteractService.class);
            Intrinsics.checkNotNull(service);
            if (((IInteractService) service).isEnableTalkRoomEmoji()) {
                DataCenter dataCenterIg2 = Ig();
                if (dataCenterIg2 != null) {
                    if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dataCenterIg2.lambda$put$1("data_self_is_silenced", Boolean.valueOf(z));
                }
                if (C0C7H.LJIIJ().LJIIL()) {
                    C0C2G c0c2g = new C0C2G();
                    Context context = this.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    c0c2g.LIZIZ(context);
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    c0c2g.LIZJ(dataCenter);
                    c0c2g.LIZJ = Boolean.TRUE;
                    c0c2g.LIZLLL = "seat";
                    InterfaceC310990C0w interfaceC310990C0wLIZ = c0c2g.LIZ();
                    this.r = interfaceC310990C0wLIZ;
                    interfaceC310990C0wLIZ.showDialog();
                    return;
                }
                if (C0C7H.LJIIJ().LJIIJJI()) {
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    UserProfileEvent userProfileEvent = new UserProfileEvent(iLinkPlayerInfoBridge.getUser());
                    userProfileEvent.setClickUserPosition("linked_audience_multiaudience");
                    userProfileEvent.setReportSource("audience_audio");
                    userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
                    userProfileEvent.setShowSendGift(true);
                    rxBusLIZJ.LIZ(userProfileEvent);
                    return;
                }
            }
        }
        if (C309430Bxq.LJJJLIIL() && (this.y.isAnchor() || (!Lg(iLinkPlayerInfoBridge) && C0C7H.LJIIJ().LJIIL()))) {
            C0CDK c0cdk = this.s;
            if ((c0cdk instanceof KtvRoomInteractEmojiPanel) && c0cdk != null && c0cdk.isDialogShowing()) {
                return;
            }
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            C310880C0l c310880C0l = new C310880C0l(context2, dataCenter2, (LinkPlayerInfo) iLinkPlayerInfoBridge);
            c310880C0l.LIZLLL = "seat";
            C0CDK c0cdkLIZ = c310880C0l.LIZ();
            this.s = c0cdkLIZ;
            c0cdkLIZ.showDialog();
            return;
        }
        boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
        boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        if (!this.y.isAnchor() && ((!zIsTalkRoomAdmin || (!zLJIIL && iLinkPlayerInfoBridge.isLinkRoomUser())) && !Lg(iLinkPlayerInfoBridge))) {
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            }
            if (!Intrinsics.areEqual(idString2, LinkPanelUtilKt.LJJIJIL())) {
                RxBus rxBusLIZJ2 = RxBus.LIZJ();
                UserProfileEvent userProfileEvent2 = new UserProfileEvent(iLinkPlayerInfoBridge.getUser());
                userProfileEvent2.setClickUserPosition("linked_audience_multiaudience");
                userProfileEvent2.setReportSource("audience_audio");
                userProfileEvent2.setReportType("data_card_linked_audience_mutiaudience");
                userProfileEvent2.setShowSendGift(true);
                rxBusLIZJ2.LIZ(userProfileEvent2);
                return;
            }
            return;
        }
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog = new LinkInRoomGuestManageDialog(this.context, this.dataCenter, iLinkPlayerInfoBridge, this.y.isAnchor());
        linkInRoomGuestManageDialog.setParams("seat");
        this.f6742t = linkInRoomGuestManageDialog;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkInRoomGuestManageDialog);
    }

    @Override // X.InterfaceC659200Pmd
    public final void Tf(int i, IBaseUser iBaseUser) {
        boolean z;
        RadioStateCallback radioStateCallback = this.f;
        if (radioStateCallback != null) {
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            radioStateCallback.onGuestTalkStateUpdated(iBaseUser, z);
        }
    }

    public static void vh(int i, boolean z) {
        if (LinkPanelUtilKt.LJJIJIIJIL()) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ != null) {
                interfaceC314030CCoLIZ.showInviteAndPermitDialog(z, "seat", i);
                return;
            }
            return;
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return;
        }
        c0cc1LIZ.showInviteDialog(z, "seat", i);
    }

    @Override // X.InterfaceC659200Pmd
    public final void w3(IBaseUser iBaseUser, boolean z) {
        long id;
        if (z) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_audio_talk_invite", iBaseUser);
                return;
            }
            return;
        }
        if (iBaseUser == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(iBaseUser.getIdString());
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
        IRoom mRoom = getMRoom();
        if (mRoom != null) {
            id = mRoom.getId();
        } else {
            id = 0;
        }
        Single<C12M5<InviteFriendsBody>> singleInviteFriends = linkAnchorApi.inviteFriends(id, new JSONArray((Collection) arrayList).toString(), 1, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleInviteFriends.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS478S0200000_5(this, iBaseUser, 32), 348), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(232), 348));
        if (disposableSubscribe == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC659200Pmd
    public final void X0(int i, boolean z) {
        int i2;
        MuteStateChecker muteStateCheckerMuteChecker;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC292650BSi interfaceC292650BSiLIZ;
        if (this.y.isAnchor()) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ != null) {
                interfaceC314030CCoLIZ.showInviteAndPermitDialog(z, "seat", i);
                return;
            }
            return;
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && 1 == num.intValue()) {
            if (C668970Q5s.LJJJJJ().getApplyWaitingDialogLynxOpt()) {
                IRoom mRoom = getMRoom();
                if (mRoom != null && (interfaceC292650BSiLIZ = C0C8B.LIZ()) != null) {
                    interfaceC292650BSiLIZ.ns(this.context, mRoom, null, "seat", -1);
                    return;
                }
                return;
            }
            C315150CGw.LJII(0, "apply_panel");
            if (this.q == null) {
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                C294650Ba0 c294650Ba0 = GuestApplyDialog.Companion;
                ALambdaS837S0100000_6 aLambdaS837S0100000_6 = new ALambdaS837S0100000_6(this, 211);
                c294650Ba0.getClass();
                GuestApplyDialog guestApplyDialog = new GuestApplyDialog();
                guestApplyDialog.setRoom(value);
                guestApplyDialog.setPosition(-1);
                guestApplyDialog.destroyCallback = aLambdaS837S0100000_6;
                this.q = guestApplyDialog;
            }
            GuestApplyDialog guestApplyDialog2 = this.q;
            if (guestApplyDialog2 != null && guestApplyDialog2.isShowing()) {
                GuestApplyDialog guestApplyDialog3 = this.q;
                if (guestApplyDialog3 == null) {
                    return;
                }
                guestApplyDialog3.updateTitleText(null);
                return;
            }
            GuestApplyDialog guestApplyDialog4 = this.q;
            if (guestApplyDialog4 == null) {
                return;
            }
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            guestApplyDialog4.show(context, "seat");
            return;
        }
        Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num2 != null && 2 == num2.intValue()) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
            if (interfaceC314030CCoLIZ2 != null && (muteStateCheckerMuteChecker = interfaceC314030CCoLIZ2.muteChecker()) != null) {
                muteStateCheckerMuteChecker.LIZ("empty_stub", false);
            }
            if (z) {
                vh(-1, z);
                return;
            } else {
                vh(i, z);
                return;
            }
        }
        if (z) {
            i2 = 104;
        } else {
            i2 = 101;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryCheckAndApply position applySource fromSource : ");
        sb.append(-1);
        sb.append(" - ");
        sb.append(i2);
        sb.append(" - ");
        sb.append("linkin_empty_stub_click");
        ALogger.d("KtvRoomContainerBaseWidget", StringBuilderCache.release(sb));
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return;
        }
        c0cc1LIZ.checkAndApply(-1, String.valueOf(i2), LinkApplyType.NORMAL.getValue(), "linkin_empty_stub_click");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0CEG] */
    public KtvRoomContainerBaseWidget(InterfaceC639450Ovs interfaceC639450Ovs, WidgetManager widgetManager, C0CHZ c0chz, KtvContext ktvContext, RadioStateCallback radioStateCallback, LinkUserInfoCenterV2 linkUserInfoCenterV2, InteractAnimationController interactAnimationController, C0C8C c0c8c) {
        this.c = interfaceC639450Ovs;
        this.d = widgetManager;
        this.e = c0chz;
        this.f = radioStateCallback;
        this.g = linkUserInfoCenterV2;
        this.h = interactAnimationController;
        this.i = c0c8c;
        ktvContext = ktvContext == null ? new KtvContext() : ktvContext;
        this.x = ktvContext;
        C0PV5.LIZ.getClass();
        Pair pairLIZ = C0PUB.LIZ();
        C0PV5 c0pv5 = (C0PV5) pairLIZ.getFirst();
        ktvContext.fl1().LIZLLL(c0pv5);
        this.y = c0pv5;
        this.z = (C0PUC) pairLIZ.getSecond();
        this.A = new C315090CGq(c0c8c);
        this.B = ktvContext.h;
        this.F = new C649690PTo() { // from class: X.0CEG
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
                Intrinsics.checkNotNullParameter(valid, "valid");
                this.LIZ.Kg(valid);
            }
        };
    }
}
