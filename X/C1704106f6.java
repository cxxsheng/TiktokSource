package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowOpenDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1704106f6 implements C07CS {
    public final Context a;
    public DataCenter b;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C07CS
    public final void P8() {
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
    public final boolean showRedDot() {
        Boolean bool = Boolean.FALSE;
        return Intrinsics.areEqual(new PluginProperty("toolbar_vs_video_float_window_shown", bool).LIZ(), bool);
    }

    public C1704106f6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1704106f6.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
        if (AnonymousClass0731.LJI.LIZ().booleanValue() && C1704206f7.LIZ().LIZIZ(this.a)) {
            z = true;
        } else {
            z = false;
        }
        view.setSelected(z);
        this.b = dataCenter;
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
        Pair[] pairArr = new Pair[1];
        if (view.isSelected()) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[0] = TuplesKt.to("vs_switch_status", str);
        c1721806hxLIZ.LIZLLL("mini_window_setting_icon_show", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    public static void LIZ(C1704106f6 c1704106f6, View view) {
        String str;
        DataCenter dataCenter = c1704106f6.b;
        String simpleName = null;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
        boolean z = true;
        Pair[] pairArr = new Pair[1];
        if (view != null && view.isSelected()) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[0] = TuplesKt.to("vs_switch_status", str);
        c1721806hxLIZ.LIZLLL("mini_window_setting_icon_click", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
        if (view != null && view.isSelected()) {
            PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LJI;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        } else {
            if (!C1704206f7.LIZ().LIZIZ(c1704106f6.a)) {
                C1704206f7.LIZ().LIZ(c1704106f6.a);
            } else {
                PluginProperty<Boolean> pluginProperty2 = AnonymousClass0731.LJ;
                if (!pluginProperty2.LIZ().booleanValue()) {
                    ReplayFloatWindowOpenDialog replayFloatWindowOpenDialog = new ReplayFloatWindowOpenDialog(c1704106f6.a);
                    DataCenter dataCenter2 = c1704106f6.b;
                    if (dataCenter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
                        dataCenter2 = null;
                    }
                    replayFloatWindowOpenDialog.showDialog(dataCenter2);
                    C289910BHu.LJ(pluginProperty2, Boolean.TRUE);
                }
            }
            PluginProperty<Boolean> pluginProperty3 = AnonymousClass0731.LJI;
            Boolean bool2 = Boolean.TRUE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, bool2);
            PluginProperty<Boolean> pluginProperty4 = AnonymousClass0731.LIZLLL;
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, bool2);
        }
        if (view != null) {
            if (!AnonymousClass0731.LJI.LIZ().booleanValue() || !C1704206f7.LIZ().LIZIZ(c1704106f6.a)) {
                z = false;
            }
            view.setSelected(z);
        }
        C289910BHu.LJ(new PluginProperty("toolbar_vs_video_float_window_shown", Boolean.FALSE), Boolean.TRUE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1704106f6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.fl.ReplayToolbarFloatWindowBehavior", "com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayToolbarFloatWindowBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
