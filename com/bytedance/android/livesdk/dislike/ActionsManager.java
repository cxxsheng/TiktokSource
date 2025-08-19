package com.bytedance.android.livesdk.dislike;

import X.C04WM;
import X.C04WQ;
import X.C04YG;
import X.C06U1;
import X.C06U2;
import X.C078V;
import X.C07FO;
import X.C07FQ;
import X.C07FT;
import X.C07FU;
import X.C07MK;
import X.C07MS;
import X.C07MT;
import X.C07MU;
import X.C1408020mdR;
import X.C1624610sGm;
import X.C1656706Ty;
import X.C1673506aA;
import X.C1794006tb;
import X.C1797006u5;
import X.C1802406ux;
import X.C18558078n;
import X.C1891107Mc;
import X.C1952607e5;
import X.C270180Abd;
import X.C282040Aul;
import X.C914140Zmr;
import X.C946840adb;
import X.InterfaceC1460840o0d;
import X.InterfaceC1702306eo;
import X.InterfaceC1787506sY;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.base.model.longpresspanel.ItemConfig;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.AddWidgetAction;
import com.bytedance.android.livesdk.dislike.action.FollowAction;
import com.bytedance.android.livesdk.dislike.action.NotifyAction;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dislike.action.RecommendToFriendsAction;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.model.DislikeConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.UserApi;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ActionsManager {
    public static final /* synthetic */ int LJI = 0;
    public final InterfaceC1787506sY LIZ;
    public final Room LIZIZ;
    public final String LIZJ;
    public final DataCenter LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;

    public final C07MU LJIILL() {
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f0866d0, R.string.__res_0x7f11a56d, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.06Tz
            public final ActionsManager LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.LJ = this;
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZ(View v) {
                String strLIZJ;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(v, "v");
                RxBus.LIZJ().LIZ(new C1545505uc(4, this.LIZIZ, this.LJ.LIZJ, null, false, 24));
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                String str3 = "";
                if (!filter.getMap().containsKey("enter_from_merge")) {
                    strLIZJ = "";
                } else {
                    strLIZJ = filter.getMap().get("enter_from_merge");
                }
                if (!filter.getMap().containsKey("enter_method")) {
                    str = "";
                } else {
                    str = filter.getMap().get("enter_method");
                }
                if (!filter.getMap().containsKey("action_type")) {
                    str2 = "";
                } else {
                    str2 = filter.getMap().get("action_type");
                }
                if (LiveFlavorUtils.isDouyin) {
                    strLIZJ = C18452074l.LIZJ();
                }
                HashMap map = new HashMap();
                map.put("enter_from_merge", strLIZJ);
                map.put("enter_method", str);
                map.put("action_type", str2);
                map.put("share_platform", "long_press");
                map.put("event_page", "live_detail");
                map.put("is_vr_machine", VrUtils.LJIIJJI(this.LJ.LIZLLL));
                String str4 = filter.getMap().get("is_second_label");
                if (str4 == null) {
                    str4 = "";
                }
                map.put("is_second_label", str4);
                String str5 = filter.getMap().get("is_self_shared");
                if (str5 != null) {
                    str3 = str5;
                }
                map.put("is_self_shared", str3);
                C2359291HGy.LIZLLL().sendLog("livesdk_share", map, Room.class, LiveAdLog.inst());
            }
        }, ItemType.MORE_FRIENDS);
    }

    public static boolean LIZ() {
        InterfaceC1460840o0d controlServiceExternal;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (controlServiceExternal = iLinkServiceExternal.getControlServiceExternal()) != null && C270180Abd.LIZ(controlServiceExternal.LIZJ(), 64) && new SSettingKey<Boolean>() { // from class: X.07FR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final C07MU LJIIJ() {
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ecc, R.string.__res_0x7f119553, DislikeConfigUtils.getConfig().LIZLLL(), DislikeConfigUtils.shouldShowGuide(), false, false, null, 112), new C1802406ux(this), ItemType.OPT_RECOMMEND);
    }

    public final C07MU LJIIL() {
        final ImageRecognitionButton imageRecognitionButtonLIZLLL;
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null && (imageRecognitionButtonLIZLLL = C1624610sGm.LIZLLL(dataCenter)) != null) {
            return new C07MU(new C1891107Mc(imageRecognitionButtonLIZLLL.getIconRes(), imageRecognitionButtonLIZLLL.getDescRes(), null, false, false, imageRecognitionButtonLIZLLL.canShowRedDot(), null, 92), new OptionAction(this) { // from class: X.06v1
                @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                public final void LIZJ() {
                    super.LIZJ();
                    imageRecognitionButtonLIZLLL.onHide();
                }

                @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                public final void LIZLLL(Function1<? super Map<String, ? extends Object>, Unit> function1) {
                    imageRecognitionButtonLIZLLL.onShow();
                }

                @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    imageRecognitionButtonLIZLLL.onClick(v);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    this.LIZLLL = true;
                }
            }, ItemType.IMAGE_RECOGNITION);
        }
        return null;
    }

    public final C07MU LJ() {
        User owner;
        Boolean boolValueOf;
        List<String> list = this.LJ;
        if (list != null && !list.contains("dislike")) {
            return null;
        }
        Room room = this.LIZIZ;
        if (room != null && (owner = room.getOwner()) != null && (boolValueOf = Boolean.valueOf(owner.isFollowing())) != null && boolValueOf.booleanValue() && LJJIFFI(true)) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ecb, R.string.__res_0x7f11954c, null, false, false, false, null, 124), new C06U1(this), ItemType.DISLIKE_ANCHOR);
    }

    public final C07MU LJFF() {
        User owner;
        Boolean boolValueOf;
        List<String> list = this.LJ;
        if (list != null && !list.contains("dislike")) {
            return null;
        }
        Room room = this.LIZIZ;
        if (room != null && (owner = room.getOwner()) != null && (boolValueOf = Boolean.valueOf(owner.isFollowing())) != null && boolValueOf.booleanValue() && LJJIFFI(true)) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086eca, R.string.__res_0x7f11954e, null, false, false, false, null, 124), new C06U2(this), ItemType.DISLIKE_CONTENT);
    }

    public final C07MU LJIIIIZZ() {
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin() || !C07FQ.LIZ.getValue().booleanValue() || C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE)) {
            return null;
        }
        C078V c078vLJFF = C1673506aA.LJFF();
        if ((c078vLJFF.LJIJJLI(ToolbarButton.GROUP_PURCHASE) || c078vLJFF.LJIJJLI(ToolbarButton.GROUP_PURCHASE_MORE) || c078vLJFF.LJIJJLI(ToolbarButton.GROUP_PURCHASE_AUDIENCE)) && ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).shouldShowLocalPromotion()) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086f8b, R.string.__res_0x7f11a56a, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.07D4
            public final ActionsManager LJ;
            public final int LJFF;

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZLLL(Function1<? super Map<String, ? extends Object>, Unit> function1) {
                C07D3.LIZIZ(this.LJFF);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.LJ = this;
                this.LJFF = 6;
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZ(View v) {
                long id;
                Context context;
                Room room;
                User owner;
                Intrinsics.checkNotNullParameter(v, "v");
                Room room2 = this.LJ.LIZIZ;
                if (room2 != null) {
                    id = room2.getId();
                } else {
                    id = 0;
                }
                String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
                if (new SSettingKey<Boolean>() { // from class: X.07D5
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && ((room = this.LJ.LIZIZ) == null || (owner = room.getOwner()) == null || (secUid = owner.getSecUid()) == null)) {
                    secUid = "";
                }
                C07D3.LIZ();
                InterfaceC1787506sY interfaceC1787506sY = this.LJ.LIZ;
                if (interfaceC1787506sY != null && (context = interfaceC1787506sY.getContext()) != null) {
                    C07D3.LIZJ(id, context, secUid);
                }
            }
        }, ItemType.DOU_PLUS);
    }

    public static boolean LJJIFFI(boolean z) {
        if (z) {
            return false;
        }
        Boolean value = C07FT.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public final C07MU LJIIZILJ(boolean z) {
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "OPT_RECOMMEND".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ecc, R.string.__res_0x7f11a56f, null, false, false, false, null, 124), new C1802406ux(this), ItemType.OPT_RECOMMEND);
    }

    public final C07MU LJI(boolean z) {
        int i;
        User owner;
        Boolean boolValueOf;
        List<String> list = this.LJ;
        if (list != null && !list.contains("dislike")) {
            return null;
        }
        Room room = this.LIZIZ;
        if (room != null && (owner = room.getOwner()) != null && (boolValueOf = Boolean.valueOf(owner.isFollowing())) != null && boolValueOf.booleanValue() && LJJIFFI(z)) {
            return null;
        }
        if (z) {
            i = R.drawable.__res_0x7f086eca;
        } else {
            i = R.drawable.__res_0x7f0866dd;
        }
        return new C07MU(new C1891107Mc(i, R.string.__res_0x7f11a7b2, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.06sW
            public final ActionsManager LJ;
            public final ActionsManager LJFF;

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final LoginGuideScene LJFF() {
                return C1787406sX.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                this.LJ = this;
                this.LJFF = this;
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZIZ(View v) {
                InterfaceC1787506sY interfaceC1787506sY;
                Intrinsics.checkNotNullParameter(v, "v");
                if (DislikeConfigUtils.isMoreDislikeItems() || ((interfaceC1787506sY = this.LJFF.LIZ) != null && interfaceC1787506sY.LIZIZ())) {
                    LIZ(v);
                } else {
                    super.LIZIZ(v);
                }
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZ(View v) throws JSONException {
                boolean z2;
                InterfaceC1787506sY interfaceC1787506sY;
                C07MY c07my;
                ImageView imageView;
                String anchorId;
                Intrinsics.checkNotNullParameter(v, "v");
                String creativeId = LiveAdLog.inst().getCreativeId();
                Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
                if (creativeId.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String idStr = null;
                if (z2) {
                    String creativeId2 = LiveAdLog.inst().getCreativeId();
                    Intrinsics.checkNotNullExpressionValue(creativeId2, "getCreativeId(...)");
                    if (creativeId2.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        Room room2 = this.LIZIZ;
                        if (room2 != null) {
                            anchorId = room2.getAnchorId();
                        } else {
                            anchorId = null;
                        }
                        jSONObject.put("anchor_id", anchorId);
                        Room room3 = this.LIZIZ;
                        if (room3 != null) {
                            idStr = room3.getIdStr();
                        }
                        jSONObject.put("room_id", idStr);
                        jSONObject.put("enter_from_merge", C18452074l.LIZJ());
                        jSONObject.put("enter_method", C18452074l.LIZLLL());
                        jSONObject.put("action_type", C18452074l.LIZIZ());
                        jSONObject.put("is_dou_plus_ad", LiveAdLog.inst().isDouplusAd());
                        HashMap map = new HashMap();
                        map.put("value", LiveAdLog.inst().getCreativeId());
                        map.put("ad_id", LiveAdLog.inst().getAdId());
                        map.put("log_extra", LiveAdLog.inst().getLogExtra());
                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.putAdExtra(jSONObject);
                        extraObtain.putAll(map);
                        extraObtain.put("refer", "dislike_longpress");
                        iLiveDouPlusService.logEvent(true, "live_ad", "otherclick", extraObtain.map());
                    }
                }
                InterfaceC1787506sY interfaceC1787506sY2 = this.LJFF.LIZ;
                if (interfaceC1787506sY2 != null && interfaceC1787506sY2.LIZIZ()) {
                    if ((v instanceof C07MY) && (c07my = (C07MY) v) != null && (imageView = c07my.b) != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f085f78);
                    }
                    this.LJFF.LIZ.LIZ();
                    LJI(false);
                    return;
                }
                if (DislikeConfigUtils.isMoreDislikeItems()) {
                    ActionsManager actionsManager = this.LJFF;
                    if (actionsManager != null && (interfaceC1787506sY = actionsManager.LIZ) != null) {
                        interfaceC1787506sY.refreshData();
                    }
                    LJI(true);
                    return;
                }
                if (C635910OqA.LIZIZ()) {
                    Lazy lazy = DispatchLogUtil.LIZ;
                    DispatchLogUtil.LIZLLL(0, DispatchLogUtil.InstanceType.DISLIKE);
                    RxBus.LIZJ().LIZ(new LiveEvent(37, this.LIZIZ, true));
                    LJI(false);
                    return;
                }
                RxBus.LIZJ().LIZ(new LiveEvent(37, this.LIZIZ));
                LJI(false);
            }

            public final void LJI(boolean z2) {
                String strLIZJ;
                String str;
                String str2;
                String ownerUserIdString;
                Object obj;
                Room room2;
                String requestId;
                C274770Aj2 c274770Aj2;
                String strLIZJ2;
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                String str3 = "";
                if (!filter.getMap().containsKey("enter_from_merge")) {
                    strLIZJ = "";
                } else {
                    strLIZJ = filter.getMap().get("enter_from_merge");
                }
                if (!filter.getMap().containsKey("enter_method")) {
                    str = "";
                } else {
                    str = filter.getMap().get("enter_method");
                }
                if (!filter.getMap().containsKey("action_type")) {
                    str2 = "";
                } else {
                    str2 = filter.getMap().get("action_type");
                }
                if (filter.getMap().containsKey("video_id")) {
                    str3 = filter.getMap().get("video_id");
                }
                if (LiveFlavorUtils.isDouyin) {
                    strLIZJ = C18452074l.LIZJ();
                }
                HashMap map = new HashMap();
                map.put("enter_from_merge", strLIZJ);
                map.put("enter_method", str);
                map.put("action_type", str2);
                map.put("request_page", "long_press");
                Room room3 = this.LIZIZ;
                String anchorId = null;
                if (room3 != null) {
                    ownerUserIdString = room3.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                map.put("to_user_id", ownerUserIdString);
                map.put("event_page", "live_detail");
                map.put("is_vr_machine", VrUtils.LJIIJJI(this.LJ.LIZLLL));
                map.put("video_id", str3);
                String str4 = ProfileManager.VERSION;
                if (!z2) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_expand", obj);
                if (z2) {
                    map.put("layer_show_page", "live_detail");
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_dislike_sort_show", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst());
                } else {
                    InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if ((filter2 instanceof C274770Aj2) && (c274770Aj2 = (C274770Aj2) filter2) != null && (strLIZJ2 = c274770Aj2.LIZJ()) != null && strLIZJ2.length() > 0) {
                        map.put("group_member_id", strLIZJ2);
                    }
                    if (C0BXH.LIZ.getValue().booleanValue() && (room2 = this.LIZIZ) != null && (requestId = room2.getRequestId()) != null) {
                        map.put("request_id", requestId);
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map, C274780Aj3.class, Room.class, LiveShareLog.class, LiveAdLog.inst(), ReportPkParamLog.Companion.generateFromCompat(multiDataHolderExternal.d0()));
                    C2359291HGy.LIZLLL().sendLog("live_dislike", map, C274780Aj3.class, Room.class, LiveAdLog.inst());
                }
                HashMap map2 = new HashMap(map);
                Room room4 = this.LJ.LIZIZ;
                if (room4 != null) {
                    anchorId = room4.getAnchorId();
                }
                map2.put("anchor_id", String.valueOf(anchorId));
                map2.put("event_page", "live_detail");
                if (!z2) {
                    str4 = "0";
                }
                map2.put("is_second_reason", str4);
                C2359291HGy.LIZLLL().sendLog("livesdk_dislike_entrance_click", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
                if (C04PS.LIZ.getValue().LIZ()) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_dislike_entrance_click_v2", map2, C274780Aj3.class, Room.class, LiveAdLog.inst());
                }
            }
        }, ItemType.DISLIKE);
    }

    public final C07MU LJIILJJIL(boolean z) {
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "FLOAT_WINDOW".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> list2 = C914140Zmr.LIZ;
        if (!C914140Zmr.LIZ()) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ed3, R.string.__res_0x7f11a56c, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.06rx
            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final LoginGuideScene LJFF() {
                return C1783906ry.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
            {
                /*
                    r7 = this;
                    java.lang.String r0 = "actionsManager"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r7.<init>(r8)
                    java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
                    com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                    com.bytedance.android.livesdk.ktvapi.IKtvService r2 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r2
                    java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                    com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
                    X.0oe3 r0 = r0.user()
                    java.lang.String r1 = r0.getCurrentUserIdStr()
                    java.lang.String r0 = "getCurrentUserIdStr(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    boolean r3 = r2.isUserSelectMusic(r1)
                    X.0C7H r0 = X.C0C7H.LJIIJ()
                    T r1 = r0.LIZIZ
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    r4 = 1
                    r6 = 2
                    if (r1 == 0) goto L84
                    int r0 = r1.intValue()
                    if (r0 != r6) goto L7b
                    java.lang.String r2 = "link"
                L3d:
                    java.util.HashMap r5 = new java.util.HashMap
                    r5.<init>()
                    java.lang.String r1 = "position"
                    java.lang.String r0 = "long_press_panel"
                    r5.put(r1, r0)
                    if (r3 == 0) goto L78
                    java.lang.String r1 = "1"
                L4d:
                    java.lang.String r0 = "is_song_order"
                    r5.put(r0, r1)
                    java.lang.String r0 = "link_status"
                    r5.put(r0, r2)
                    kotlin.Lazy<com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger> r0 = com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger.LIZ
                    com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger r0 = X.C04KN.LIZ()
                    r0.getClass()
                    com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
                    java.lang.Object[] r2 = new java.lang.Object[r6]
                    X.0Aj3 r1 = new X.0Aj3
                    r1.<init>()
                    r0 = 0
                    r2[r0] = r1
                    java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
                    r2[r4] = r0
                    java.lang.String r0 = "livesdk_mini_window_open_icon_show"
                    r3.sendLog(r0, r5, r2)
                    return
                L78:
                    java.lang.String r1 = "0"
                    goto L4d
                L7b:
                    int r0 = r1.intValue()
                    if (r0 != r4) goto L84
                    java.lang.String r2 = "apply"
                    goto L3d
                L84:
                    java.lang.String r2 = "other"
                    goto L3d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1783806rx.<init>(com.bytedance.android.livesdk.dislike.ActionsManager):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "v"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
                    com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                    com.bytedance.android.livesdk.ktvapi.IKtvService r2 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r2
                    java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                    com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
                    X.0oe3 r0 = r0.user()
                    java.lang.String r1 = r0.getCurrentUserIdStr()
                    java.lang.String r0 = "getCurrentUserIdStr(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    boolean r6 = r2.isUserSelectMusic(r1)
                    X.0C7H r0 = X.C0C7H.LJIIJ()
                    T r1 = r0.LIZIZ
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L85
                    int r0 = r1.intValue()
                    if (r0 != r3) goto L7c
                    java.lang.String r2 = "link"
                L3a:
                    java.util.HashMap r5 = new java.util.HashMap
                    r5.<init>()
                    java.lang.String r1 = "position"
                    java.lang.String r0 = "long_press_panel"
                    r5.put(r1, r0)
                    if (r6 == 0) goto L79
                    java.lang.String r1 = "1"
                L4a:
                    java.lang.String r0 = "is_song_order"
                    r5.put(r0, r1)
                    java.lang.String r0 = "link_status"
                    r5.put(r0, r2)
                    kotlin.Lazy<com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger> r0 = com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger.LIZ
                    com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger r0 = X.C04KN.LIZ()
                    r0.getClass()
                    com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
                    java.lang.Object[] r1 = new java.lang.Object[r3]
                    X.0Aj3 r0 = new X.0Aj3
                    r0.<init>()
                    r3 = 0
                    r1[r3] = r0
                    java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
                    r1[r4] = r0
                    java.lang.String r0 = "livesdk_mini_window_open_icon_click"
                    r2.sendLog(r0, r5, r1)
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LIZIZ
                    if (r0 != 0) goto L88
                    return
                L79:
                    java.lang.String r1 = "0"
                    goto L4a
                L7c:
                    int r0 = r1.intValue()
                    if (r0 != r4) goto L85
                    java.lang.String r2 = "apply"
                    goto L3a
                L85:
                    java.lang.String r2 = "other"
                    goto L3a
                L88:
                    boolean r0 = X.C310600Bzj.LIZ()
                    if (r0 == 0) goto L99
                    r0 = 2131864752(0x7f11acb0, float:1.936347E38)
                    java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
                    com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
                    return
                L99:
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LIZIZ
                    if (r0 == 0) goto Lbe
                    boolean r0 = r0.isLiveTypeAudio()
                    if (r0 != r4) goto Lbe
                    X.0C7H r0 = X.C0C7H.LJIIJ()
                    T r0 = r0.LIZIZ
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 == 0) goto Lbe
                    int r0 = r0.intValue()
                    if (r0 != 0) goto Lbe
                    r0 = 2131857515(0x7f11906b, float:1.9348792E38)
                    java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
                    com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
                    return
                Lbe:
                    android.content.Context r1 = r8.getContext()
                    if (r1 == 0) goto Ldb
                    boolean r0 = com.bytedance.android.livesdk.floatwindow.PermissionUtil.hasOverlayPermission(r1)
                    if (r0 == 0) goto Ldc
                    java.util.HashMap r2 = new java.util.HashMap
                    r2.<init>()
                    java.lang.String r1 = "open_source"
                    java.lang.String r0 = "long_press"
                    r2.put(r1, r0)
                    java.util.List<kotlin.Pair<com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor, java.lang.Integer>> r0 = X.C914140Zmr.LIZ
                    X.C914140Zmr.LIZJ(r3, r2)
                Ldb:
                    return
                Ldc:
                    X.C940140aSn.LJFF(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1783806rx.LIZ(android.view.View):void");
            }
        }, ItemType.FLOAT_WINDOW);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.06u5] */
    public final C1797006u5 LJIJI(boolean z) {
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "RECOMMEND_TO_FRIENDS".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        Room room = this.LIZIZ;
        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = C1794006tb.LIZIZ();
        if (iLiveRecommendToFriendsServiceLIZIZ == null || !iLiveRecommendToFriendsServiceLIZIZ.canShowItem(room) || !((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            return null;
        }
        final RecommendToFriendsAction recommendToFriendsAction = new RecommendToFriendsAction(this);
        final ItemType itemType = ItemType.RECOMMEND_TO_FRIENDS;
        return new C07MS(itemType, recommendToFriendsAction) { // from class: X.06u5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemType, recommendToFriendsAction);
                Intrinsics.checkNotNullParameter(recommendToFriendsAction, "optionAction");
                Intrinsics.checkNotNullParameter(itemType, "identity");
            }
        };
    }

    public final C07MU LJIJJ(boolean z) {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "SCREEN_RECORD".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        if (!C1952607e5.LJFF(this.LIZIZ, false)) {
            return null;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
            return null;
        }
        List<String> list2 = this.LJ;
        if (list2 != null && !list2.contains("screen_record")) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ecf, R.string.__res_0x7f119551, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.06Tw
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                RxBus.LIZJ().LIZ(new C15810060v(this.LIZIZ));
            }
        }, ItemType.SCREEN_RECORD);
    }

    public final C07MU LJIJJLI(boolean z) {
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "REPORT".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        List<String> list2 = this.LJ;
        if (list2 != null && !list2.contains("report")) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ed0, R.string.__res_0x7f119552, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.06m9
            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final LoginGuideScene LJFF() {
                return C1861307Aq.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Object obj;
                String str;
                int i;
                String str2;
                LiveMode streamType;
                User owner;
                User owner2;
                String secUid;
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
                HashMap map = new HashMap();
                IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
                Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
                if (this.LIZIZ != null) {
                    map.put("report_type", "report_anchor");
                    map.put("show_type", "keep_press");
                    Room room = this.LIZIZ;
                    map.put("to_user_id", (room == null || (owner2 = room.getOwner()) == null || (secUid = owner2.getSecUid()) == null) ? "" : secUid);
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter.getMap().containsKey("video_id")) {
                        String str3 = filter.getMap().get("video_id");
                        map.put("video_id", str3 != null ? str3 : "");
                    }
                    boolean zIsVcdContentAuthorized = currentUser.isVcdContentAuthorized();
                    String str4 = ProfileManager.VERSION;
                    if (!zIsVcdContentAuthorized) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map.put("is_reporting_user_authorized", obj);
                    Room room2 = this.LIZIZ;
                    map.put("is_reported_user_authorized", (room2 == null || (owner = room2.getOwner()) == null || !owner.isVcdContentAuthorized()) ? "0" : str4);
                    if (this.LIZIZ != null && r0.getRoomLayout() == 1) {
                        str = "media";
                    } else {
                        str = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    map.put("room_layout", str);
                    Room room3 = this.LIZIZ;
                    if (room3 != null && (streamType = room3.getStreamType()) != null) {
                        i = C04PC.LIZ[streamType.ordinal()];
                    } else {
                        i = -1;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            str2 = "video_live";
                        } else {
                            str2 = "third_party";
                        }
                    } else {
                        str2 = "voice_live";
                    }
                    map.put("live_type", str2);
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_report_icon_show", map, Room.class, new C274780Aj3());
                }
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZ(View v) throws JSONException {
                String secUid;
                String secUid2;
                C274770Aj2 c274770Aj2;
                String idString;
                InterfaceC1162204Zt<Room> room;
                Room value;
                InterfaceC1162204Zt<Room> room2;
                Room value2;
                IUser iUserAuthor;
                String strLIZJ;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                IUser currentUser;
                Intrinsics.checkNotNullParameter(v, "v");
                Room room3 = this.LIZIZ;
                if (room3 != null) {
                    User owner = room3.getOwner();
                    String str = "";
                    if (owner == null || (secUid = owner.getSecUid()) == null) {
                        secUid = "";
                    }
                    long id = room3.getId();
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (secUid2 = currentUser.getSecUid()) == null) {
                        secUid2 = "";
                    }
                    C1954907eS c1954907eS = new C1954907eS(secUid, id, secUid2);
                    c1954907eS.setReportType("report_anchor");
                    c1954907eS.setRequestPage("keep_press_in");
                    c1954907eS.LJIIIZ = room3.getId();
                    IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
                    if (iReportService != null) {
                        iReportService.reportWithReportAnchorEvent(ReportConstant$BusinessSource.LongPressPanel, c1954907eS, room3);
                    }
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    HashMap map = new HashMap();
                    map.put("report_type", "report_anchor");
                    map.put("request_page", "keep_press_in");
                    map.put("to_user_id", room3.getOwnerUserIdString());
                    map.put("layer_show_page", "live_detail");
                    if (filter.getMap().containsKey("video_id")) {
                        String str2 = filter.getMap().get("video_id");
                        if (str2 != null) {
                            str = str2;
                        }
                        map.put("video_id", str);
                    }
                    InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    Long lValueOf = null;
                    if (filter2 instanceof C274770Aj2) {
                        c274770Aj2 = (C274770Aj2) filter2;
                    } else {
                        c274770Aj2 = null;
                    }
                    if (c274770Aj2 != null && (strLIZJ = c274770Aj2.LIZJ()) != null && strLIZJ.length() > 0) {
                        map.put("group_member_id", strLIZJ);
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_user_report", map, C274780Aj3.class, Room.class, LiveAdLog.inst(), ReportPkParamLog.Companion.generateFromCompat(multiDataHolderExternal.d0()));
                    String creativeId = LiveAdLog.inst().getCreativeId();
                    Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
                    if (creativeId.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            C04YG c04yg = RoomContext.R9;
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                            if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null && (iUserAuthor = value2.author()) != null) {
                                idString = iUserAuthor.getIdString();
                            } else {
                                idString = null;
                            }
                            jSONObject.put("anchor_id", idString);
                            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                                lValueOf = Long.valueOf(value.getId());
                            }
                            jSONObject.put("room_id", lValueOf);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.act1.rep60", "docl", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        C18452074l.LJFF(jSONObject);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String creativeId2 = LiveAdLog.inst().getCreativeId();
                        Intrinsics.checkNotNullExpressionValue(creativeId2, "getCreativeId(...)");
                        linkedHashMap.put("value", creativeId2);
                        String logExtra = LiveAdLog.inst().getLogExtra();
                        Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
                        linkedHashMap.put("log_extra", logExtra);
                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.putAdExtra(jSONObject);
                        extraObtain.putAll(linkedHashMap);
                        extraObtain.put("refer", "report_longpress");
                        iLiveDouPlusService.logEvent(true, "live_ad", "otherclick", extraObtain.map());
                    }
                }
            }
        }, ItemType.REPORT);
    }

    public final C07MU LIZIZ(boolean z) {
        RoomAuthStatus roomAuthStatus;
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "ADD_TO_DESKTOP".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase) || !((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                return null;
            }
        }
        Room room = this.LIZIZ;
        if (room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableRoomWidget() || !C04WQ.LIZJ) {
            return null;
        }
        if (C04WM.LIZ.getValue().LIZIZ()) {
            C04WQ.LIZJ("livesdk_desktop_app_guide_show", "long_press");
        } else {
            C282040Aul.LIZ("livesdk_live_widget_show", this.LIZIZ, AFLambdaS358S0000000_6.get$arr$(201));
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f085f7c, R.string.__res_0x7f118df9, null, false, false, false, null, 124), new AddWidgetAction(this), ItemType.ADD_TO_DESKTOP);
    }

    public final C07MU LIZJ(boolean z) {
        Object[] array;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the showList is：");
        List<String> list = this.LJ;
        if (list != null) {
            array = list.toArray(new String[0]);
        } else {
            array = null;
        }
        sb.append(Arrays.toString(array));
        ALogger.d("audio_feedback", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create audio feedback item.isDouyinOnly:");
        sb2.append(LiveFlavorUtils.isDouyinOrHuoshan);
        sb2.append("\tshowList contains audio:");
        List<String> list2 = this.LJ;
        if (list2 != null && list2.contains("audio_feedback")) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        ALogger.d("audio_feedback", StringBuilderCache.release(sb2));
        if (!C07FU.LIZ.getValue().LIZIZ()) {
            return null;
        }
        if (z) {
            List<String> list3 = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "AUDIO_FEEDBACK".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list3).contains(lowerCase)) {
                return null;
            }
        }
        List<String> list4 = this.LJ;
        if (list4 == null || !list4.contains("audio_feedback")) {
            return null;
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ec9, R.string.__res_0x7f11a569, null, false, false, false, null, 124), new OptionAction(this) { // from class: X.07Au
            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final LoginGuideScene LJFF() {
                return C1860707Ak.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "actionsManager");
            }

            @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Room room = this.LIZIZ;
                Context context = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C07R6.LIZIZ(context, room);
            }
        }, ItemType.AUDIO_FEEDBACK);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        if (r8.intValue() == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C07MU LJIIIZ(boolean r13) {
        /*
            r12 = this;
            java.lang.Class<com.bytedance.android.livehostapi.business.IHostBusiness> r0 = com.bytedance.android.livehostapi.business.IHostBusiness.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IHostBusiness r0 = (com.bytedance.android.livehostapi.business.IHostBusiness) r0
            r2 = 0
            if (r0 == 0) goto L63
            com.bytedance.android.livehostapi.business.IHostBusiness$IFeedShareServiceForLive r1 = r0.getFeedShareServiceForLive()
            if (r1 == 0) goto L63
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r12.LIZIZ
            int r0 = r1.getFeedShareIconPosition(r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L1b:
            X.07Go r6 = X.C1756906nc.LJIIJJI()
            if (r6 == 0) goto L65
            X.04YG r7 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r3 = 0
            r5 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r7, r2, r3, r5)
            if (r0 == 0) goto L60
            X.04Zt r0 = r0.getCameraId()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
        L3c:
            com.bytedance.android.livesdk.chatroom.RoomContext r5 = X.C04YG.LIZLLL(r7, r2, r3, r5)
            if (r5 == 0) goto L58
            X.04Zt r5 = r5.getRoom()
            if (r5 == 0) goto L58
            java.lang.Object r5 = r5.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r5
            if (r5 == 0) goto L58
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r5 = r5.getEpisodeComponentData()
            if (r5 == 0) goto L58
            long r3 = r5.defaultCameraId
        L58:
            boolean r1 = r6.LJIIJ(r0, r3)
            r0 = 1
            if (r1 != r0) goto L65
            return r2
        L60:
            r0 = 0
            goto L3c
        L63:
            r8 = r2
            goto L1b
        L65:
            if (r13 == 0) goto La8
            java.util.List<java.lang.String> r3 = r12.LJFF
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "FEED_LIVE_SHARE"
            java.lang.String r1 = r0.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            com.bytedance.android.livesdk.dislike.FeedShareActionType r0 = com.bytedance.android.livesdk.dislike.FeedShareActionType.AFTER_DISLIKE
            int r1 = r0.value
            if (r8 == 0) goto L8f
            int r0 = r8.intValue()
            if (r0 == r1) goto La8
        L8f:
            com.bytedance.android.livesdk.dislike.FeedShareActionType r0 = com.bytedance.android.livesdk.dislike.FeedShareActionType.AFTER_FOLLOW
            int r1 = r0.value
            if (r8 == 0) goto L9b
            int r0 = r8.intValue()
            if (r0 == r1) goto La8
        L9b:
            com.bytedance.android.livesdk.dislike.FeedShareActionType r0 = com.bytedance.android.livesdk.dislike.FeedShareActionType.AFTER_REPORT
            int r1 = r0.value
            if (r8 == 0) goto La7
            int r0 = r8.intValue()
            if (r0 == r1) goto La8
        La7:
            return r2
        La8:
            X.07MU r2 = new X.07MU
            X.07Mc r3 = new X.07Mc
            r4 = 2131259827(0x7f0871b3, float:1.8136537E38)
            r5 = 2131858768(0x7f119550, float:1.9351333E38)
            r6 = 0
            r7 = 0
            r11 = 124(0x7c, float:1.74E-43)
            r8 = r7
            r9 = r7
            r10 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            X.07FL r1 = new X.07FL
            r1.<init>(r12)
            com.bytedance.android.livesdk.dislike.ItemType r0 = com.bytedance.android.livesdk.dislike.ItemType.FEED_LIVE_SHARE
            r2.<init>(r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.ActionsManager.LJIIIZ(boolean):X.07MU");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C07MU LJIJ(boolean r13) {
        /*
            r12 = this;
            r3 = 0
            if (r13 == 0) goto L20
            java.util.List<java.lang.String> r2 = r12.LJFF
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "PK_FEEDBACK"
            java.lang.String r1 = r0.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L20
            return r3
        L20:
            java.util.List<java.lang.String> r1 = r12.LJ
            if (r1 == 0) goto L2d
            java.lang.String r0 = "pk_feedback"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L2d
            return r3
        L2d:
            java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
            if (r0 == 0) goto L6e
            X.0CMU r0 = r0.getPkServiceExternal()
            if (r0 == 0) goto L6e
            com.bytedance.android.live.link.data.RevPkState r2 = r0.LJII()
        L41:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
            if (r13 == 0) goto L70
            com.bytedance.android.live.link.data.RevPkState r0 = com.bytedance.android.live.link.data.RevPkState.PK
            if (r2 == r0) goto L5d
            boolean r0 = LIZ()
            if (r0 == 0) goto L6b
        L5d:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r12.LIZIZ
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getOwnerUserIdString()
        L65:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L70
        L6b:
            return r3
        L6c:
            r0 = r3
            goto L65
        L6e:
            r2 = r3
            goto L41
        L70:
            java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
            if (r0 == 0) goto Laf
            X.0o0d r0 = r0.getControlServiceExternal()
            if (r0 == 0) goto Laf
            int r1 = r0.LIZJ()
        L84:
            r0 = 64
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            X.07MU r2 = new X.07MU
            X.07Mc r3 = new X.07Mc
            r4 = 2131259086(0x7f086ece, float:1.8135034E38)
            if (r0 == 0) goto Lab
            r5 = 2131863293(0x7f11a6fd, float:1.9360511E38)
        L96:
            r6 = 0
            r7 = 0
            r11 = 124(0x7c, float:1.74E-43)
            r8 = r7
            r9 = r7
            r10 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            X.07Ao r1 = new X.07Ao
            r1.<init>(r12)
            com.bytedance.android.livesdk.dislike.ItemType r0 = com.bytedance.android.livesdk.dislike.ItemType.PK_FEEDBACK
            r2.<init>(r3, r1, r0)
            return r2
        Lab:
            r5 = 2131864142(0x7f11aa4e, float:1.9362233E38)
            goto L96
        Laf:
            r1 = 0
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.ActionsManager.LJIJ(boolean):X.07MU");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C07MS> LJIL(java.lang.Boolean r9) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.ActionsManager.LJIL(java.lang.Boolean):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C07MS> LJJ(java.lang.Boolean r9) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.ActionsManager.LJJ(java.lang.Boolean):java.util.List");
    }

    public final void LJJI(Function1 execute) {
        String idStr;
        String secUid;
        Long lValueOf;
        String idStr2;
        String secUid2;
        long pushStatus;
        InterfaceC1702306eo<CompositeDisposable> interfaceC1702306eoOl1;
        User owner;
        FollowInfo followInfo;
        User owner2;
        User owner3;
        User owner4;
        User owner5;
        Intrinsics.checkNotNullParameter(execute, "execute");
        HashMap<String, String> map = new HashMap<>();
        Room room = this.LIZIZ;
        CompositeDisposable value = null;
        if (room != null && (owner5 = room.getOwner()) != null) {
            idStr = owner5.getIdStr();
        } else {
            idStr = null;
        }
        map.put("target_uid", String.valueOf(idStr));
        Room room2 = this.LIZIZ;
        if (room2 != null && (owner4 = room2.getOwner()) != null) {
            secUid = owner4.getSecUid();
        } else {
            secUid = null;
        }
        map.put("sec_target_uid", String.valueOf(secUid));
        map.put("packed_level", "2");
        map.put("request_from", "live_push_settings");
        Room room3 = this.LIZIZ;
        if (room3 != null) {
            lValueOf = Long.valueOf(room3.getId());
        } else {
            lValueOf = null;
        }
        map.put("current_room_id", String.valueOf(lValueOf));
        Room room4 = this.LIZIZ;
        if (room4 != null && (owner3 = room4.getOwner()) != null) {
            idStr2 = owner3.getIdStr();
        } else {
            idStr2 = null;
        }
        map.put("anchor_id", String.valueOf(idStr2));
        Room room5 = this.LIZIZ;
        if (room5 != null && (owner2 = room5.getOwner()) != null) {
            secUid2 = owner2.getSecUid();
        } else {
            secUid2 = null;
        }
        map.put("sec_anchor_id", String.valueOf(secUid2));
        Ref.LongRef longRef = new Ref.LongRef();
        Room room6 = this.LIZIZ;
        if (room6 != null && (owner = room6.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            pushStatus = followInfo.getPushStatus();
        } else {
            pushStatus = 2;
        }
        longRef.element = pushStatus;
        Disposable disposableSubscribe = ((UserApi) LiveClient.get().getService(UserApi.class)).queryUser(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(longRef, (Ref.LongRef) execute, (Function1<? super Long, Unit>) this, (ActionsManager) 18), 495), new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(execute, (Function1<? super Long, Unit>) longRef, (Ref.LongRef) this, (ActionsManager) 19), 495));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoOl1 = roomContextLIZLLL.ol1()) != null) {
            value = interfaceC1702306eoOl1.getValue();
        }
        RxUtilKt.LIZIZ(disposableSubscribe, value);
    }

    public final C07MS LJII(boolean z, boolean z2) {
        if (z2) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "DISLIKE_ANCHOR".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        if (!this.LJ.contains("dislike")) {
            return null;
        }
        if (z) {
            return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ed4, R.string.__res_0x7f11954c, null, false, false, false, null, 124), new C06U1(this), ItemType.DISLIKE_ANCHOR);
        }
        return new C07MT(new C1891107Mc(R.drawable.__res_0x7f086ed4, R.string.__res_0x7f11954c, null, false, false, false, null, 124), new C06U1(this), ItemType.DISLIKE_ANCHOR);
    }

    public final C07MU LJIILLIIL(long j, boolean z) {
        Boolean boolValueOf;
        User owner;
        if (!C07FO.LIZ.getValue().booleanValue()) {
            return null;
        }
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "LIVE_NOTIFICATION".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        if (C946840adb.LIZ >= 1) {
            return null;
        }
        List<String> list2 = this.LJ;
        if (list2 != null && !list2.contains("follow")) {
            return null;
        }
        Room room = this.LIZIZ;
        if (room != null && (owner = room.getOwner()) != null) {
            boolValueOf = Boolean.valueOf(owner.isFollowing());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return null;
        }
        return new C07MU(new C1891107Mc(C1408020mdR.LIZ(j), R.string.__res_0x7f11a7d7, null, false, false, false, null, 124), new NotifyAction(this, j), ItemType.LIVE_NOTIFICATION);
    }

    public final C07MU LJIIJJI(Boolean bool, boolean z) {
        Room room;
        User owner;
        if (z) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "FOLLOW".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        List<String> list2 = this.LJ;
        if (list2 != null && !list2.contains("follow")) {
            return null;
        }
        if ((bool != null || ((room = this.LIZIZ) != null && (owner = room.getOwner()) != null && (bool = Boolean.valueOf(owner.isFollowing())) != null)) && bool.booleanValue()) {
            return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ed2, R.string.__res_0x7f119225, null, false, false, false, null, 124), new C1656706Ty(this), ItemType.UNFOLLOW);
        }
        return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ecd, R.string.__res_0x7f119731, null, false, false, false, null, 124), new FollowAction(this), ItemType.FOLLOW);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIILIIL(java.lang.Boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.ActionsManager.LJIILIIL(java.lang.Boolean, boolean):java.util.List");
    }

    public final C07MS LIZLLL(int i, boolean z, boolean z2) {
        if (z2) {
            List<String> list = this.LJFF;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "DISLIKE_CONTENT".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!((ArrayList) list).contains(lowerCase)) {
                return null;
            }
        }
        if (!this.LJ.contains("dislike")) {
            return null;
        }
        if (z) {
            return new C07MU(new C1891107Mc(R.drawable.__res_0x7f086ed5, i, null, false, false, false, null, 124), new C06U2(this), ItemType.DISLIKE_CONTENT);
        }
        return new C07MT(new C1891107Mc(R.drawable.__res_0x7f086ed5, i, null, false, false, false, null, 124), new C06U2(this), ItemType.DISLIKE_CONTENT);
    }

    public ActionsManager(InterfaceC1787506sY interfaceC1787506sY, Room room, String enterFrom, String enterSource, DataCenter dataCenter) {
        List<String> list;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        this.LIZ = interfaceC1787506sY;
        this.LIZIZ = room;
        this.LIZJ = enterFrom;
        this.LIZLLL = dataCenter;
        ReportConfig value = C18558078n.LIZ.getValue();
        this.LJ = (value == null || (list = value.longPressShowList) == null) ? new ArrayList<>() : list;
        List<ItemConfig> listLIZIZ = C07MK.LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            String identity = ((ItemConfig) it.next()).getIdentity();
            if (identity != null) {
                arrayList.add(identity);
            }
        }
        this.LJFF = arrayList;
    }

    public /* synthetic */ ActionsManager(InterfaceC1787506sY interfaceC1787506sY, Room room, String str, String str2, Boolean bool, int i) {
        this(interfaceC1787506sY, room, str, (i & 8) != 0 ? "" : str2, null);
    }
}
