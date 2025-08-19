package X;

import android.content.Context;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.GameQuizWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06PI, reason: invalid class name */
/* loaded from: classes34.dex */
public class C06PI implements C078W {
    public View a;
    public final /* synthetic */ GameQuizWidget b;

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

    public C06PI(GameQuizWidget gameQuizWidget) {
        this.b = gameQuizWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C06PI.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        this.a = view;
    }

    public static void LIZ(C06PI c06pi, View view) {
        int i;
        int i2;
        int i3;
        String str;
        GameQuizWidget gameQuizWidget = c06pi.b;
        String str2 = String.format(Locale.US, "https://hotsoon.snssdk.com/hotsoon/in_app/common_live/game_guess/?room_id=%s&anchor_id=%s&user_id=%s", Long.valueOf(gameQuizWidget.c), ((Room) gameQuizWidget.dataCenter.get("data_room")).getOwner().getIdStr(), ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr());
        Context context = gameQuizWidget.context;
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (OrientationUtils.LJIIIIZZ(fragmentActivity)) {
            i = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i3 = 8388613;
            i2 = i;
        } else {
            i = (int) (displayMetrics.widthPixels / displayMetrics.density);
            i2 = 400;
            i3 = 80;
        }
        Object value = SettingKeyUtils.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String simpleName = null;
        if (!((Boolean) value).booleanValue()) {
            LiveDialogFragment.show(fragmentActivity, ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(str2).setWidth(i).setHeight(i2).setGravity(i3).setFromLabel("button").build());
        } else {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            Uri.Builder builderAppendQueryParameter = AnnieHelper.createH5SchemeBuilderByUrl(str2).appendQueryParameter("width", String.valueOf(i)).appendQueryParameter("height", String.valueOf(i2));
            if (i3 == 80) {
                str = "bottom";
            } else {
                str = "other";
            }
            iBaseBrowserService.showHybridDialog(fragmentActivity, builderAppendQueryParameter.appendQueryParameter("gravity", str).appendQueryParameter("type", "popup").build(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c06pi.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.GameQuizWidget$ToolbarGameQuizBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_GameQuizWidget$ToolbarGameQuizBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
