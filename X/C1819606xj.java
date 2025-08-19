package X;

import Y.ACListenerS99S0300000_3;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.vipim.VipIMManager;
import com.bytedance.android.livesdk.vipim.VipIMWidget;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdk.widget.VSShareReverseView;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameDataChannelConfig;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1819606xj implements C078W {
    public String B;
    public Room a;
    public final Context b;
    public final FragmentActivity c;
    public User d;
    public final InterfaceC1485280oe3 e;
    public RoomContext f;
    public View h;
    public DataCenter i;
    public LiveLoadingDialog j;
    public Disposable k;
    public C1438100nPx l;
    public VipIMWidget p;
    public InterfaceC1820906xw q;
    public final CompositeDisposable r;
    public SharedPrefHelper s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1228t;
    public View u;
    public VSShareReverseView w;
    public Boolean g = Boolean.TRUE;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1227m = false;
    public String n = "";
    public String o = "";
    public boolean v = false;
    public boolean x = false;
    public final AObjectS143S0100000_3 y = new AObjectS143S0100000_3(this, 96);
    public final AObjectS143S0100000_3 z = new AObjectS143S0100000_3(this, 97);
    public boolean A = false;
    public long C = 0;

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public RedDot q() {
        return C1770006pj.LJIJJ;
    }

    static {
        C1820006xn.LIZ.getValue().intValue();
    }

    public static boolean LIZ() {
        if ((!C1789706su.LIZ() || !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() || !LiveFlavorUtils.isDouyinOrHuoshan) && !C1790306t0.LIZ.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public static List LIZIZ() {
        if (LiveFlavorUtils.isDouyin && C1713006gX.LIZLLL().LIZIZ() != null && C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class) != null) {
            return ((IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class)).returnSortedFansGroup();
        }
        return null;
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        if (C669060Q6b.LIZ.getValue().booleanValue() && c1888507Lc != null) {
            LIZJ(c1888507Lc.LIZJ, null, c1888507Lc);
        }
        if (C1820506xs.LIZ.getValue().booleanValue() && c1888507Lc != null) {
            TextUtils.isEmpty(c1888507Lc.LIZLLL);
        }
    }

    @Override // X.C078W
    public final void KC(C1888507Lc c1888507Lc) {
        if (C669060Q6b.LIZ.getValue().booleanValue() && c1888507Lc != null) {
            LIZJ(c1888507Lc.LIZJ, null, c1888507Lc);
        }
        C1820506xs.LIZ.getValue().booleanValue();
    }

    public final void LJIIIZ(C20675715oe c20675715oe) {
        if (((Boolean) this.i.get("data_is_anchor", (String) Boolean.TRUE)).booleanValue()) {
            c20675715oe.LJIIZILJ = this.a.getAnchorShareText();
            c20675715oe.LJIJJ = true;
        } else {
            c20675715oe.LJIIZILJ = this.a.getUserShareText();
            c20675715oe.LJIJJ = false;
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        if ((abstractC1128204Mr instanceof C078Z) && this.h != null) {
            if (!C669060Q6b.LIZ.getValue().booleanValue()) {
                UIUtils.setViewVisibility(this.h, ((C078Z) abstractC1128204Mr).LIZ);
            }
        } else {
            if (!(abstractC1128204Mr instanceof C1797306u8)) {
                return;
            }
            View view = this.h;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (((C1797306u8) abstractC1128204Mr).LIZ) {
                i = 0;
            } else {
                i = 8;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public final void LJIIIIZZ(C20675715oe c20675715oe) {
        String coverUrl;
        long roomId;
        DataCenter dataCenter = this.i;
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) dataCenter.get("data_is_fans_group_share", (String) bool)).booleanValue()) {
            c20675715oe.LJJJZ = false;
            return;
        }
        this.i.lambda$put$1("data_is_fans_group_share", bool);
        Room room = this.a;
        String coverUrl2 = "";
        if (room == null) {
            coverUrl = "";
        } else {
            coverUrl = room.getCoverUrl();
        }
        Room roomLIZIZ = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LIZIZ();
        if (roomLIZIZ == null) {
            roomId = 0;
        } else {
            coverUrl2 = roomLIZIZ.getCoverUrl();
            roomId = roomLIZIZ.getRoomId();
        }
        InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal();
        c20675715oe.LJJJZ = true;
        c20675715oe.LJJL = coverUrl;
        c20675715oe.LJJLI = coverUrl2;
        C1820706xu c1820706xu = C1820706xu.LIZ;
        c20675715oe.LJJLIIIIJ = c1820706xu.getValue().getPanelResourceUrl();
        c20675715oe.LJJLIIIJJI = c1820706xu.getValue().getImResourceUrl();
        c20675715oe.LJJLIIIJ = c1820706xu.getValue().getPanelTitleText();
        c20675715oe.LJJLIIIJILLIZJL = c1820706xu.getValue().getPanelPlaceholderText();
        c20675715oe.LJJLIIIJL = multiDataHolderExternal.LJJJJLL();
        c20675715oe.LJJLIIIJLLLLLLLZ = multiDataHolderExternal.getChannelId();
        c20675715oe.LJJLIIJ = roomId;
    }

    public final void LJII(final C20675715oe c20675715oe) {
        String bcmChainInfo;
        DataCenter dataCenter;
        LiveLoadingDialog liveLoadingDialog;
        FragmentActivity fragmentActivity;
        RoomContext roomContext;
        if (this.i == null) {
            return;
        }
        if (this.a == null && (roomContext = this.f) != null) {
            this.a = roomContext.getRoom().getValue();
        }
        if (this.a == null) {
            return;
        }
        final String str = (String) this.i.get("log_action_type", "");
        final HashMap map = new HashMap();
        map.put("position", "detail_bottom_bar");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter != null) {
            map.putAll(filter.getMap());
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter2 != null) {
            map.putAll(filter2.getMap());
        }
        if (this.c == null) {
            return;
        }
        final HashMap<String, String> map2 = new HashMap<>();
        if (c20675715oe.LLF != -1 && !c20675715oe.LLFII) {
            LJI(c20675715oe, str, map, map2);
            return;
        }
        if (C1820406xr.LIZ.getValue().booleanValue() && (fragmentActivity = this.c) != null) {
            LiveLoadingDialog liveLoadingDialog2 = new LiveLoadingDialog(fragmentActivity);
            this.j = liveLoadingDialog2;
            liveLoadingDialog2.setCancelable(false);
            this.j.setCanceledOnTouchOutside(false);
        }
        if (C1790306t0.LIZ.getValue().booleanValue()) {
            bcmChainInfo = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).getBcmChainInfo();
        } else {
            bcmChainInfo = null;
        }
        if (LIZ()) {
            if (this.c != null && LiveFlavorUtils.isDouyin && C1820606xt.LIZ.getValue().booleanValue() && (((dataCenter = this.i) == null || ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) && ((liveLoadingDialog = this.j) == null || !liveLoadingDialog.isShowing()))) {
                if (this.j == null) {
                    LiveLoadingDialog liveLoadingDialog3 = new LiveLoadingDialog(this.c);
                    this.j = liveLoadingDialog3;
                    liveLoadingDialog3.setCancelable(false);
                    this.j.setCanceledOnTouchOutside(false);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.j);
            }
            C1789606st.LIZ(DataCenterExtensionsKt.room(this.i).getId(), DataCenterExtensionsKt.room(this.i).getOwnerUserIdString(), bcmChainInfo, this.a.lifeShareId, "livebroadcasting", LiveRoomEventParamUtils.getLiveRoomEnterMethod(), LiveRoomEventParamUtils.getLiveRoomEnterFromMerge(), str).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C941030aUE<C1790106sy>>() { // from class: X.06sz
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) {
                    C1819606xj c1819606xj = this.e;
                    c1819606xj.f1227m = false;
                    c1819606xj.n = "";
                    this.e.LJI(c20675715oe, str, map, map2);
                    ALogger.e("ToolbarShareBehavior", "ShopGuideID Error: 获取导购信息失败! ");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C941030aUE<C1790106sy> c941030aUE) {
                    C941030aUE<C1790106sy> c941030aUE2 = c941030aUE;
                    if (c941030aUE2.statusCode == 0) {
                        C1790106sy c1790106sy = c941030aUE2.data;
                        if (c1790106sy == null) {
                            ALogger.e("ToolbarShareBehavior", "ShopGuideID Error: response.data == null，获取导购信息失败! ");
                            C1819606xj c1819606xj = this.e;
                            c1819606xj.f1227m = false;
                            c1819606xj.n = "";
                            this.e.LJI(c20675715oe, str, map, map2);
                            return;
                        }
                        if (c1790106sy.LIZIZ() != null && C1790306t0.LIZ.getValue().booleanValue()) {
                            map2.putAll(c941030aUE2.data.LIZIZ());
                        }
                        if (c941030aUE2.data.LIZ() != null && c941030aUE2.data.LIZ().booleanValue() && !StringUtils.isEmpty(c941030aUE2.data.LIZJ()) && !StringUtils.isEmpty(c941030aUE2.data.LIZLLL())) {
                            c20675715oe.LJIILJJIL = c941030aUE2.data.LIZJ();
                            c20675715oe.LIZIZ().putString("shop_guide_id", c941030aUE2.data.LIZLLL());
                            C1819606xj c1819606xj2 = this.e;
                            c1819606xj2.f1227m = true;
                            c1819606xj2.n = c941030aUE2.data.LIZLLL();
                        } else {
                            ALogger.e("ToolbarShareBehavior", "ShopGuideID Error: 导购信息 == null! ");
                            C1819606xj c1819606xj3 = this.e;
                            c1819606xj3.f1227m = false;
                            c1819606xj3.n = "";
                        }
                        C1646530sq8 c1646530sq8 = C1646530sq8.LIZ;
                        if (c1646530sq8.getValue().LJIILL() || c1646530sq8.getValue().LJIILJJIL()) {
                            c20675715oe.LJLILLLLZI = true;
                        }
                        this.e.LJI(c20675715oe, str, map, map2);
                        return;
                    }
                    ALogger.e("ToolbarShareBehavior", "ShopGuideID Error: response.statusCode != 0! ");
                    this.e.LJI(c20675715oe, str, map, map2);
                }
            });
            return;
        }
        LJI(c20675715oe, str, map, map2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RoomContext roomContext;
        if (this.f == null) {
            this.f = RoomContext.xo1(this.i);
        }
        RoomContext roomContext2 = this.f;
        if (roomContext2 != null) {
            this.a = roomContext2.getRoom().getValue();
            this.d = this.f.getUser().getValue();
        }
        if (this.a == null || this.d == null || !C06XQ.LIZ()) {
            return;
        }
        if (DataCenterExtensionsKt.isBroadcastVideo(this.i) || DataCenterExtensionsKt.isBroadcastAudio(this.i) || DataCenterExtensionsKt.isBroadcastScreenRecord(this.i) || DataCenterExtensionsKt.isBroadcastMedia(this.i)) {
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_share_click", C1162804Zz.LIZ(this.i, null), Room.class);
        }
        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(this.a);
        if (C1756906nc.LJIIJJI() != null && C1884107Jk.LIZIZ(this.a)) {
            c20675715oeBuildUponRoom.LLIIIILZ = C1756906nc.LJIIJJI().LJIILJJIL(this.f.getCameraId().getValue().longValue(), this.a);
            c20675715oeBuildUponRoom.LLIIIJ = C1756906nc.LJIIJJI().LIZ(this.i);
        }
        c20675715oeBuildUponRoom.LLIIIL = C1884107Jk.LIZIZ(this.a);
        c20675715oeBuildUponRoom.LLIIIZ = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.o)) {
            c20675715oeBuildUponRoom.LLFF = this.o;
        }
        RoomContext roomContext3 = this.f;
        if (roomContext3 != null && roomContext3.isAnchor().getValue().booleanValue()) {
            c20675715oeBuildUponRoom.LLIIII = false;
        }
        if (this.v) {
            this.v = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.icon);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.h, this.u);
            this.h.setBackground(null);
        }
        if (this.f1228t) {
            this.f1228t = false;
            SharedPrefHelper sharedPrefHelper = this.s;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_live_vs_share_icon_reverse_data");
            sb.append(this.a.getRoomId());
            sharedPrefHelper.LJIIIZ(Long.valueOf(System.currentTimeMillis()), StringBuilderCache.release(sb));
            sharedPrefHelper.LIZ();
        }
        if (this.a.visibilityRange == 11 && (roomContext = this.f) != null && roomContext.isAnchor().getValue().booleanValue() && this.g.booleanValue()) {
            this.g = Boolean.FALSE;
            HashMap map = new HashMap();
            map.put("action_type", "show");
            C1456850nuC c1456850nuC = new C1456850nuC(this.b, 1);
            c1456850nuC.LIZ.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f11b19b);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b19a);
            C1456860nuD c1456860nuD = c1456850nuC.LIZ;
            c1456860nuD.LJI = strLJJIII;
            c1456860nuD.LJII = 17;
            c1456860nuD.LJIJJ = true;
            c1456850nuC.LJIIIIZZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b199), new ACListenerS99S0300000_3(this, map, c20675715oeBuildUponRoom, 4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1456850nuC.LIZ());
            C2359291HGy.LIZLLL().sendLog("livesdk_mock_live_share_popup", map, C274780Aj3.class, Room.class);
            return;
        }
        LJII(c20675715oeBuildUponRoom);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        dataCenter.removeObserver("data_hs_fraternity_bubble", this.y);
        C1438100nPx c1438100nPx = this.l;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
            this.l = null;
        }
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJFF(C1788006sd c1788006sd, boolean z) {
        RoomContext roomContext = this.f;
        if (roomContext != null) {
            this.a = roomContext.getRoom().getValue();
            this.d = this.f.getUser().getValue();
        }
        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(this.a);
        c20675715oeBuildUponRoom.LLF = c1788006sd.LJFF;
        String str = c1788006sd.LIZ;
        c20675715oeBuildUponRoom.LIZ = str;
        if (str.equals("chat_merge")) {
            c20675715oeBuildUponRoom.LLFZ = true;
        }
        C1789306sq c1789306sq = c1788006sd.LJII;
        if (c1789306sq != null && c1789306sq.LIZJ && !StringUtils.isEmpty(c1789306sq.LIZ) && !StringUtils.isEmpty(c1789306sq.LIZIZ)) {
            this.f1227m = c1789306sq.LIZJ;
            this.n = c1789306sq.LIZIZ;
            c20675715oeBuildUponRoom.LJIILJJIL = c1789306sq.LIZ;
            c20675715oeBuildUponRoom.LIZIZ().putString("shop_guide_id", this.n);
        }
        if (z) {
            c20675715oeBuildUponRoom.LLFII = z;
        }
        LJII(c20675715oeBuildUponRoom);
    }

    public final void LJ(C20675715oe c20675715oe, HashMap map) {
        boolean zBooleanValue;
        RoomAuthStatus roomAuthStatus;
        if (C1756906nc.LJIIJJI() != null && C1884107Jk.LIZIZ(this.a)) {
            c20675715oe.LLIIIILZ = C1756906nc.LJIIJJI().LJIILJJIL(this.f.getCameraId().getValue().longValue(), this.a);
            c20675715oe.LLIIIJ = C1756906nc.LJIIJJI().LIZ(this.i);
        }
        c20675715oe.LLIIIL = C1884107Jk.LIZIZ(this.a);
        c20675715oe.LLIIIZ = System.currentTimeMillis();
        if (!TextUtils.isEmpty(this.o)) {
            c20675715oe.LLFF = this.o;
        }
        RoomContext roomContext = this.f;
        boolean zLIZ = false;
        if (roomContext != null && roomContext.isAnchor().getValue().booleanValue()) {
            c20675715oe.LLIIII = false;
        }
        C1646530sq8 c1646530sq8 = C1646530sq8.LIZ;
        boolean z = true;
        if (c1646530sq8.getValue().LJIILL() || c1646530sq8.getValue().LJIILJJIL()) {
            c20675715oe.LJLILLLLZI = true;
        }
        String schema = "";
        String str = (String) this.i.get("data_member_count_str", "");
        if (!TextUtils.isEmpty(str)) {
            c20675715oe.LJJIJIIJIL = str;
        }
        c20675715oe.LIZJ(this.e.getCurrentUserIdStr());
        c20675715oe.LJLJJI = "live_room";
        if (c20675715oe.LJIJJLI == null && C2359291HGy.LIZLLL().getFilter(Room.class) != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap() != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null && (C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") instanceof String)) {
            c20675715oe.LJIJJLI = C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id");
        }
        if (C1790306t0.LIZ.getValue().booleanValue()) {
            c20675715oe.LJJJIL = map;
        }
        if (C1409110mfC.LIZ()) {
            c20675715oe.LJJLIIIJLJLI = C1409110mfC.LIZIZ;
        }
        C1782806rn.LIZ(c20675715oe, LiveShareType.SHARE_DIRECT, this.a, this.i);
        C1823206yJ.LIZIZ(c20675715oe, "click", this.a);
        LJIIIZ(c20675715oe);
        LJIIIIZZ(c20675715oe);
        DouPlusEntry douPlusEntryLIZIZ = DouPlusUtil.LIZIZ(this.i);
        if (!DataCenterExtensionsKt.isPortrait(this.i, true)) {
            douPlusEntryLIZIZ.enableShareEntry = false;
        }
        Room room = this.a;
        if (room != null && room.getStreamType() == LiveMode.MEDIA) {
            zBooleanValue = C1748406mF.LIZ.getValue().booleanValue();
        } else {
            zBooleanValue = true;
        }
        c20675715oe.LJJIJIL = zBooleanValue;
        c20675715oe.LJJIII = douPlusEntryLIZIZ;
        c20675715oe.LJJJLIIL = LIZIZ();
        Room room2 = this.a;
        if (room2 == null || (roomAuthStatus = room2.mRoomAuthStatus) == null || roomAuthStatus.poster != 1) {
            z = false;
        }
        c20675715oe.LJJJLL = z;
        VipIMWidget vipIMWidget = this.p;
        if (vipIMWidget != null) {
            zLIZ = vipIMWidget.c;
        } else {
            InterfaceC1820906xw interfaceC1820906xw = this.q;
            if (interfaceC1820906xw != null) {
                zLIZ = interfaceC1820906xw.LIZ();
            }
        }
        c20675715oe.LJJJJJL = zLIZ;
        Lazy<VipIMManager> lazy = VipIMManager.LJFF;
        c20675715oe.LJJJJLI = C1783106rq.LIZ().LIZ;
        VipIMWidget vipIMWidget2 = this.p;
        if (vipIMWidget2 != null) {
            schema = vipIMWidget2.getSchema();
        } else {
            InterfaceC1820906xw interfaceC1820906xw2 = this.q;
            if (interfaceC1820906xw2 != null) {
                schema = interfaceC1820906xw2.getSchema();
            }
        }
        c20675715oe.LJJJJL = schema;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0172  */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLLLLLIL(android.view.View r9, com.bytedance.ies.sdk.widgets.DataCenter r10) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1819606xj.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public final void LIZJ(IImageModel iImageModel, VSShareReverseView vSShareReverseView, C1888507Lc c1888507Lc) {
        if (!C1673506aA.LJFF().LJIJJLI(ToolbarButton.SHARE)) {
            return;
        }
        DataCenter dataCenter = this.i;
        if (dataCenter != null && ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            return;
        }
        if (vSShareReverseView == null) {
            this.A = true;
        }
        if (C1888807Lf.LIZIZ() && c1888507Lc != null) {
            SkinLoader skinLoaderLIZLLL = C1888807Lf.LIZLLL(c1888507Lc);
            ResKeyEnum resKeyEnum = ResKeyEnum.STATIC_ICON;
            if (skinLoaderLIZLLL.LIZIZ(C07B7.LIZIZ(resKeyEnum)) != null) {
                skinLoaderLIZLLL.LIZJ(C07B7.LIZ(resKeyEnum, Integer.valueOf(R.drawable.__res_0x7f087199)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.icon), new C07BH() { // from class: X.06xv
                    @Override // X.C07BH
                    public final void LIZIZ(SkinLoadResultType skinLoadResultType, String str) {
                    }

                    @Override // X.C07BH
                    public final void LIZ(Disposable disposable) {
                        this.LIZ.k = disposable;
                    }
                });
                return;
            }
        }
        if (iImageModel == null) {
            return;
        }
        Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(iImageModel, C1621630sBy.LIZJ(36.0f), C1621630sBy.LIZJ(36.0f), false, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.k = observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).subscribe(new AConsumerS269S0200000_3(vSShareReverseView, this, 10), new AConsumerS174S0000000_3(22));
    }

    public final void LJI(final C20675715oe c20675715oe, String str, Map<String, String> map, HashMap<String, String> map2) {
        final boolean z;
        LiveShareType liveShareType;
        boolean zBooleanValue;
        boolean z2;
        RoomAuthStatus roomAuthStatus;
        RoomGameData roomGameData;
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        String str3;
        String str4;
        LiveLoadingDialog liveLoadingDialog;
        FragmentActivity fragmentActivity;
        if (c20675715oe.LLFII && (liveLoadingDialog = this.j) != null && liveLoadingDialog.isShowing() && (fragmentActivity = this.c) != null && !fragmentActivity.isFinishing()) {
            this.j.dismiss();
        }
        String schema = "";
        this.B = "";
        String str5 = (String) this.i.get("data_member_count_str", "");
        if (!TextUtils.isEmpty(str5)) {
            c20675715oe.LJJIJIIJIL = str5;
        }
        c20675715oe.LIZJ(this.e.getCurrentUserIdStr());
        c20675715oe.LJLJJI = "live_room";
        if (c20675715oe.LJIJJLI == null && C2359291HGy.LIZLLL().getFilter(Room.class) != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap() != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null && (C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") instanceof String)) {
            c20675715oe.LJIJJLI = C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id");
        }
        final HashMap map3 = new HashMap(map2);
        if (C1790306t0.LIZ.getValue().booleanValue()) {
            c20675715oe.LJJJIL = map2;
        }
        LiveShareType liveShareType2 = LiveShareType.SHARE_DIALOG;
        if (c20675715oe.LLF == 1) {
            z = true;
            liveShareType = LiveShareType.SHARE_DIRECT;
        } else {
            z = false;
            liveShareType = liveShareType2;
        }
        String str6 = ProfileManager.VERSION;
        if (liveShareType == liveShareType2) {
            HashMap map4 = new HashMap();
            Room room = this.a;
            if (room != null) {
                if (room.getOwner() != null) {
                    map4.put("anchor_id", this.a.getOwner().getIdStr());
                }
                map4.put("room_id", String.valueOf(this.a.getId()));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_click_more_button", map4, new C274780Aj3(), Room.class);
            IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
            Room room2 = this.a;
            if (room2 != null && room2.getOwner() != null && currentUser != null) {
                HashMap map5 = new HashMap();
                map5.put("report_type", "report_anchor");
                map5.put("show_type", "data_card_anchor");
                map5.put("to_user_id", this.a.getOwner().getSecUid());
                if (!currentUser.isVcdContentAuthorized()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                map5.put("is_reporting_user_authorized", obj2);
                if (!this.a.getOwner().isVcdContentAuthorized()) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                map5.put("is_reported_user_authorized", obj3);
                if (this.a.getRoomLayout() == 1) {
                    str3 = "media";
                } else {
                    str3 = LiveAudienceAvatarConfig.DEFAULT;
                }
                map5.put("room_layout", str3);
                int i = C04R2.LIZ[this.a.getStreamType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        str4 = "video_live";
                    } else {
                        str4 = "third_party";
                    }
                } else {
                    str4 = "voice_live";
                }
                map5.put("live_type", str4);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_report_icon_show", map5, Room.class, new C274780Aj3());
            }
            HashMap map6 = new HashMap();
            Room room3 = this.a;
            if (room3 != null) {
                if (room3.getOwner() != null) {
                    map6.put("anchor_id", this.a.getOwner().getIdStr());
                }
                map6.put("room_id", String.valueOf(this.a.getId()));
            }
            if (DataCenterExtensionsKt.isAnchor(this.i, false)) {
                str2 = "anchor";
            } else {
                str2 = "audience";
            }
            map6.put("user_type", str2);
            map6.put("event_page", "live_take_detail");
            if (!C07NN.LIZLLL(this.i).ch()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map6.put("is_paidlive", obj);
            map6.put("watch_paidlive_status", C07NN.LIZLLL(this.i).LIZJ().LJIIJ(this.i));
            C2359291HGy.LIZLLL().sendLog("livesdk_share_icon_click", map6, new C274780Aj3(), Room.class);
        }
        if (C1409110mfC.LIZ()) {
            c20675715oe.LJJLIIIJLJLI = C1409110mfC.LIZIZ;
        }
        C1782806rn.LIZ(c20675715oe, liveShareType, this.a, this.i);
        C1823206yJ.LIZ(c20675715oe, "click", this.a);
        LJIIIZ(c20675715oe);
        LJIIIIZZ(c20675715oe);
        C1646530sq8 c1646530sq8 = C1646530sq8.LIZ;
        if (c1646530sq8.getValue().LJIILL() || c1646530sq8.getValue().LJIILJJIL()) {
            c20675715oe.LJLILLLLZI = true;
            Bundle bundle = new Bundle();
            bundle.putString("themeId", "fifa");
            bundle.putString("loginDesc", "上抖音看世界杯");
            c20675715oe.LLIFFJFJJ = bundle;
            c20675715oe.LLII = "fifa_live";
            if (ServiceManager.getService(IVSPlayerService.class) != null && ((IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)).provideVSPlayerViewControlService(this.i) != null) {
                ((IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)).provideVSPlayerViewControlService(this.i).setVisibilityStatus(false);
            }
            if (!DataCenterExtensionsKt.isPortrait(this.i, true)) {
                c20675715oe.LJJLIIIJJIZ = true;
            }
        }
        DouPlusEntry douPlusEntryLIZIZ = DouPlusUtil.LIZIZ(this.i);
        Room room4 = this.a;
        if (room4 != null && (roomGameData = room4.roomGameData) != null && (roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig()) != null) {
            String gameId = roomGameDataChannelConfig.getGameId();
            String fusionTagId = roomGameDataChannelConfig.getFusionTagId();
            if (gameId != null && !gameId.isEmpty() && fusionTagId != null && !fusionTagId.isEmpty()) {
                HashMap map7 = new HashMap();
                map7.put("game_id", gameId);
                map7.put("action_type", "share");
                String creativeId = LiveAdLog.inst().getCreativeId();
                if (creativeId == null || creativeId.isEmpty()) {
                    str6 = "0";
                }
                map7.put("is_ads", str6);
                User owner = room4.getOwner();
                if (owner != null && owner.getIdString() != null) {
                    map7.put("host_id", owner.getIdString());
                }
                if (room4.getIdStr() != null) {
                    map7.put("content_id", room4.getIdStr());
                }
                map7.put(Scene.SCENE_SERVICE, "0");
                if (room4.getRequestId() != null) {
                    map7.put("req_id", room4.getRequestId());
                }
                IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                if (iHostGameCP != null) {
                    iHostGameCP.LLLLLILLIL("douyin_game_content_consume_click_monitor", map7);
                }
            }
        }
        if (!DataCenterExtensionsKt.isPortrait(this.i, true)) {
            douPlusEntryLIZIZ.enableShareEntry = false;
        }
        InterfaceC1093570eSG interfaceC1093570eSG = new InterfaceC1093570eSG(this) { // from class: X.06xl
            public final WeakReference<C1819606xj> LIZ;

            @Override // X.InterfaceC1093570eSG
            public final void f() {
                DataCenter dataCenter;
                if (this.LIZ.get() != null && (dataCenter = this.LIZ.get().i) != null) {
                    dataCenter.lambda$put$1("data_share_dialog_showing", Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1093570eSG
            public final void k() {
                DataCenter dataCenter;
                if (this.LIZ.get() != null && (dataCenter = this.LIZ.get().i) != null) {
                    dataCenter.lambda$put$1("data_share_dialog_showing", Boolean.FALSE);
                }
            }

            {
                this.LIZ = new WeakReference<>(this);
            }
        };
        if (!new SSettingKey<Boolean>() { // from class: X.06xo
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            interfaceC1093570eSG = new InterfaceC1093570eSG() { // from class: X.06xm
                @Override // X.InterfaceC1093570eSG
                public final void f() {
                    DataCenter dataCenter = this.LIZ.i;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_share_dialog_showing", Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC1093570eSG
                public final void k() {
                    DataCenter dataCenter = this.LIZ.i;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_share_dialog_showing", Boolean.FALSE);
                    }
                }
            };
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.i;
        c04yg.getClass();
        C1452920nnr.LIZ(C04YG.LIZ(0L, dataCenter), c20675715oe);
        C1873907Fm c1873907Fm = new C1873907Fm();
        C1419050mvE.LIZ.getClass();
        c20675715oe.LJJJJ = C1419050mvE.LIZLLL;
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
        c20675715oe.LJJJJZ = interfaceC1093570eSG;
        Room room5 = this.a;
        if (room5 != null && room5.getStreamType() == LiveMode.MEDIA) {
            zBooleanValue = C1748406mF.LIZ.getValue().booleanValue();
        } else {
            zBooleanValue = true;
        }
        c20675715oe.LJJIJIL = zBooleanValue;
        c20675715oe.LJJIIZ = map;
        c20675715oe.LJJIII = douPlusEntryLIZIZ;
        boolean zLIZ = false;
        c20675715oe.LJIJJ = DataCenterExtensionsKt.isAnchor(this.i, false);
        c20675715oe.LJIL = str;
        c20675715oe.LJJJLIIL = LIZIZ();
        Room room6 = this.a;
        if (room6 != null && (roomAuthStatus = room6.mRoomAuthStatus) != null && roomAuthStatus.poster == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c20675715oe.LJJJLL = z2;
        VipIMWidget vipIMWidget = this.p;
        if (vipIMWidget != null) {
            zLIZ = vipIMWidget.c;
        } else {
            InterfaceC1820906xw interfaceC1820906xw = this.q;
            if (interfaceC1820906xw != null) {
                zLIZ = interfaceC1820906xw.LIZ();
            }
        }
        c20675715oe.LJJJJJL = zLIZ;
        Lazy<VipIMManager> lazy = VipIMManager.LJFF;
        c20675715oe.LJJJJLI = C1783106rq.LIZ().LIZ;
        VipIMWidget vipIMWidget2 = this.p;
        if (vipIMWidget2 != null) {
            schema = vipIMWidget2.getSchema();
        } else {
            InterfaceC1820906xw interfaceC1820906xw2 = this.q;
            if (interfaceC1820906xw2 != null) {
                schema = interfaceC1820906xw2.getSchema();
            }
        }
        c20675715oe.LJJJJL = schema;
        c1873907Fm.LIZLLL = c20675715oe.LIZ();
        c1873907Fm.LIZIZ = this.c;
        c1873907Fm.LJIIJJI = true;
        c1873907Fm.LJIIL = this.x;
        c1873907Fm.LJIILIIL = this.j;
        iLiveShareService.share(c1873907Fm.LIZ(), "ToolbarShareBehavior", liveShareType, new InterfaceC1440310nTW() { // from class: X.06rp
            @Override // X.C14NT
            public final void LIZ(Throwable th) {
            }

            @Override // X.C14NT
            public final boolean LIZJ(ShareParams shareParams) {
                if (LiveFlavorUtils.isDouyin && !TextUtils.isEmpty(C1956907em.LIZ.getValue())) {
                    ((IReportService) ServiceManager.getService(IReportService.class)).reportWithReportAnchorEvent(ReportConstant$BusinessSource.MorePanelShareButton, new C1954907eS(this.LIZLLL.a.getOwner().getSecUid(), this.LIZLLL.a.getId(), ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid()), this.LIZLLL.a);
                    return true;
                }
                return false;
            }

            @Override // X.C14NT
            public final void onSuccess(String str7, String str8) throws JSONException {
                LIZIZ(str7, str8, null);
            }

            @Override // X.InterfaceC1440310nTW
            public final void LIZIZ(String str7, String str8, Map<String, List<String>> map8) throws JSONException {
                String str9 = str7;
                if (LiveFlavorUtils.isDouyin && TextUtils.equals(str9, this.LIZLLL.B) && TextUtils.equals(str8, MiPushCommandMessage.KEY_COMMAND)) {
                    return;
                }
                this.LIZLLL.B = str9;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1819606xj c1819606xj = this.LIZLLL;
                if (jCurrentTimeMillis - c1819606xj.C >= 2000) {
                    c1819606xj.C = System.currentTimeMillis();
                    if (!TextUtils.equals(str9, "share_to_story") || !C1782906ro.LIZ()) {
                        C1819606xj c1819606xj2 = this.LIZLLL;
                        long id = c1819606xj2.a.getId();
                        String labels = this.LIZLLL.a.getLabels();
                        GenerateApiMap generateApiMap = new GenerateApiMap();
                        generateApiMap.putIfNotNull("target_id", String.valueOf(C1HO5.LIZ(str9)));
                        generateApiMap.putIfNotNull("share_type", String.valueOf(1));
                        generateApiMap.putIfNotNull("common_label_list", String.valueOf(labels));
                        HashMap<String, String> map9 = generateApiMap.getMap();
                        C1713006gX.LIZLLL().getClass();
                        Observable<C941030aUE<ShareReportResult>> observableSendShare = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendShare(id, map9);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        observableSendShare.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(c1819606xj2, 423), RxUtil.LIZIZ);
                        if (DataCenterExtensionsKt.isAnchor(c1819606xj2.i, false)) {
                            LivePluginSPIManager.LJFF.getClass();
                            C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
                            c2320471Fla.LJ(new C04QC() { // from class: X.06rr
                                @Override // X.C04QC
                                public final void onSuccess(Object obj4, String str10) {
                                    ((IMiddlewareBroadcastService) obj4).justReportRoomEvent(9, 0L, 16, "");
                                }
                            });
                            c2320471Fla.LIZ.LIZ();
                            c2320471Fla.LJI();
                            c2320471Fla.requireByUser("ToolbarShareBehavior");
                        }
                    }
                }
                if (DouPlusUtil.LIZJ(this.LIZLLL.i) && this.LIZLLL.a.author() != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("anchor_id", this.LIZLLL.a.author().getIdString());
                        jSONObject.put("room_id", String.valueOf(this.LIZLLL.a.getId()));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarShareBehavior$9", "onSuccessWithExtra", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C18452074l.LJFF(jSONObject);
                    ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    Mob.Extra extraObtain = Mob.Extra.obtain();
                    extraObtain.putAdExtra(jSONObject);
                    extraObtain.putAll(DouPlusUtil.LJ(this.LIZLLL.i));
                    iLiveDouPlusService.logEvent(true, "live_ad", "live_share", extraObtain.map());
                }
                if (DouPlusUtil.LIZLLL(this.LIZLLL.i) && this.LIZLLL.a.author() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("anchor_id", this.LIZLLL.a.author().getIdString());
                        jSONObject2.put("room_id", String.valueOf(this.LIZLLL.a.getId()));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.too.ToolbarShareBehavior$9", "onSuccessWithExtra", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C18452074l.LJFF(jSONObject2);
                    ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                    Mob.Extra extraObtain2 = Mob.Extra.obtain();
                    extraObtain2.putAdExtra(jSONObject2);
                    extraObtain2.putAll(DouPlusUtil.LJFF(this.LIZLLL.i));
                    iLiveDouPlusService2.logEvent(true, "live_ad", "live_share", extraObtain2.map());
                }
                if (TextUtils.equals("vip_im", str9)) {
                    Lazy<VipIMManager> lazy2 = VipIMManager.LJFF;
                    C1783106rq.LIZ().LIZ(false);
                    HashMap map10 = new HashMap();
                    map10.put("inquiry_form", "share");
                    C2359291HGy.LIZLLL().sendLog("livesdk_VIPinquiry_click", map10, C274780Aj3.class, Room.class);
                }
                if (map8 != null) {
                    HashMap map11 = (HashMap) map8;
                    List list = (List) map11.get("to_user_ids");
                    List list2 = (List) map11.get("conversation_ids");
                    HashMap map12 = new HashMap();
                    if (!CollectionUtils.isEmpty(list)) {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            map12.clear();
                            map12.put("to_user_id", list.get(i2));
                            map12.putAll(C1822006y7.LIZ(this.LIZLLL.a, (String) list.get(i2)));
                            this.LIZLLL.LIZLLL(str9, str8, map12, map3, z);
                        }
                    }
                    if (!CollectionUtils.isEmpty(list2)) {
                        for (int i3 = 0; i3 < list2.size(); i3++) {
                            map12.clear();
                            map12.put("conversation_id", list2.get(i3));
                            map12.putAll(C1822006y7.LIZ(this.LIZLLL.a, null));
                            this.LIZLLL.LIZLLL(str9, str8, map12, map3, z);
                        }
                    }
                    if (CollectionUtils.isEmpty(list) && CollectionUtils.isEmpty(list2)) {
                        C1819606xj c1819606xj3 = this.LIZLLL;
                        c1819606xj3.LIZLLL(str9, str8, C1822006y7.LIZ(c1819606xj3.a, null), map3, z);
                        return;
                    }
                    return;
                }
                HashMap map13 = new HashMap();
                map13.putAll(C1822006y7.LIZ(this.LIZLLL.a, null));
                if (c20675715oe.LLFII) {
                    map13.put("enter_from", "share_panel");
                    if (TextUtils.equals(str9, "link")) {
                        str9 = "copy";
                    }
                }
                this.LIZLLL.LIZLLL(str9, str8, map13, map3, z);
            }
        });
    }

    public C1819606xj(Context context, FragmentActivity fragmentActivity, InterfaceC1485280oe3 interfaceC1485280oe3, RoomContext roomContext, DataCenter dataCenter) {
        this.b = context;
        this.c = fragmentActivity;
        this.e = interfaceC1485280oe3;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.r = compositeDisposable;
        this.f = roomContext;
        this.i = dataCenter;
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C1528605rt.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 422)));
    }

    public final void LIZLLL(String str, String str2, Map map, Map map2, boolean z) {
        Object obj;
        Object obj2;
        HashMap map3 = new HashMap();
        map3.putAll(map);
        map3.put("share_platform", str);
        if (TextUtils.equals(str, "share_to_story")) {
            map3.put("share_platform", "share_to_diary");
        }
        String str3 = "0";
        map3.put("is_pyramid_sale", "0");
        map3.put("type", str2);
        map3.put("share_type", str2);
        map3.put("request_page", "live_room");
        if (z) {
            map3.put("is_outer_head", ProfileManager.VERSION);
        }
        if (!((Boolean) this.i.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (!C07NN.LIZLLL(this.i).ch()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map3.put("is_paidlive", obj2);
        map3.put("watch_paidlive_status", C07NN.LIZLLL(this.i).LIZJ().LJIIJ(this.i));
        if (this.f1227m) {
            str3 = ProfileManager.VERSION;
        }
        map3.put("is_from_shopping_guide", str3);
        map3.put("shopping_guide_id", this.n);
        map3.put("is_vr_machine", VrUtils.LJIIJJI(this.i));
        map3.put("room_orientation", obj);
        map3.put("enter_from", "share_panel");
        if (map2 != null && map2.containsKey("locallife_live_params")) {
            String str4 = (String) map2.get("locallife_live_params");
            Room room = this.a;
            HashMap map4 = new HashMap();
            if (!TextUtils.isEmpty(str4)) {
                if (room != null) {
                    try {
                        map4.put("life_share_id", room.lifeShareId);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too16", "gloclifshp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                String strOptString = new JSONObject(str4).optString("share_info");
                if (!TextUtils.isEmpty(strOptString)) {
                    Map<String, String> localLifeShareParams = ((ILiveShareService) ServiceManager.getService(ILiveShareService.class)).getLocalLifeShareParams(strOptString);
                    if (!localLifeShareParams.isEmpty()) {
                        map4.putAll(localLifeShareParams);
                    }
                }
            }
            map3.putAll(map4);
        }
        C2359291HGy.LIZLLL().sendLog("share", map3, new C274780Aj3(), Room.class, LiveAdLog.inst());
    }
}
