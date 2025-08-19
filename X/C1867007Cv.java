package X;

import Y.AConsumerS91S0100000_3;
import Y.AObjectS183S0200000_3;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.business.douplus.DouShopItemCheckPresenter;
import com.bytedance.android.livesdk.business.douplus.DouShopItemCheckPresenter$collectItemCheckStatusFlow$1;
import com.bytedance.android.livesdk.chatroom.event.NewLiveProfileDialogShowEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.Pair;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.07Cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1867007Cv implements C078W, C07CX {
    public final String a;
    public final DataCenter b;
    public Dialog c;
    public final CompositeDisposable d = new CompositeDisposable();
    public DouShopItemCheckPresenter e;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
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
    public final RedDot q() {
        return C1770006pj.LJ;
    }

    public static boolean LIZ() {
        if ((C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE) || C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE_MORE) || C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE_AUDIENCE)) && ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).shouldShowLocalPromotion()) {
            return true;
        }
        return false;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
        if (!DouPlusUtil.LJI(currentUser.getSecUid()).LIZ().booleanValue() && !DouPlusUtil.getMorePanelShowDouPlusEntry(currentUser.getSecUid()).LIZ().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C07CX
    public final void onShow() {
        String str;
        long id;
        Object idString;
        boolean z;
        String str2;
        Object idString2;
        long id2;
        String str3;
        Room room = (Room) this.b.get("data_room", (String) null);
        Mob.Extra extraObtain = Mob.Extra.obtain();
        DataCenter dataCenter = this.b;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue()) {
            str = "tool_panel";
        } else {
            str = "share_panel";
        }
        extraObtain.put("entrance_type", str);
        extraObtain.put("pay_mode", "dou_not_iap");
        if (room == null) {
            id = 0;
        } else {
            id = room.getId();
        }
        extraObtain.put("room_id", String.valueOf(id));
        if (room == null) {
            idString = 0;
        } else {
            idString = room.author().getIdString();
        }
        extraObtain.put("anchor_id", String.valueOf(idString));
        C1805706vU c1805706vULIZ = C1805606vT.LIZ(ToolbarButton.DOU_PLUS_PROMOTE.name(), C1806106vY.LIZ.LIZIZ);
        if (c1805706vULIZ != null && c1805706vULIZ.LIZJ < c1805706vULIZ.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str2 = "";
        } else {
            str2 = "red_dot";
        }
        extraObtain.put("notice_type", str2);
        extraObtain.put("enter_from", "live");
        if (LIZ()) {
            boolean zBooleanValue = ((Boolean) this.b.get("data_is_anchor", (String) bool)).booleanValue();
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            Mob.Extra extraObtain2 = Mob.Extra.obtain();
            extraObtain2.put("local_ads_referer", C18452074l.LIZJ());
            extraObtain2.put("local_ads_exposure_position", ProfileManager.VERSION);
            extraObtain2.put("local_ads_entrance_level", "2");
            extraObtain2.put("local_ads_entrance_type", ProfileManager.VERSION);
            extraObtain2.put("local_ads_order_type", ProfileManager.VERSION);
            extraObtain2.put("local_ads_anchor_type", "4");
            extraObtain2.put("local_identity", iLiveDouPlusService.getLocalPromotionIdentity());
            StringBuilder sb = StringBuilderCache.get();
            if (room != null && room.author() != null) {
                idString2 = room.author().getIdString();
            } else {
                idString2 = 0;
            }
            sb.append(idString2);
            sb.append("_");
            if (room == null) {
                id2 = 0;
            } else {
                id2 = room.getId();
            }
            sb.append(id2);
            extraObtain2.put("basic_information", StringBuilderCache.release(sb));
            extraObtain2.put("entrance_type", "benditui-live-more");
            if (zBooleanValue) {
                str3 = "true";
            } else {
                str3 = "false";
            }
            extraObtain2.put("is_own", str3);
            iLiveDouPlusService.logEvent(false, "local_ads_show", "", extraObtain2.map());
        } else {
            String str4 = "my_group";
            if (DouPlusUtil.LIZIZ(this.b).isEcpEntryMode) {
                ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                if (!((Boolean) this.b.get("data_is_anchor", (String) bool)).booleanValue()) {
                    str4 = "other_group";
                }
                extraObtain.put("serving_type", str4);
                iLiveDouPlusService2.logEvent(false, "show_live_shop_promote", "", extraObtain.map());
            } else {
                ILiveDouPlusService iLiveDouPlusService3 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                extraObtain.put("target_step", ProfileManager.VERSION);
                extraObtain.put("dou_plus_medium", "live");
                extraObtain.put("dou_plus_entrance_type", ProfileManager.VERSION);
                extraObtain.put("dou_plus_entrance_level", "2");
                extraObtain.put("dou_plus_referer", "live");
                if (!((Boolean) this.b.get("data_is_anchor", (String) bool)).booleanValue()) {
                    str4 = "other_group";
                }
                extraObtain.put("dou_plus_serving_type", str4);
                extraObtain.put("dou_plus_order_type", "live");
                iLiveDouPlusService3.logEvent(false, "show_dou_plus", "", extraObtain.map());
            }
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && C18581079k.LIZ(((Boolean) dataCenter2.get("data_is_anchor", (String) bool)).booleanValue())) {
            AwemePaasTargetUtilsKt.call(new C07CH("tool_panel", 1, "", ""));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1867007Cv.class.getName());
            LIZIZ(this, view);
        }
    }

    public void onEvent(NewLiveProfileDialogShowEvent newLiveProfileDialogShowEvent) {
        if (this.c != null) {
            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).showDialogContent(this.c, !newLiveProfileDialogShowEvent.isShow());
        }
    }

    public void onEvent(C1803306v6 c1803306v6) {
        if (this.c != null) {
            ((ILiveRenQiBaoService) ServiceManager.getService(ILiveRenQiBaoService.class)).showDialogContent(this.c, !c1803306v6.LIZ);
        }
    }

    public C1867007Cv(String str, DataCenter dataCenter) {
        this.a = str;
        this.b = dataCenter;
    }

    public final <T> void LIZJ(Class<T> cls, Consumer<T> consumer) {
        this.d.add(RxBus.LIZJ().LIZIZ(cls).subscribe(consumer));
    }

    public static void LJ(DataCenter dataCenter, boolean z) {
        ToolbarButton toolbarButton;
        String str;
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null && dataCenter != null) {
            dataCenter.lambda$put$1("is_type_up_cart", Boolean.TRUE);
            InterfaceC1801606up ecpService = iLiveDouPlusService.getEcpService();
            if (ecpService == null) {
                return;
            }
            if (z) {
                C078V c078vLJFF = C1673506aA.LJFF();
                toolbarButton = ToolbarButton.DOU_PLUS_PROMOTE;
                c078vLJFF.LJ(toolbarButton.extended());
            } else {
                C078V c078vLJFF2 = C1673506aA.LJFF();
                toolbarButton = ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE;
                c078vLJFF2.LJ(toolbarButton.extended());
            }
            Pair<Integer, String> pairLIZ = ecpService.LIZ();
            int iIntValue = pairLIZ.getFirst().intValue();
            toolbarButton.dynamicWrapToolbarButton(toolbarButton, R.string.__res_0x7f119568, iIntValue, iIntValue);
            C1673506aA.LJFF().LIZ(toolbarButton.extended());
            Room room = (Room) dataCenter.get("data_room");
            if (room != null && room.author() != null) {
                Uri.Builder builderBuildUpon = Uri.parse(pairLIZ.getSecond()).buildUpon();
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("sec_anchor_id", room.author().getSecUid()).appendQueryParameter("room_id", room.getIdStr());
                if (z) {
                    str = "tool_panel";
                } else {
                    str = "share_panel";
                }
                builderAppendQueryParameter.appendQueryParameter("entrance_type", str);
                if (z) {
                    builderBuildUpon.appendQueryParameter("utm_term", "dou-live-more-zhubo");
                }
                DouPlusEntry douPlusEntry = new DouPlusEntry(true, builderBuildUpon.toString());
                douPlusEntry.isEcpEntryMode = true;
                DouPlusUtil.LJIIJ(douPlusEntry, room, dataCenter);
            }
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) throws Throwable {
        String string;
        if (UserSetting.LIZIZ()) {
            IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
            if (iUserServiceV2 != null) {
                iUserServiceV2.updateCurrentUser(dataCenter, "DouPlusToolBarBehavior").subscribe(new LiveEmptyObserver());
            }
        } else {
            ((IUserService) ServiceManager.getService(IUserService.class)).user().updateCurrentUser().subscribe(new LiveEmptyObserver());
        }
        if (LiveFlavorUtils.isDouyin) {
            if (LIZ()) {
                ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).showLocalPromotion(view);
                return;
            }
            Context context = view.getContext();
            String string2 = "";
            if (context == null || context.getResources() == null) {
                string = "";
            } else {
                string = context.getResources().getString(R.string.__res_0x7f119568);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
            if (textView != null && textView.getText() != null) {
                string2 = textView.getText().toString();
            }
            if (TextUtils.equals(string, string2)) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
            int douPlusLogoResId = ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).getDouPlusLogoResId(((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue(), new SSettingKey<Boolean>() { // from class: X.07D1
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue());
            if (douPlusLogoResId != 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(douPlusLogoResId);
            }
        }
        if (!LIZ() && !DouPlusUtil.LIZIZ(this.b).isEcpEntryMode) {
            PluginProperty<Boolean> morePanelShowDouPlusEntry = DouPlusUtil.getMorePanelShowDouPlusEntry(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid());
            Boolean bool = Boolean.TRUE;
            morePanelShowDouPlusEntry.getClass();
            C289910BHu.LJ(morePanelShowDouPlusEntry, bool);
        }
    }

    public static void LIZIZ(final C1867007Cv c1867007Cv, View view) {
        String str;
        long id;
        Object idString;
        boolean z;
        String str2;
        String str3;
        String secUid;
        boolean z2;
        String strRelease;
        String str4;
        int i;
        c1867007Cv.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            if (LIZ()) {
                ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).onLocalPromotionClick(view, C18452074l.LIZJ(), ((Boolean) c1867007Cv.b.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue(), new InterfaceC20721915w6() { // from class: X.07D0
                    @Override // X.InterfaceC20721915w6
                    public final void LIZ() {
                        DataCenter dataCenter = this.LIZ.b;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("data_dou_plus_dialog_showing", Boolean.TRUE);
                        }
                    }

                    @Override // X.InterfaceC20721915w6
                    public final void LIZIZ() {
                        DataCenter dataCenter = this.LIZ.b;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("data_dou_plus_dialog_showing", Boolean.FALSE);
                        }
                    }
                });
            } else {
                IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                PluginProperty<Boolean> pluginPropertyLJI = DouPlusUtil.LJI(currentUser.getSecUid());
                Boolean bool = Boolean.TRUE;
                C289910BHu.LJ(pluginPropertyLJI, bool);
                int secret = currentUser.getSecret();
                boolean zBooleanValue = ((Boolean) c1867007Cv.b.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
                if (secret == 1 && zBooleanValue) {
                    if (DouPlusUtil.LIZIZ(c1867007Cv.b).isEcpEntryMode) {
                        i = R.string.__res_0x7f119219;
                    } else {
                        i = R.string.__res_0x7f119218;
                    }
                    ToastUtil.centerToast(i);
                } else {
                    if (DataCenterExtensionsKt.isBroadcastVideo(c1867007Cv.b) || DataCenterExtensionsKt.isBroadcastAudio(c1867007Cv.b)) {
                        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_douplus_click", Room.class);
                    }
                    Room room = (Room) c1867007Cv.b.get("data_room", (String) null);
                    Mob.Extra extraObtain = Mob.Extra.obtain();
                    String str5 = "tool_panel";
                    if (((Boolean) c1867007Cv.b.get("data_is_anchor")).booleanValue()) {
                        str = "tool_panel";
                    } else {
                        str = "share_panel";
                    }
                    extraObtain.put("entrance_type", str);
                    extraObtain.put("pay_mode", "dou_not_iap");
                    if (room == null) {
                        id = 0;
                    } else {
                        id = room.getId();
                    }
                    extraObtain.put("room_id", String.valueOf(id));
                    if (room == null) {
                        idString = 0;
                    } else {
                        idString = room.author().getIdString();
                    }
                    extraObtain.put("anchor_id", String.valueOf(idString));
                    C1805706vU c1805706vULIZ = C1805606vT.LIZ(ToolbarButton.DOU_PLUS_PROMOTE.name(), C1806106vY.LIZ.LIZIZ);
                    if (c1805706vULIZ != null && c1805706vULIZ.LIZJ < c1805706vULIZ.LIZIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        str2 = "";
                    } else {
                        str2 = "red_dot";
                    }
                    extraObtain.put("notice_type", str2);
                    extraObtain.put("enter_from", "live");
                    String str6 = "my_group";
                    if (DouPlusUtil.LIZIZ(c1867007Cv.b).isEcpEntryMode) {
                        if (ServiceManager.getService(ILiveDouPlusService.class) != null && ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).isLiveDouShopClickItemCheckEnabled()) {
                            DouShopItemCheckPresenter douShopItemCheckPresenter = c1867007Cv.e;
                            if (douShopItemCheckPresenter != null) {
                                CoroutineScopeKt.cancel$default(douShopItemCheckPresenter.LIZIZ, null, 1, null);
                            } else {
                                c1867007Cv.e = new DouShopItemCheckPresenter();
                            }
                            c1867007Cv.e.LIZIZ(c1867007Cv.a);
                        }
                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                        if (((Boolean) c1867007Cv.b.get("data_is_anchor")).booleanValue()) {
                            str4 = "my_group";
                        } else {
                            str4 = "other_group";
                        }
                        extraObtain.put("serving_type", str4);
                        iLiveDouPlusService.logEvent(false, "click_live_shop_promote", "", extraObtain.map());
                    } else {
                        ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                        extraObtain.put("target_step", ProfileManager.VERSION);
                        extraObtain.put("dou_plus_medium", "live");
                        if (((Boolean) c1867007Cv.b.get("data_is_anchor")).booleanValue()) {
                            str3 = "my_group";
                        } else {
                            str3 = "other_group";
                        }
                        extraObtain.put("dou_plus_serving_type", str3);
                        extraObtain.put("dou_plus_entrance_type", ProfileManager.VERSION);
                        extraObtain.put("dou_plus_entrance_level", "2");
                        extraObtain.put("dou_plus_referer", "live");
                        extraObtain.put("dou_plus_order_type", "live");
                        iLiveDouPlusService2.logEvent(false, "click_dou_plus", "", extraObtain.map());
                    }
                    c1867007Cv.d.clear();
                    c1867007Cv.LIZJ(NewLiveProfileDialogShowEvent.class, new AConsumerS91S0100000_3(c1867007Cv, 76));
                    if (room == null || room.author() == null || TextUtils.isEmpty(room.author().getSecUid())) {
                        secUid = "";
                    } else {
                        secUid = room.author().getSecUid();
                    }
                    C077Z c077z = C077Z.LIZ;
                    if ((c077z.getValue().LIZJ() == 3 || c077z.getValue().LIZJ() == 4) && ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).getRenQiBaoSwitch(secUid) && !DouPlusUtil.LIZIZ(c1867007Cv.b).isEcpEntryMode) {
                        if (c077z.getValue().LIZJ() == 3) {
                            HashMap map = new HashMap();
                            map.put("is_live", "dou_plus");
                            map.put(Scene.SCENE_SERVICE, "dou_plus");
                            map.put("sec_anchor_id", secUid);
                            map.put("live_type", C0C7G.LIZ((C17NH) c1867007Cv.b.get("data_live_mode", (String) LiveMode.VIDEO)));
                            Uri.Builder builderBuildUpon = Uri.parse(c077z.getValue().LIZLLL()).buildUpon();
                            if (!zBooleanValue) {
                                str5 = "share_panel";
                            }
                            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("entrance_type", str5).appendQueryParameter("enter_from", "live");
                            if (!zBooleanValue) {
                                str6 = "other_group";
                            }
                            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("serving_type", str6).appendQueryParameter("font_scale", "1.0").appendQueryParameter("sec_anchor_id", room.author().getSecUid()).appendQueryParameter("room_id", room.getIdStr());
                            StringBuilder sb = StringBuilderCache.get();
                            if (room.getRoomAuthStatus() != null) {
                                z2 = !room.getRoomAuthStatus().isEnableUserCard();
                            } else {
                                z2 = false;
                            }
                            sb.append(z2);
                            sb.append("");
                            builderAppendQueryParameter2.appendQueryParameter("encrypt_audience", StringBuilderCache.release(sb)).appendQueryParameter("unique_entrance", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dou_plus_source=douyin&dou_plus_sub_source=origin_entrance&sec_anchor_id=");
                            sb2.append(room.author().getSecUid());
                            sb2.append("&room_id=");
                            sb2.append(room.getIdStr());
                            sb2.append("&");
                            sb2.append("is_in_live");
                            sb2.append("=");
                            sb2.append(ProfileManager.VERSION);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            if (zBooleanValue) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(strRelease2);
                                sb3.append("&dou_plus_medium=live_own_hot&entrance_type=tool_panel");
                                strRelease = StringBuilderCache.release(sb3);
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(strRelease2);
                                sb4.append("&dou_plus_medium=live_other_share_hot&entrance_type=share_panel");
                                strRelease = StringBuilderCache.release(sb4);
                            }
                            builderBuildUpon.appendQueryParameter("another_link_dynamic_params", strRelease);
                            c1867007Cv.c = ((ILiveRenQiBaoService) ServiceManager.getService(ILiveRenQiBaoService.class)).showRenQiBaoDialog(view.getContext(), map, builderBuildUpon.toString(), new InterfaceC20721315w0() { // from class: X.07Cx
                                @Override // X.InterfaceC20721315w0
                                public final void onDismiss() {
                                    C1867007Cv c1867007Cv2 = this.LIZ;
                                    c1867007Cv2.c = null;
                                    c1867007Cv2.d.clear();
                                    DataCenter dataCenter = this.LIZ.b;
                                    if (dataCenter != null) {
                                        dataCenter.lambda$put$1("data_ren_qi_bao_dialog_showing", Boolean.FALSE);
                                    }
                                }

                                @Override // X.InterfaceC20721315w0
                                public final void onShow() {
                                    C1867007Cv c1867007Cv2 = this.LIZ;
                                    if (c1867007Cv2.b != null) {
                                        c1867007Cv2.LIZJ(C1803306v6.class, new AConsumerS91S0100000_3(c1867007Cv2, 77));
                                        this.LIZ.b.lambda$put$1("data_ren_qi_bao_dialog_showing", Boolean.TRUE);
                                    }
                                }
                            });
                            String secUid2 = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(secUid2);
                            sb5.append(room.getId());
                            C289910BHu.LJ(DouPlusUtil.LJI(StringBuilderCache.release(sb5)), bool);
                            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("camera");
                        } else if (c077z.getValue().LIZJ() == 4) {
                            c1867007Cv.LIZLLL(view.getContext(), DouPlusUtil.LIZIZ(c1867007Cv.b).douPlusEntry, true);
                        }
                    } else if (ServiceManager.getService(ILiveDouPlusService.class) != null && ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).isLiveDouShopClickItemCheckEnabled() && DouPlusUtil.LIZIZ(c1867007Cv.b).isEcpEntryMode) {
                        DouShopItemCheckPresenter douShopItemCheckPresenter2 = c1867007Cv.e;
                        if (douShopItemCheckPresenter2 != null) {
                            BuildersKt__Builders_commonKt.launch$default(douShopItemCheckPresenter2.LIZIZ, null, null, new DouShopItemCheckPresenter$collectItemCheckStatusFlow$1(douShopItemCheckPresenter2, room, zBooleanValue, new AObjectS183S0200000_3(c1867007Cv, view, 1), c1867007Cv.a, null), 3, null);
                        }
                    } else {
                        c1867007Cv.LIZLLL(view.getContext(), DouPlusUtil.LIZIZ(c1867007Cv.b).douPlusEntry, false);
                    }
                    if (room != null) {
                        String secUid22 = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid();
                        StringBuilder sb52 = StringBuilderCache.get();
                        sb52.append(secUid22);
                        sb52.append(room.getId());
                        C289910BHu.LJ(DouPlusUtil.LJI(StringBuilderCache.release(sb52)), bool);
                    }
                    ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("camera");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1867007Cv.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.bu.dou1.dou33", "com_bytedance_android_livesdk_business_douplus_DouPlusToolBarBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(Context context, String str, boolean z) {
        InterfaceC20721915w6 interfaceC20721915w6;
        boolean z2;
        String strRelease;
        HashMap map = new HashMap();
        map.put("is_live", ProfileManager.VERSION);
        map.put(Scene.SCENE_SERVICE, "dou_plus");
        map.put("sec_anchor_id", this.a);
        map.put("live_type", C0C7G.LIZ((C17NH) this.b.get("data_live_mode", (String) LiveMode.VIDEO)));
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("dou_plus_source", "douyin").appendQueryParameter("dou_plus_sub_source", "origin_entrance").appendQueryParameter("is_in_live", ProfileManager.VERSION);
        boolean zBooleanValue = ((Boolean) this.b.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        Room room = (Room) this.b.get("data_room", (String) null);
        if (zBooleanValue) {
            builderBuildUpon.appendQueryParameter("dou_plus_serving_type", "my_group");
        } else {
            builderBuildUpon.appendQueryParameter("dou_plus_serving_type", "other_group");
        }
        if (PadConfigUtils.LIZJ() || FoldScreenUtils.LJ()) {
            builderBuildUpon.appendQueryParameter("is_pad", ProfileManager.VERSION);
        }
        builderBuildUpon.appendQueryParameter("dou_plus_medium", "live").appendQueryParameter("dou_plus_entrance_type", ProfileManager.VERSION).appendQueryParameter("target_step", ProfileManager.VERSION).appendQueryParameter("dou_plus_entrance_level", "2").appendQueryParameter("dou_plus_referer", "live").appendQueryParameter("dou_plus_order_type", "live");
        if (z) {
            builderBuildUpon.appendQueryParameter("unique_entrance", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_from=live&font_scale=1.0&sec_anchor_id=");
            sb.append(room.author().getSecUid());
            sb.append("&ROOM_ID=");
            sb.append(room.getIdStr());
            sb.append("&encrypt_audience=");
            if (room.getRoomAuthStatus() != null) {
                z2 = !room.getRoomAuthStatus().isEnableUserCard();
            } else {
                z2 = false;
            }
            sb.append(z2);
            String strRelease2 = StringBuilderCache.release(sb);
            if (zBooleanValue) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append("&entrance_type=tool_panel&dou_plus_serving_type=my_group");
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append("&entrance_type=share_panel&dou_plus_serving_type=other_group");
                strRelease = StringBuilderCache.release(sb3);
            }
            builderBuildUpon.appendQueryParameter("another_link_dynamic_params", strRelease);
            interfaceC20721915w6 = new InterfaceC20721915w6() { // from class: X.07Cy
                @Override // X.InterfaceC20721915w6
                public final void LIZ() {
                    C1867007Cv c1867007Cv = this.LIZ;
                    if (c1867007Cv.b != null) {
                        c1867007Cv.LIZJ(C1803306v6.class, new AConsumerS91S0100000_3(c1867007Cv, 78));
                        this.LIZ.b.lambda$put$1("data_dou_plus_dialog_showing", Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC20721915w6
                public final void LIZIZ() {
                    C1867007Cv c1867007Cv = this.LIZ;
                    c1867007Cv.c = null;
                    c1867007Cv.d.clear();
                    DataCenter dataCenter = this.LIZ.b;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_dou_plus_dialog_showing", Boolean.FALSE);
                    }
                }
            };
        } else {
            interfaceC20721915w6 = new InterfaceC20721915w6() { // from class: X.07Cz
                @Override // X.InterfaceC20721915w6
                public final void LIZ() {
                    DataCenter dataCenter = this.LIZ.b;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_dou_plus_dialog_showing", Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC20721915w6
                public final void LIZIZ() {
                    C1867007Cv c1867007Cv = this.LIZ;
                    c1867007Cv.c = null;
                    c1867007Cv.d.clear();
                    DataCenter dataCenter = this.LIZ.b;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_dou_plus_dialog_showing", Boolean.FALSE);
                    }
                }
            };
        }
        if (!LIZ() && !DouPlusUtil.LIZIZ(this.b).isEcpEntryMode && LiveFlavorUtils.isDouyinOrHuoshan) {
            map.put("dou_plus_use_new_host", ProfileManager.VERSION);
        }
        this.c = ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).showDouPlusDialog(context, map, builderBuildUpon.toString(), interfaceC20721915w6);
    }
}
