package com.bytedance.android.live.livepkaudience.widget;

import X.C04YG;
import X.C060X;
import X.C063P;
import X.C0C7H;
import X.C0CAE;
import X.C0CNM;
import X.C1484260ocP;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C183P;
import X.C183Q;
import X.C270180Abd;
import X.C292570BSa;
import X.C294560BZr;
import X.C304860BqT;
import X.C316510CMc;
import X.C316560CMh;
import X.C316590CMk;
import X.C316640CMp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1485280oe3;
import X.InterfaceC1538605tV;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import X.InterfaceC294550BZq;
import X.InterfaceC316240CLb;
import X.InterfaceC316670CMs;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcLinkerWidget;
import com.bytedance.android.live.livepkaudience.rtc.GuestRtcManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPkInteractControlWidget extends C060X implements Observer<KVData>, C0CNM, C0CAE {
    public final InterfaceC316240CLb a;
    public LinkPkInteractAudienceAnchorWidget c;
    public LinkPkInteractAudienceGuestWidget d;
    public GuestRtcLinkerWidget e;
    public RevLinkDialog g;
    public boolean h;
    public Room i;
    public final int j;
    public int k;
    public C316640CMp l;
    public final String b = "LinkPkInteractControlWidget";
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // X.C060X, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0CNM
    public final String Fa() {
        return Ig().f;
    }

    @Override // X.C0CNM
    public final boolean m6() {
        return Ig().g;
    }

    public final C316640CMp Ig() {
        C316640CMp c316640CMp = this.l;
        if (c316640CMp != null) {
            return c316640CMp;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkPkInteractDataContext");
        return null;
    }

    @Override // X.C0CNM
    public final void hideInteractDialog() {
        LinkPkInteractAudienceAnchorWidget linkPkInteractAudienceAnchorWidget;
        RevLinkDialog revLinkDialog;
        if (this.h && (linkPkInteractAudienceAnchorWidget = this.c) != null && (revLinkDialog = linkPkInteractAudienceAnchorWidget.q) != null) {
            revLinkDialog.dismiss();
        }
        RevLinkDialog revLinkDialog2 = this.g;
        if (revLinkDialog2 != null) {
            revLinkDialog2.dismiss();
        }
    }

    @Override // X.C0CNM
    public final C316560CMh q5() {
        C316640CMp c316640CMpIg = Ig();
        c316640CMpIg.getClass();
        return new C316560CMh(c316640CMpIg.h, c316640CMpIg.i, c316640CMpIg.j);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZLLL(getComponentContext(), InterfaceC1538605tV.class);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C316640CMp c316640CMpIg = Ig();
        c316640CMpIg.h = null;
        c316640CMpIg.f = "";
        c316640CMpIg.i = false;
        c316640CMpIg.j = false;
        this.f.clear();
    }

    @Override // X.C0CNM
    public final void tryUnLoadPkAudienceWidget() {
        C1484260ocP.LIZIZ(this.b, "tryUnLoadPkAudienceWidget", false);
        if (this.h) {
            LinkPkInteractAudienceAnchorWidget linkPkInteractAudienceAnchorWidget = this.c;
            if (linkPkInteractAudienceAnchorWidget != null) {
                this.subWidgetManager.unload(linkPkInteractAudienceAnchorWidget);
            }
        } else {
            LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = this.d;
            if (linkPkInteractAudienceGuestWidget != null) {
                this.subWidgetManager.unload(linkPkInteractAudienceGuestWidget);
            }
        }
        this.c = null;
        this.d = null;
    }

    @Override // X.C0CNM
    public final void tryLoadPkAudienceWidget() {
        InterfaceC316240CLb interfaceC316240CLb;
        if (this.h) {
            this.k = R.id.te__res_0x7f0a7fef;
        } else {
            this.k = this.j;
        }
        int i = this.k;
        enableSubWidgetManager();
        if (this.h) {
            if (this.c == null && (interfaceC316240CLb = this.a) != null) {
                this.c = new LinkPkInteractAudienceAnchorWidget(interfaceC316240CLb, Ig(), this);
                this.subWidgetManager.load(i, this.c);
                return;
            }
            return;
        }
        if (this.d != null) {
            return;
        }
        this.d = new LinkPkInteractAudienceGuestWidget(Ig(), this);
        this.subWidgetManager.load(i, this.d);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zBooleanValue;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        C04YG c04yg = RoomContext.R9;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.h = zBooleanValue;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
            value = room.getValue();
        }
        this.i = value;
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("cmd_interact_audience_invite", this);
        dataCenter.observe("cmd_video_talk_invite", this);
        enableSubWidgetManager();
        if (!this.h) {
            this.e = new GuestRtcLinkerWidget();
            this.subWidgetManager.load(this.e);
        }
        Pair pairLIZ = C183P.LIZ(new ALambdaS837S0100000_6(this, 158));
        C316640CMp c316640CMp = (C316640CMp) pairLIZ.getFirst();
        Intrinsics.checkNotNullParameter(c316640CMp, "<set-?>");
        this.l = c316640CMp;
        C183Q.LIZ("linkpk_interact_guest_data_service", (C1627510sLS) pairLIZ.getFirst());
        this.f.add((Disposable) pairLIZ.getSecond());
        Pair pairLIZ2 = C183P.LIZ(LinkPkInteractControlWidget$onCreate$pair$1.INSTANCE);
        C316510CMc c316510CMc = (C316510CMc) pairLIZ2.getFirst();
        ((InterfaceC1702506eq) c316510CMc.b.LIZ(c316510CMc, C316510CMc.c[0])).LIZLLL(this);
        C183Q.LIZ("IPkAudienceInternalService", c316510CMc);
        this.f.add((Disposable) pairLIZ2.getSecond());
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZJ(getComponentContext(), InterfaceC1538605tV.class, this);
        }
    }

    @Override // X.C0CNM
    public final boolean handleInteractClick() {
        IUserService iUserService;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        int linkMode;
        Integer num = (Integer) this.dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        if (C270180Abd.LIZ(num.intValue(), 4)) {
            RevPkState revPkStateLJII = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().LJII();
            if (this.h) {
                if (revPkStateLJII != null && revPkStateLJII != RevPkState.DISABLE) {
                    PkLinkABUtils pkLinkABUtils = PkLinkABUtils.INSTANCE;
                    if (pkLinkABUtils.canOpenAudienceLinkInPk()) {
                        if (!C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32)) {
                            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                                if (!C304860BqT.LIZ()) {
                                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService().getClass();
                                    C292570BSa.LIZ().eh("pk");
                                } else {
                                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119173));
                                }
                            }
                        } else {
                            RevLinkDialog revLinkDialogLIZ = RevLinkDialog.builder(this.dataCenter, this).LIZ(0, -1, null, "link_click", false);
                            this.g = revLinkDialogLIZ;
                            Context context = this.context;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            revLinkDialogLIZ.show(supportFragmentManager, "RevLinkDialog");
                        }
                        this.dataCenter.lambda$put$1("data_link_pk_interact_show_red_dot", Boolean.TRUE);
                    } else {
                        ToastUtil.centerToast(pkLinkABUtils.getNotSupportPkWithAudienceTips());
                        return false;
                    }
                }
            } else {
                IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService2 != null && (interfaceC1485280oe3User2 = iUserService2.user()) != null && interfaceC1485280oe3User2.isTalkRoomAdmin()) {
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null) {
                        linkMode = iInteractService.getLinkMode();
                    } else {
                        linkMode = 0;
                    }
                    if (C270180Abd.LIZ(linkMode, 2)) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11921a));
                        return false;
                    }
                    InterfaceC294550BZq.q2.getClass();
                    InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
                    if (interfaceC294550BZqLIZ != null) {
                        interfaceC294550BZqLIZ.LJJJLZIJ(0, "bottom", -1, "");
                        return false;
                    }
                } else {
                    LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget2 = this.d;
                    if (linkPkInteractAudienceGuestWidget2 != null) {
                        linkPkInteractAudienceGuestWidget2.Ti(false);
                        return false;
                    }
                }
            }
        } else if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 2) && !this.h && (iUserService = (IUserService) ServiceManager.getService(IUserService.class)) != null && (interfaceC1485280oe3User = iUserService.user()) != null && !interfaceC1485280oe3User.isTalkRoomAdmin() && (linkPkInteractAudienceGuestWidget = this.d) != null) {
            linkPkInteractAudienceGuestWidget.Ti(true);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget, X.InterfaceC1562005xH
    public final void onSei(String str) {
        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = this.d;
        if (linkPkInteractAudienceGuestWidget != null && str != null) {
            linkPkInteractAudienceGuestWidget.onSei(str);
        }
    }

    @Override // X.C060X
    public final void LLL(IRoom room) {
        GuestRtcLinkerWidget guestRtcLinkerWidget;
        Intrinsics.checkNotNullParameter(room, "room");
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        if (room2 != null && (guestRtcLinkerWidget = this.e) != null) {
            guestRtcLinkerWidget.b = room2;
            GuestRtcManager guestRtcManager = guestRtcLinkerWidget.a;
            if (guestRtcManager != null) {
                guestRtcManager.a = room2;
            }
        }
    }

    @Override // X.C0CNM
    public final void unLoadOtherWidget(int i) {
        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget;
        if (i != 2) {
            if (i == 32 && (linkPkInteractAudienceGuestWidget = this.d) != null) {
                linkPkInteractAudienceGuestWidget.gd("live_end");
                return;
            }
            return;
        }
        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget2 = this.d;
        if (linkPkInteractAudienceGuestWidget2 == null) {
            return;
        }
        linkPkInteractAudienceGuestWidget2.gd("live_end");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getData() != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -793150208) {
                if (iHashCode != 1361477747 || !key.equals("cmd_video_talk_invite")) {
                    return;
                }
            } else if (!key.equals("cmd_interact_audience_invite")) {
                return;
            }
            User user = (User) kVData.getData();
            if (user == null) {
                return;
            }
            long id = 0;
            if (this.h) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ == null) {
                    return;
                }
                C1484260ocP.LIZIZ(this.b, "pk anchor invite audience", false);
                Room room = this.i;
                if (room != null) {
                    id = room.getId();
                }
                String secUid = user.getSecUid();
                Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                interfaceC316670CMsLIZ.invite(id, "0", secUid, 1, 0L);
                return;
            }
            if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin()) {
                return;
            }
            InterfaceC294550BZq.q2.getClass();
            if (C294560BZr.LIZ() == null) {
                return;
            }
            C1484260ocP.LIZIZ(this.b, "pk anchor invite audience", false);
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ == null) {
                return;
            }
            Room room2 = this.i;
            if (room2 != null) {
                id = room2.getId();
            }
            interfaceC294550BZqLIZ.u1(id, "0", user.getSecUid(), 1);
        }
    }

    public LinkPkInteractControlWidget(InterfaceC316240CLb interfaceC316240CLb, int i) {
        this.a = interfaceC316240CLb;
        this.j = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1525205rL
    public final boolean o9(Runnable runnable, boolean z) {
        boolean zInterceptCloseRoom;
        Integer num;
        Integer num2;
        long id;
        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = this.d;
        if (linkPkInteractAudienceGuestWidget != null && runnable != null) {
            zInterceptCloseRoom = linkPkInteractAudienceGuestWidget.interceptCloseRoom(runnable, z);
        } else {
            zInterceptCloseRoom = false;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            num = (Integer) dataCenter.get("data_link_state", (String) 0);
        } else {
            num = null;
        }
        if (!this.h && !zInterceptCloseRoom && (num2 = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num2.intValue() == 1 && this.i != null && (num == null || num.intValue() != 0)) {
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            Room room = this.i;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            ((InterfaceC1419010mvA) linkApi.leave(id, "live_end").as(autoDisposeWithTransformer())).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(172), 248), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 508), 248));
        }
        return zInterceptCloseRoom;
    }
}
