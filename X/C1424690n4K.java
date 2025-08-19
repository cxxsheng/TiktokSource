package X;

import Y.ACListenerS75S1100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n4K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424690n4K implements InterfaceC1425010n4q {
    public C1463530o4y a;
    public DataCenter b;
    public boolean c;
    public long d;
    public boolean e;
    public C655460Pgb f;
    public String g;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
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
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LJ() {
        RxBus.LIZJ().LIZ(new C1463170o4O(this.a.LJ(), ReloadPanelType.FROM_CAHCE, false, false, 12));
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.InterfaceC1425010n4q
    public final void m7(C1463530o4y interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        this.a = interactItem;
    }

    public C1424690n4K(C1463530o4y interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        this.a = interactItem;
        this.g = "";
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1424690n4K.class.getName());
            LIZ(this, view);
        }
    }

    public final void LJII(Context context) {
        String str;
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), IRoom.class);
        if (C1424270n3e.LIZ.getValue().booleanValue()) {
            str = "特效下载中，请稍后";
        } else {
            str = "最多可同时使用一种特效/互动特效";
        }
        C1064103zA c1064103zA = new C1064103zA(context, "请先退出当前特效/互动特效", str);
        C0BVD.LIZ().getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LJFF = c1064103zA;
        builder.LIZJ(0, "我知道了", new DialogInterface.OnClickListener() { // from class: X.0n4L
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZLLL(0, true);
        builder.LJII();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    public final void LJI(final String str, String str2) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.b;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (roomSpecificSceneTypeInfo = value.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLandscapeVertical()) {
            ToastUtil.centerToast("横屏开播无法使用互动特效");
            RxBus.LIZJ().LIZ(new C1463170o4O(this.a.LJ(), ReloadPanelType.FROM_CAHCE, false, this.c, 4));
            return;
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null && iKtvService.isKtvComponentOpen()) {
            ToastUtil.centerToast("建议关闭k歌后再开启互动特效");
            IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService2 != null) {
                iKtvService2.openEffectMusicSelect(str2, new InterfaceC649520PSx() { // from class: X.0n3Q
                    @Override // X.InterfaceC649520PSx
                    public final void LIZ(C655460Pgb data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.LIZJ(str, C1431860nFt.LIZLLL, true, true, data);
                    }
                });
                return;
            }
            return;
        }
        IKtvService iKtvService3 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService3 == null) {
            return;
        }
        iKtvService3.openEffectMusicSelect(str2, new InterfaceC649520PSx() { // from class: X.0n3Q
            @Override // X.InterfaceC649520PSx
            public final void LIZ(C655460Pgb data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.LIZJ(str, C1431860nFt.LIZLLL, true, true, data);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03bf A[Catch: Exception -> 0x0403, TryCatch #6 {Exception -> 0x0403, blocks: (B:154:0x03b9, B:156:0x03bf, B:158:0x03c7), top: B:175:0x03b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025d  */
    /* JADX WARN: Type inference failed for: r0v154, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v157, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v74, types: [X.0n3S] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.C1424690n4K r23, final android.view.View r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1424690n4K.LIZ(X.0n4K, android.view.View):void");
    }

    public final void LIZIZ(Context context, final String str, final boolean z) {
        LJFF(str, "show", "");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4226, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText("确认退出互动特效");
        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, false);
        C0BVD.LIZ().getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LJFF = viewInflate;
        builder.LIZJ(0, "确认", new DialogInterface.OnClickListener() { // from class: X.0n3R
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.LIZJ(str, C1431860nFt.LIZLLL, false, z, null);
                this.a.LJFF(str, "click", "confirm");
                dialogInterface.dismiss();
            }
        });
        builder.LIZJ(1, "取消", new ACListenerS75S1100000_30(this, str, 1));
        builder.LIZLLL(0, true);
        builder.LJII();
    }

    public final void LJFF(String str, String str2, String str3) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Constants.APP_ID, str), TuplesKt.to("event_page", "interactive_extension_homepage"), TuplesKt.to("extension_name", this.a.b), TuplesKt.to("extension_type", "互动特效"), TuplesKt.to("click_btn_type", str3), TuplesKt.to("action_type", str2));
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(this.a.g);
            mapMutableMapOf.put("plugin_type", rawSeiJsonObject.optString("plugin_type"));
            mapMutableMapOf.put("price", rawSeiJsonObject.optString("single_month_price"));
            mapMutableMapOf.put("app_type", rawSeiJsonObject.optString("plugin_type"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.too24", "mcon13di", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_quit_popup", mapMutableMapOf, IRoom.class);
    }

    public final void LIZJ(final String str, final String str2, final boolean z, final boolean z2, final C655460Pgb c655460Pgb) {
        InterfaceC1162704Zy<String> interfaceC1162704ZyCo1;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) != null) {
                value = interfaceC1702306eoYl1.getValue();
            } else {
                value = null;
            }
            if (value != LiveMode.VIDEO) {
                ToastUtil.centerToast("请在视频开播时使用特效");
                LJ();
                return;
            }
        }
        if (str2.length() != 0 && str.length() != 0) {
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (interfaceC1162704ZyCo1 = roomContextLIZLLL3.co1()) != null) {
                interfaceC1162704ZyCo1.setValue(str);
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffect(str, new IFetchEffectListener() { // from class: X.0n3q
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:102:0x01ea  */
                /* JADX WARN: Removed duplicated region for block: B:106:0x01f9  */
                /* JADX WARN: Removed duplicated region for block: B:161:0x01f4 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:181:0x0097 A[SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r0v28, types: [T, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveAnchorMusicEffectTaskManager] */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.ss.android.ugc.effectmanager.effect.model.Effect r27) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 788
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1424390n3q.onSuccess(java.lang.Object):void");
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    InterfaceC1162704Zy<String> interfaceC1162704ZyCo12;
                    Intrinsics.checkNotNullParameter(e, "e");
                    RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL4 != null && (interfaceC1162704ZyCo12 = roomContextLIZLLL4.co1()) != null) {
                        interfaceC1162704ZyCo12.setValue(null);
                    }
                    this.LJ();
                }
            });
            return;
        }
        LJ();
    }
}
