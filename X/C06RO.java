package X;

import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06RO extends C06RS implements C078W {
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

    @Override // X.C06RS
    public final Panel LIZIZ() {
        return Panel.MORE;
    }

    public C06RO() {
        super(ToolbarButton.ACTIVITY_ZONE, new C06RL(C06RO.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C06RS
    public final void LIZJ() {
        if (!LIZLLL()) {
            return;
        }
        PluginProperty pluginProperty = new PluginProperty("in_room_activity_bubble", Boolean.FALSE);
        if (((Boolean) pluginProperty.LIZ()).booleanValue()) {
            return;
        }
        Observable.timer(3L, TimeUnit.SECONDS).subscribe(new AConsumerS91S0100000_3(pluginProperty, 15), RxUtil.LIZIZ);
    }

    @Override // X.C06RS
    public final boolean LIZLLL() {
        RoomContext roomContextLIZLLL;
        if (!LiveFlavorUtils.isDouyinOrHuoshan || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) {
            return false;
        }
        boolean zBooleanValue = roomContextLIZLLL.isAnchor().getValue().booleanValue();
        boolean zContains = ArraysKt___ArraysKt.contains(new LiveMode[]{LiveMode.VIDEO, LiveMode.AUDIO, LiveMode.SCREEN_RECORD}, roomContextLIZLLL.Yl1().getValue());
        if (!zBooleanValue || !zContains || !new SSettingKey<Boolean>() { // from class: X.06RP
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, C06RO.class.getName());
            LJ(this, view);
        }
    }

    public static void LJFF(String str) {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return;
        }
        String idString = roomContextLIZLLL.getUser().getValue().getIdString();
        Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
        String idStr = roomContextLIZLLL.getRoom().getValue().getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_activity_center_entry", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", idString), TuplesKt.to("room_id", idStr), TuplesKt.to("action_type", str)), new Object[0]);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        LJFF("show");
    }

    public static void LJ(C06RO c06ro, View v) {
        c06ro.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        String value = new SSettingKey<String>() { // from class: X.06RQ
        }.getValue();
        if (value == null || value.length() == 0) {
            value = "sslocal://webcast_webview?url=https%3a%2f%2fwebcast.amemv.com%2ffalcon%2fwebcast_douyin%2fpage%2fanchor_center_banner%2findex.html%3fenter_from%3dlive_take_detail&pull_down_close=1&show_back=1&width_percent=100&height_percent=50&pull_down_indicator_color=white&type=popup&gravity=bottom&height=400&radius=8&hide_more=0&hide_nav_bar=0&hide_status_bar=0";
        }
        Uri uri = Uri.parse(new UrlBuilder(value).build());
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(v.getContext(), uri);
        }
        LJFF("click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c06ro.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.ToolbarActivityZoneBehavior", "com_bytedance_android_live_broadcast_toolbar_ToolbarActivityZoneBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
