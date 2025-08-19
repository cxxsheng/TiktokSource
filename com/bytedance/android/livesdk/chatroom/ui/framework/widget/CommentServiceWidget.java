package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AbstractC1602990rhu;
import X.AbstractC212611182c;
import X.C060J;
import X.C061M;
import X.C06O0;
import X.C06OO;
import X.C079R;
import X.C1415705Zg;
import X.C1440005db;
import X.C1483580obJ;
import X.C1486070ofK;
import X.C1528105ro;
import X.C1528705ru;
import X.C1529005rx;
import X.C1536305t8;
import X.C1543505uI;
import X.C1549405vF;
import X.C1558305wg;
import X.C1558905wm;
import X.C1559205wp;
import X.C1567305y8;
import X.C1572805z1;
import X.C15791060c;
import X.C15837061w;
import X.C1621630sBy;
import X.C1621690sC4;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1641106Ny;
import X.C1722006hz;
import X.C183P;
import X.C183Q;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C638160Otn;
import X.C672110QHu;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1526005rT;
import X.InterfaceC1526405rX;
import X.InterfaceC1540405tn;
import X.InterfaceC1543705uK;
import X.InterfaceC1548805v9;
import X.InterfaceC1548905vA;
import X.InterfaceC1549305vE;
import X.InterfaceC1549605vH;
import X.InterfaceC1549905vK;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1563005xR;
import X.InterfaceC1572905z2;
import X.InterfaceC1584170rDY;
import X.InterfaceC16036069n;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AActionS571S0100000_3;
import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.AnchorPublicScreenSettingDialog;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.XiaoAnSettingDialog;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.SkyEyeAnchorSetMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.message.TextPieceTextImage;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class CommentServiceWidget extends MiddlewareRoomWidget implements OnMessageListener, InterfaceC1543705uK, Observer<KVData>, InterfaceC1563005xR {
    public final CompositeDisposable a = new CompositeDisposable();
    public InterfaceC1540405tn b;
    public InterfaceC1554905w8 c;
    public InterfaceC1558805wl d;
    public AnchorPublicScreenSettingDialog e;
    public InterfaceC1548805v9 f;
    public InterfaceC1548905vA g;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    static {
        C1549405vF.LIZ = new InterfaceC1549605vH() { // from class: X.05vG
            @Override // X.InterfaceC1549605vH
            public final TextPieceTextImage LIZ() {
                return new TextPieceTextImage();
            }
        };
    }

    public final boolean LP0() {
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.LP0();
        }
        return false;
    }

    public final RoomContext Lg() {
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext instanceof RoomContext) {
            return (RoomContext) middlewareRoomContext;
        }
        return null;
    }

    @Override // X.InterfaceC1563005xR
    public final int getInteractLayerHeight() {
        InterfaceC1558805wl interfaceC1558805wl = this.d;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.Hb0();
        }
        return C1621630sBy.LJIL();
    }

    public final Room getRoom() {
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.getRoom();
        }
        return null;
    }

    public final InterfaceC1549305vE Jg() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        LayerContext componentContext = getComponentContext();
        if (componentContext == null || (interfaceC1572905z2LIZ = componentContext.LIZ()) == null) {
            return null;
        }
        return (InterfaceC1549305vE) interfaceC1572905z2LIZ.getAbility(InterfaceC1549305vE.class);
    }

    public final C06O0 Kg() {
        Fragment fragment;
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn == null || (fragment = interfaceC1540405tn.getFragment()) == null) {
            return null;
        }
        return (C06O0) C183P.LIZIZ(fragment, null).LIZ(C06O0.class);
    }

    @Override // X.InterfaceC1543705uK
    public final void dismissInputDialog() {
        C06O0 c06o0Kg;
        InterfaceC1702406ep<InterfaceC1526405rX> interfaceC1702406epZk1;
        C06O0 c06o0Kg2;
        InterfaceC1702406ep<InterfaceC1526405rX> interfaceC1702406epZk12;
        InterfaceC1526405rX value;
        if (Kg() != null && (c06o0Kg = Kg()) != null && (interfaceC1702406epZk1 = c06o0Kg.Zk1()) != null && interfaceC1702406epZk1.getValue() != null && (c06o0Kg2 = Kg()) != null && (interfaceC1702406epZk12 = c06o0Kg2.Zk1()) != null && (value = interfaceC1702406epZk12.getValue()) != null) {
            value.dismissInputDialog();
        }
    }

    @Override // X.InterfaceC1563005xR
    public final boolean isBannerContainerVisible() {
        Element<?> elementAd0;
        InterfaceC1526005rT interfaceC1526005rT;
        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
        if (interfaceC1554905w8 != null && (elementAd0 = interfaceC1554905w8.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getPortraitRightBottomBanner())) != null && (interfaceC1526005rT = (InterfaceC1526005rT) elementAd0.LJFF(InterfaceC1526005rT.class)) != null) {
            return interfaceC1526005rT.LJI();
        }
        return false;
    }

    public final void Ig() {
        boolean z;
        C06OO c06ooLIZ;
        RoomAuthStatus roomAuthStatus;
        Room room;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null && (interfaceC1540405tnLIZIZ.LP0() || interfaceC1540405tnLIZIZ.isAudiencePortrait())) {
            return;
        }
        if (getRoom() != null && (room = getRoom()) != null && room.isMediaRoom() && !LP0()) {
            z = true;
        } else {
            z = false;
        }
        Room room2 = getRoom();
        FrameLayout frameLayout = null;
        if (room2 == null || room2.getRoomAuthStatus() == null) {
            return;
        }
        Room room3 = getRoom();
        if ((room3 != null && (roomAuthStatus = room3.getRoomAuthStatus()) != null && roomAuthStatus.isEnableChat()) || !z) {
            return;
        }
        InterfaceC1558805wl interfaceC1558805wl = this.d;
        if (interfaceC1558805wl != null && (c06ooLIZ = C1558905wm.LIZ(interfaceC1558805wl)) != null) {
            frameLayout = c06ooLIZ.LJFF;
        }
        UIUtils.setViewVisibility(frameLayout, 8);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_comment", "CommentWidget is not load, chat is disabled.");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1543705uK.class);
        }
        RxBus.LIZJ().LIZ(new C1529005rx());
        PublicScreenStyleHelper.LJIILJJIL = false;
        PublicScreenStyleHelper.LJIIJ = 0L;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        if (!this.a.isDisposed()) {
            this.a.dispose();
            this.a.clear();
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b = null;
        this.d = null;
        this.c = null;
        AnchorPublicScreenSettingDialog anchorPublicScreenSettingDialog = this.e;
        if (anchorPublicScreenSettingDialog != null) {
            anchorPublicScreenSettingDialog.dismiss();
        }
        InterfaceC1548805v9 interfaceC1548805v9 = this.f;
        if (interfaceC1548805v9 != null) {
            interfaceC1548805v9.dismissDialog();
        }
        InterfaceC1548905vA interfaceC1548905vA = this.g;
        if (interfaceC1548905vA != null) {
            interfaceC1548905vA.dismissDialog();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LiveMode liveMode;
        InterfaceC1540405tn interfaceC1540405tn;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNm1;
        InterfaceC1549905vK interfaceC1549905vKLIZJ;
        PropertyOwner propertyOwnerFy0;
        Disposable disposableSubscribe;
        PropertyOwner propertyOwnerEs;
        Disposable disposableSubscribe2;
        PropertyOwner propertyOwnerIL;
        Disposable disposableSubscribe3;
        PropertyOwner loadState;
        Disposable disposableLJFF;
        IMessageManager iMessageManager;
        DataCenter dataCenter;
        DataCenter dataCenter2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        GestureDetectLayout gestureDetectLayoutXS;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1543705uK.class, this);
        }
        this.b = C1572805z1.LIZIZ(getComponentContext());
        this.c = C1572805z1.LIZ(getComponentContext());
        this.d = C1572805z1.LJI(getComponentContext());
        boolean zLP0 = LP0();
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        Object objValueOf = null;
        if (interfaceC1540405tn2 != null) {
            liveMode = interfaceC1540405tn2.getLiveMode();
        } else {
            liveMode = null;
        }
        PublicScreenStyleHelper.LJFF(zLP0, liveMode);
        C06O0 c06o0Kg = Kg();
        if (c06o0Kg != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c06o0Kg.c.LIZ(c06o0Kg, C06O0.e[1])) != null) {
            InterfaceC1558805wl interfaceC1558805wl = this.d;
            if (interfaceC1558805wl != null) {
                gestureDetectLayoutXS = interfaceC1558805wl.XS();
            } else {
                gestureDetectLayoutXS = null;
            }
            if (!(gestureDetectLayoutXS instanceof FrameLayout)) {
                gestureDetectLayoutXS = null;
            }
            interfaceC1162304Zu.setValue(gestureDetectLayoutXS);
        }
        C06O0 c06o0Kg2 = Kg();
        if (c06o0Kg2 != null) {
            C183Q.LIZ("CommentContext", c06o0Kg2);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observeForever("cmd_widget_loaded", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("data_room_comment_status", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observe("data_promotion_right_card_container_show", this);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observe("data_bottom_right_state", this);
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            dataCenter7.observe("cmd_video_video_bottom_ready", this);
        }
        if (LP0() && (dataCenter2 = this.dataCenter) != null) {
            dataCenter2.observe("cast_game_panel_height_change", this);
        }
        InterfaceC1540405tn interfaceC1540405tn3 = this.b;
        if (((interfaceC1540405tn3 != null && interfaceC1540405tn3.isAudiencePortrait()) || ((interfaceC1540405tn = this.b) != null && interfaceC1540405tn.LP0())) && (dataCenter = this.dataCenter) != null) {
            dataCenter.observe("cmd_interact_player_view_change", this);
        }
        DataCenter dataCenter8 = this.dataCenter;
        if (dataCenter8 != null) {
            dataCenter8.observe("cmd_data_interact_public_screen_height_change", this);
        }
        DataCenter dataCenter9 = this.dataCenter;
        if (dataCenter9 != null) {
            dataCenter9.observe("data_special_enter_anim_extra_height", this);
        }
        DataCenter dataCenter10 = this.dataCenter;
        if (dataCenter10 != null && (iMessageManager = (IMessageManager) dataCenter10.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.MEMBER.getWsMethod(), this);
            iMessageManager.addMessageListener(MessageType.SKY_EYE_ANCHOR_SET_MESSAGE.getWsMethod(), this);
        }
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
        if (iHostCommerceServiceLive != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shopping-plugin is not init, room_id = ");
            if (getRoom() != null) {
                Room room = getRoom();
                if (room != null) {
                    objValueOf = Long.valueOf(room.getId());
                }
            } else {
                objValueOf = "0";
            }
            sb.append(objValueOf);
            ALogger.w("CommentServiceWidget", StringBuilderCache.release(sb));
            registerRxBus(SendCommentResult.class, new AConsumerS269S0200000_3(this, iHostCommerceServiceLive, 5));
        }
        registerRxBus(C1483580obJ.class, new AConsumerS91S0100000_3(this, 304));
        registerRxBus(C1415705Zg.class, new AConsumerS91S0100000_3(this, 306));
        InterfaceC1540405tn interfaceC1540405tn4 = this.b;
        if (interfaceC1540405tn4 != null && interfaceC1540405tn4.LP0()) {
            registerRxBus(C15791060c.class, new AConsumerS91S0100000_3(this, 309));
        }
        runWithRoomEntered(new ALambdaS887S0100000_3(this, 490));
        InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(getComponentContext());
        if (interfaceC1554905w8LIZ != null && (loadState = interfaceC1554905w8LIZ.getLoadState()) != null && (disposableLJFF = IComponentAbilityKt.LJFF(loadState, new ALambdaS834S0100000_3(this, 222))) != null) {
            RxUtilKt.LIZIZ(disposableLJFF, this.a);
        }
        InterfaceC1540405tn interfaceC1540405tn5 = this.b;
        if (interfaceC1540405tn5 != null && (propertyOwnerIL = interfaceC1540405tn5.IL()) != null && (disposableSubscribe3 = propertyOwnerIL.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 491), 264))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.a);
        }
        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
        if (interfaceC1554905w8 != null && (propertyOwnerEs = interfaceC1554905w8.es()) != null && (disposableSubscribe2 = propertyOwnerEs.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 492), 264))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.a);
        }
        LayerContext componentContext2 = getComponentContext();
        if (componentContext2 != null && (interfaceC1549905vKLIZJ = C1572805z1.LIZJ(componentContext2)) != null && (propertyOwnerFy0 = interfaceC1549905vKLIZJ.Fy0()) != null && (disposableSubscribe = propertyOwnerFy0.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 493), 264))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
        RoomContext roomContextLg = Lg();
        if (roomContextLg != null && (interfaceC1702406epNm1 = roomContextLg.nm1()) != null) {
            interfaceC1702406epNm1.LIZ(new ALambdaS887S0100000_3(this, 494));
        }
        RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS571S0100000_3(this, 12)), this.a);
    }

    public final void onEvent(C15791060c c15791060c) {
        FragmentManager fragmentManagerOx;
        AnchorPublicScreenSettingDialog anchorPublicScreenSettingDialog;
        if (c15791060c != null) {
            if (this.dataCenter != null && ServiceManager.getService(IPublicScreenService.class) != null) {
                String str = c15791060c.LIZ;
                InterfaceC1540405tn interfaceC1540405tn = this.b;
                LiveMode liveMode = null;
                if (interfaceC1540405tn != null) {
                    liveMode = interfaceC1540405tn.getLiveMode();
                }
                AnchorPublicScreenSettingDialog anchorPublicScreenSettingDialog2 = new AnchorPublicScreenSettingDialog(str, liveMode, new ALambdaS834S0100000_3(this, 223));
                this.e = anchorPublicScreenSettingDialog2;
                anchorPublicScreenSettingDialog2.setCommentControlSettingItemProvider(new ALambdaS887S0100000_3(this, 495));
                InterfaceC1540405tn interfaceC1540405tn2 = this.b;
                if (interfaceC1540405tn2 != null && (fragmentManagerOx = interfaceC1540405tn2.ox()) != null && (anchorPublicScreenSettingDialog = this.e) != null) {
                    anchorPublicScreenSettingDialog.open(fragmentManagerOx);
                }
            }
            String str2 = c15791060c.LIZ;
            if (str2 != null) {
                HashMap map = new HashMap();
                map.put("page_from", str2);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screen_message_setting_click", map, Room.class, C274780Aj3.class);
            }
        }
    }

    public final void onEvent(C1415705Zg c1415705Zg) {
        IPublicScreenService iPublicScreenService;
        FragmentManager fragmentManagerOx;
        InterfaceC1548905vA interfaceC1548905vA;
        FragmentManager fragmentManagerOx2;
        InterfaceC1548805v9 interfaceC1548805v9;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        boolean z = false;
        if (LP0()) {
            HashMap map = new HashMap();
            map.put("page_from", c1415705Zg.LIZ);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screen_height_setting_click", map, Room.class, C274780Aj3.class);
            IPublicScreenService iPublicScreenService2 = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
            if (iPublicScreenService2 != null) {
                InterfaceC1549305vE interfaceC1549305vEJg = Jg();
                if (interfaceC1549305vEJg != null) {
                    interfaceC1549305vEJg.rP();
                }
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && (roomSpecificSceneTypeInfo = DataCenterExtensionsKt.room(dataCenter).sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                    z = true;
                }
                InterfaceC1548805v9 interfaceC1548805v9CreateAnchorPublicScreenConfigDialog = iPublicScreenService2.createAnchorPublicScreenConfigDialog(z, C638160Otn.LIZIZ());
                this.f = interfaceC1548805v9CreateAnchorPublicScreenConfigDialog;
                if (interfaceC1548805v9CreateAnchorPublicScreenConfigDialog != null) {
                    interfaceC1548805v9CreateAnchorPublicScreenConfigDialog.setCallback(new InterfaceC16036069n() { // from class: X.05vC
                        @Override // X.InterfaceC16036069n
                        public final void onCancel() {
                            InterfaceC1549305vE interfaceC1549305vEJg2 = this.LIZ.Jg();
                            if (interfaceC1549305vEJg2 != null) {
                                interfaceC1549305vEJg2.MF();
                            }
                        }

                        @Override // X.InterfaceC16036069n
                        public final void LIZ(Integer num, Integer num2) {
                            InterfaceC1549305vE interfaceC1549305vEJg2 = this.LIZ.Jg();
                            if (interfaceC1549305vEJg2 != null) {
                                interfaceC1549305vEJg2.MF();
                            }
                            if (num2 != null) {
                                RxBus.LIZJ().LIZ(new C1587250rIW(false, true, "PublicScreenConfigDialog"));
                            }
                            if (num != null) {
                                RxBus.LIZJ().LIZ(new C1549205vD("PublicScreenConfigDialog"));
                            }
                        }
                    });
                }
                InterfaceC1540405tn interfaceC1540405tn = this.b;
                if (interfaceC1540405tn != null && (fragmentManagerOx2 = interfaceC1540405tn.ox()) != null && (interfaceC1548805v9 = this.f) != null) {
                    interfaceC1548805v9.openDialog(fragmentManagerOx2);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 == null || !interfaceC1540405tn2.isAudiencePortrait() || (iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class)) == null) {
            return;
        }
        InterfaceC1549305vE interfaceC1549305vEJg2 = Jg();
        if (interfaceC1549305vEJg2 != null) {
            interfaceC1549305vEJg2.rP();
        }
        InterfaceC1548905vA interfaceC1548905vACreatePublicScreenStyleSettingDialog = iPublicScreenService.createPublicScreenStyleSettingDialog(this.dataCenter, c1415705Zg.LIZ);
        this.g = interfaceC1548905vACreatePublicScreenStyleSettingDialog;
        if (interfaceC1548905vACreatePublicScreenStyleSettingDialog != null) {
            interfaceC1548905vACreatePublicScreenStyleSettingDialog.setCallback(new C061M() { // from class: X.05vB
                @Override // X.C061M
                public final void onCancel() {
                    InterfaceC1549305vE interfaceC1549305vEJg3 = this.LIZ.Jg();
                    if (interfaceC1549305vEJg3 != null) {
                        interfaceC1549305vEJg3.MF();
                    }
                }

                @Override // X.C061M
                public final void onFinish() {
                    InterfaceC1549305vE interfaceC1549305vEJg3 = this.LIZ.Jg();
                    if (interfaceC1549305vEJg3 != null) {
                        interfaceC1549305vEJg3.MF();
                    }
                }
            });
        }
        InterfaceC1540405tn interfaceC1540405tn3 = this.b;
        if (interfaceC1540405tn3 == null || (fragmentManagerOx = interfaceC1540405tn3.ox()) == null || (interfaceC1548905vA = this.g) == null) {
            return;
        }
        interfaceC1548905vA.openDialog(fragmentManagerOx);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C079R c079r;
        Integer numValueOf;
        InterfaceC1540405tn interfaceC1540405tn;
        Room room;
        RoomAuthStatus roomAuthStatus;
        Integer num;
        C1558305wg c1558305wg;
        InterfaceC1540405tn interfaceC1540405tn2;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn3 = this.b;
        int i = 0;
        if (interfaceC1540405tn3 != null && interfaceC1540405tn3.Qj0()) {
            View viewYw0 = null;
            if (kVData == null || (key = kVData.getKey()) == null) {
                return;
            }
            switch (key.hashCode()) {
                case -1836833765:
                    if (key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData) && (interfaceC1540405tn2 = this.b) != null && interfaceC1540405tn2.isAudienceLandscape()) {
                        Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                        C1722006hz c1722006hz = new C1722006hz(boolLIZ.booleanValue(), 0, "interaction_fragment");
                        c1722006hz.LIZLLL = true;
                        if (VrUtils.LJIIZILJ(this.dataCenter, true)) {
                            c1722006hz.LIZ = true;
                        }
                        RxBus.LIZJ().LIZ(c1722006hz);
                        break;
                    }
                    break;
                case -1477684366:
                    if (key.equals("cmd_data_interact_public_screen_height_change") && (c1558305wg = (C1558305wg) kVData.getData()) != null) {
                        th(c1558305wg, 0);
                        if (LP0()) {
                            this.dataCenter.lambda$put$1("cmd_update_sticker_position", new C1528705ru(c1558305wg.LIZ + c1558305wg.LIZIZ));
                            break;
                        }
                    }
                    break;
                case -1381247050:
                    if (key.equals("data_promotion_right_card_container_show")) {
                        C1543505uI.LIZJ(this.dataCenter, "DATA_PROMOTION_RIGHT_CARD_CONTAINER_SHOW");
                        break;
                    }
                    break;
                case -1130046128:
                    if (key.equals("cmd_interact_player_view_change")) {
                        C1543505uI.LIZJ(this.dataCenter, "CMD_INTERACT_PLAYER_VIEW_CHANGE");
                        break;
                    }
                    break;
                case -500046878:
                    if (key.equals("data_special_enter_anim_extra_height") && (num = (Integer) kVData.getData()) != null) {
                        int iIntValue = num.intValue();
                        C1558305wg c1558305wg2 = (C1558305wg) this.dataCenter.get("cmd_data_interact_public_screen_height_change", (String) null);
                        if (c1558305wg2 != null) {
                            th(c1558305wg2, iIntValue);
                            break;
                        }
                    }
                    break;
                case 985679695:
                    if (key.equals("data_bottom_right_state")) {
                        C1543505uI.LIZJ(this.dataCenter, "DATA_BOTTOM_RIGHT_MINI_APP_STATE");
                        break;
                    }
                    break;
                case 1370395648:
                    if (key.equals("cast_game_panel_height_change")) {
                        C1543505uI.LIZ(this.dataCenter, "platform_height_change");
                        break;
                    }
                    break;
                case 1871873441:
                    if (key.equals("data_room_comment_status") && (interfaceC1540405tn = this.b) != null && interfaceC1540405tn.isAudienceLandscape() && (room = getRoom()) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null) {
                        InterfaceC1558805wl interfaceC1558805wl = this.d;
                        if (interfaceC1558805wl != null) {
                            viewYw0 = interfaceC1558805wl.yw0();
                        }
                        if (!roomAuthStatus.enableChat) {
                            i = 8;
                        }
                        UIUtils.setViewVisibility(viewYw0, i);
                        break;
                    }
                    break;
                case 2049358204:
                    if (key.equals("cmd_video_video_bottom_ready") && (c079r = (C079R) kVData.getData()) != null && (numValueOf = Integer.valueOf(c079r.LIZIZ)) != null && numValueOf.intValue() <= 0) {
                        C1543505uI.LIZ(this.dataCenter, "CMD_VIDEO_BOTTOM_READY");
                        break;
                    }
                    break;
            }
        }
    }

    public final void onEvent(final C1483580obJ event) {
        C06OO c06ooLIZ;
        C1631206Kd c1631206KdLIZ;
        MutableLiveData<C060J> mutableLiveData;
        int iMax;
        GestureDetectLayout gestureDetectLayoutXS;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        Fragment fragment;
        C06OO c06ooLIZ2;
        C1567305y8 c1567305y8;
        C1641106Ny c1641106Ny;
        InterfaceC1162704Zy<View.OnTouchListener> interfaceC1162704ZyAl1;
        View.OnTouchListener value;
        View rootView;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext());
        if (interfaceC1558805wlLJI != null && (rootView = interfaceC1558805wlLJI.getRootView()) != null) {
            TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.05vJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1613830rzO interfaceC1613830rzOLIZLLL;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLLLII;
                    if (this.a.dataCenter != null) {
                        IService service = ServiceManager.getService(ILinkServiceExternal.class);
                        Intrinsics.checkNotNull(service);
                        ((ILinkServiceExternal) service).updateKeyboardStatus(event.LIZIZ);
                        this.a.dataCenter.lambda$put$1("data_keyboard_status", Boolean.valueOf(event.LIZIZ));
                        this.a.dataCenter.lambda$put$1("data_keyboard_status_douyin", Boolean.valueOf(event.LIZIZ));
                        C1627510sLS c1627510sLS = this.a.dataContext;
                        if (c1627510sLS != null && (interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS)) != null && (interfaceC1162204ZtLLLII = interfaceC1613830rzOLIZLLL.LLLII()) != null) {
                            interfaceC1162204ZtLLLII.setValue(Boolean.valueOf(event.LIZIZ));
                        }
                    }
                }
            });
        }
        C15837061w c15837061w = null;
        int i = 0;
        if (event.LIZIZ) {
            InterfaceC1558805wl interfaceC1558805wl = this.d;
            if (interfaceC1558805wl != null && (c06ooLIZ2 = C1558905wm.LIZ(interfaceC1558805wl)) != null) {
                c06ooLIZ2.LJI.setVisibility(0);
                LayerContext componentContext = getComponentContext();
                if ((componentContext instanceof C1567305y8) && (c1567305y8 = (C1567305y8) componentContext) != null && (c1641106Ny = c1567305y8.LJIIJJI) != null && (interfaceC1162704ZyAl1 = c1641106Ny.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c06ooLIZ2.LJI, value);
                }
            }
        } else {
            InterfaceC1558805wl interfaceC1558805wl2 = this.d;
            if (interfaceC1558805wl2 != null && (c06ooLIZ = C1558905wm.LIZ(interfaceC1558805wl2)) != null) {
                c06ooLIZ.LJI.setVisibility(8);
            }
        }
        LayerContext componentContext2 = getComponentContext();
        if (componentContext2 != null && (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(componentContext2)) != null && (fragment = interfaceC1540405tnLIZIZ.getFragment()) != null) {
            c15837061w = (C15837061w) ViewModelProviders.of(fragment).get(C15837061w.class);
        }
        int i2 = event.LIZ;
        if (event.LIZIZ) {
            InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
            if (interfaceC1540405tnLIZIZ2 != null && (interfaceC1540405tnLIZIZ2.LP0() || interfaceC1540405tnLIZIZ2.isAudiencePortrait())) {
                int iLIZJ = (-i2) - C1621630sBy.LIZJ(4.0f);
                try {
                    Context context = getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), R.id.content);
                    Rect rect = new Rect();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
                    int i3 = rect.bottom;
                    Rect rect2 = new Rect();
                    InterfaceC1558805wl interfaceC1558805wlLJI2 = C1572805z1.LJI(getComponentContext());
                    if (interfaceC1558805wlLJI2 != null && (gestureDetectLayoutXS = interfaceC1558805wlLJI2.XS()) != null) {
                        gestureDetectLayoutXS.getGlobalVisibleRect(rect2);
                    }
                    iMax = (int) Math.max(i3 - rect2.bottom, 0.0d);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.CommentServiceWidget", "gexlivbothe", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("CommentServiceWidget", "getExtraLiveBottomHeight error: " + e);
                }
                if (iMax <= 0) {
                    i = iLIZJ;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getExtraLiveBottomHeight:");
                    sb.append(iMax);
                    ALogger.i("CommentServiceWidget", StringBuilderCache.release(sb));
                    i = iMax + iLIZJ;
                }
            } else {
                int i4 = -(i2 + C1621630sBy.LIZJ(48.0f));
                InterfaceC1558805wl interfaceC1558805wl3 = this.d;
                if (interfaceC1558805wl3 == null || C1558905wm.LIZ(interfaceC1558805wl3) == null) {
                    i = i4;
                }
            }
        }
        if (c15837061w != null && (mutableLiveData = c15837061w.b) != null) {
            mutableLiveData.setValue(new C060J(i));
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new C1559205wp(i, event));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        InterfaceC1702406ep<InterfaceC1526405rX> interfaceC1702406epZk1;
        C06O0 c06o0Kg;
        InterfaceC1702406ep<InterfaceC1526405rX> interfaceC1702406epZk12;
        InterfaceC1526405rX value;
        C06O0 c06o0Kg2;
        InterfaceC1702406ep<InterfaceC1526405rX> interfaceC1702406epZk13;
        C06O0 c06o0Kg3;
        InterfaceC1702406ep<InterfaceC1526405rX> interfaceC1702406epZk14;
        InterfaceC1526405rX value2;
        AbstractC1602990rhu abstractC1602990rhu;
        long id;
        if (iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            messageMethod = "";
        }
        if (Intrinsics.areEqual(messageMethod, MessageType.MEMBER.getWsMethod())) {
            if ((iMessage instanceof BaseLiveMessage) && (abstractC1602990rhu = (AbstractC1602990rhu) iMessage) != null) {
                Room room = getRoom();
                if (room != null) {
                    id = room.getId();
                } else {
                    id = 0;
                }
                if (!abstractC1602990rhu.isCurrentRoom(id)) {
                    return;
                }
            }
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.MemberMessage");
            C1621690sC4 c1621690sC4 = (C1621690sC4) iMessage;
            User user = c1621690sC4.getUser();
            long action = c1621690sC4.getAction();
            if (user != null && UserIdCompat.Companion.compareEqual(user.getIdStr(), ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr())) {
                if (3 != action && 9 != action) {
                    if ((4 == action || 10 == action) && (c06o0Kg2 = Kg()) != null && (interfaceC1702406epZk13 = c06o0Kg2.Zk1()) != null && interfaceC1702406epZk13.getValue() != null && (c06o0Kg3 = Kg()) != null && (interfaceC1702406epZk14 = c06o0Kg3.Zk1()) != null && (value2 = interfaceC1702406epZk14.getValue()) != null) {
                        value2.zg(false);
                        return;
                    }
                    return;
                }
                C06O0 c06o0Kg4 = Kg();
                if (c06o0Kg4 != null && (interfaceC1702406epZk1 = c06o0Kg4.Zk1()) != null && interfaceC1702406epZk1.getValue() != null && (c06o0Kg = Kg()) != null && (interfaceC1702406epZk12 = c06o0Kg.Zk1()) != null && (value = interfaceC1702406epZk12.getValue()) != null) {
                    value.zg(true);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(messageMethod, MessageType.SKY_EYE_ANCHOR_SET_MESSAGE.getWsMethod()) && (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext())) != null && interfaceC1540405tnLIZIZ.LP0()) {
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.SkyEyeAnchorSetMessage");
            C1440005db c1440005db = XiaoAnSettingDialog.Companion;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1440005db.getClass();
            C1440005db.LIZ(dataCenter, context, (SkyEyeAnchorSetMessage) iMessage);
        }
    }

    public final void onEvent(SendCommentResult event, IHostCommerceServiceLive service) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(service, "service");
        service.sendMessage(new JSONObject().put("SendTextEvent", true), null);
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void th(C1558305wg c1558305wg, int i) {
        LiveMode liveMode;
        Room room;
        Map<String, Long> map;
        DataCenter dataCenter;
        C672110QHu c672110QHu;
        IInteractService iInteractService;
        int i2 = c1558305wg.LIZ - c1558305wg.LIZJ;
        int i3 = c1558305wg.LIZIZ;
        InterfaceC1540405tn interfaceC1540405tn = this.b;
        if (interfaceC1540405tn != null) {
            liveMode = interfaceC1540405tn.getLiveMode();
        } else {
            liveMode = null;
        }
        int iLIZJ = 0;
        boolean z = true;
        if ((liveMode == LiveMode.AUDIO || ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.currentUILayoutNeedAdjustCommentHeight())) && ((room = getRoom()) == null || (map = room.linkMap) == null || !map.containsKey(ProfileManager.VERSION))) {
            return;
        }
        C1528105ro c1528105ro = new C1528105ro();
        int iLJIIIIZZ = i2 + i3;
        RoomContext roomContextLg = Lg();
        if (roomContextLg == null || !roomContextLg.LLFZ()) {
            iLJIIIIZZ += C1621630sBy.LJIIIIZZ(com.ss.android.ugc.aweme.R.dimen.__res_0x7f070ba5);
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.b;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait() && PadConfigUtils.LIZJ() && !OrientationUtils.LJIIL() && (dataCenter = this.dataCenter) != null && (c672110QHu = (C672110QHu) dataCenter.get("cmd_multi_state_change", (String) null)) != null) {
            if (c672110QHu.LJ != 1) {
                z = false;
            }
            int i4 = c672110QHu.LJII;
            Boolean bool = (Boolean) this.dataCenter.get("cmd_multi_room_pk_state_change", (String) Boolean.FALSE);
            if (z) {
                if (!bool.booleanValue() && i4 == 4) {
                    iLIZJ = C1621630sBy.LIZJ(56.0f);
                } else if (z) {
                    if (!bool.booleanValue() && i4 == 3) {
                        iLIZJ = C1621630sBy.LIZJ(12.0f);
                    } else if (bool.booleanValue() && i4 >= 3) {
                        iLIZJ = C1621630sBy.LIZJ(56.0f);
                    }
                }
            }
        }
        c1528105ro.LIZ = iLJIIIIZZ + iLIZJ + i;
        this.dataCenter.lambda$put$1("cmd_normal_gift_layout_bottom_margin_update", c1528105ro);
    }
}
