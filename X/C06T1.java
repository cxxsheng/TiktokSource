package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_SOCIAL_MATRIX_PAGE_CONFIG;
import com.bytedance.android.livesdk.livematrix.LiveMatrixApi;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06T1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06T1 extends C06RW {
    public Disposable h;
    public boolean i;
    public final C1648406Qt j;

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        if (this.i) {
            return CollectionsKt__CollectionsKt.arrayListOf(ToolbarButton.LIVE_MATRIX);
        }
        return new ArrayList();
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        C1673506aA.LIZJ().LIZJ(this.j, ToolbarButton.LIVE_MATRIX);
        this.h = ((LiveMatrixApi) LiveClient.get().getService(LiveMatrixApi.class)).checkLiveMatrixEntrance().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 625), 391), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(398), 391));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.06Qt] */
    public C06T1(C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.j = new C078W() { // from class: X.06Qt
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
                return C1770006pj.LJJIIJZLJL;
            }

            @Override // X.C078W
            public final boolean showRedDot() {
                Boolean boolLIZ = LivePluginProperties.LIVE_SHOW_LIVE_MATRIX_RED_DOT.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                return boolLIZ.booleanValue();
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1648406Qt.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZIZ(String str) {
                String str2;
                String functionTypeForLog;
                InterfaceC1162204Zt<Room> room;
                Room value;
                HashMap map = new HashMap();
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                    str2 = "voice_live";
                } else {
                    str2 = "video_live";
                }
                map.put("live_type", str2);
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService == null || (functionTypeForLog = iInteractService.getFunctionTypeForLog()) == null) {
                    functionTypeForLog = "live";
                }
                map.put("function_type", functionTypeForLog);
                map.put("action_type", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_related_room_click", map, Room.class, C274780Aj3.class);
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                LIZIZ("show");
            }

            public static void LIZ(C1648406Qt c1648406Qt, View view) {
                Context context;
                Room value;
                Long lValueOf;
                String ownerUserIdString;
                String str;
                InterfaceC1162204Zt<Room> room;
                c1648406Qt.getClass();
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHOW_LIVE_MATRIX_RED_DOT;
                if (pluginProperty.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                    C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
                }
                String simpleName = null;
                if (view != null && (context = view.getContext()) != null) {
                    LIVE_SOCIAL_MATRIX_PAGE_CONFIG live_social_matrix_page_config = LIVE_SOCIAL_MATRIX_PAGE_CONFIG.INSTANCE;
                    String detailScheme = live_social_matrix_page_config.getValue().getDetailScheme();
                    if (detailScheme == null) {
                        detailScheme = "sslocal://webcast_lynxview?type=popup&hide_nav_bar=1&gravity=bottom&height=484";
                    }
                    C07Y1 c07y1 = new C07Y1(detailScheme);
                    String detailUrl = live_social_matrix_page_config.getValue().getDetailUrl();
                    if (detailUrl == null) {
                        detailUrl = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/lynx/social_union_matrix_lynx_douyin/pages/live_matrix_detail/template.js?business_type=matrix_share&initialProps=%5B%22current_user%22%5D";
                    }
                    c07y1.LIZIZ("url", detailUrl);
                    C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                        value = room.getValue();
                    } else {
                        value = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (value != null) {
                        lValueOf = Long.valueOf(value.getId());
                    } else {
                        lValueOf = null;
                    }
                    linkedHashMap.put("room_id", String.valueOf(lValueOf));
                    if (value != null) {
                        ownerUserIdString = value.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
                    linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
                    if (value != null && value.isLiveTypeAudio()) {
                        str = "voice_live";
                    } else {
                        str = "video_live";
                    }
                    linkedHashMap.put("live_type", str);
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
                    }
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, c07y1.LIZJ());
                    LIZIZ("click");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1648406Qt.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarLiveMatrixBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarLiveMatrixBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
