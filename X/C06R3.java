package X;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06R3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06R3 implements C078W {
    public DataCenter a;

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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C06R3.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter center) {
        Object objLIZ;
        boolean z;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(center, "center");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, center);
        this.a = center;
        EpisodeInteractiveContext episodeInteractiveContext = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(center, null);
        if (c07jvLJIJI != null) {
            objLIZ = c07jvLJIJI.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof EpisodeInteractiveContext) {
            episodeInteractiveContext = (EpisodeInteractiveContext) objLIZ;
        }
        if (episodeInteractiveContext != null && (interfaceC1162204ZtZk1 = episodeInteractiveContext.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        view.setSelected(z);
        if (this.a != null) {
            InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
            Pair[] pairArr = new Pair[1];
            if (z) {
                str = "on";
            } else {
                str = "off";
            }
            pairArr[0] = TuplesKt.to("vs_switch_status", str);
            interfaceC18484075rLJIIJJI.sendLog("interactive_switch_icon_show", MapsKt__MapsKt.mutableMapOf(pairArr), IRoom.class, C274780Aj3.class);
        }
    }

    public static void LIZ(C06R3 c06r3, View view) {
        ViewModel viewModelLIZ;
        EpisodeInteractiveContext episodeInteractiveContext;
        String str;
        String simpleName = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(c06r3.a, null);
        if (c07jvLJIJI != null) {
            viewModelLIZ = c07jvLJIJI.LIZ();
        } else {
            viewModelLIZ = null;
        }
        if ((viewModelLIZ instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ) != null) {
            boolean zBooleanValue = episodeInteractiveContext.Zk1().getValue().booleanValue();
            episodeInteractiveContext.Zk1().setValue(Boolean.valueOf(!zBooleanValue));
            if (view != null) {
                view.setSelected(episodeInteractiveContext.Zk1().getValue().booleanValue());
            }
            if (episodeInteractiveContext.Zk1().getValue().booleanValue()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d20));
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d1f));
            }
            if (c06r3.a != null) {
                InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                Pair[] pairArr = new Pair[1];
                if (zBooleanValue) {
                    str = "on";
                } else {
                    str = "off";
                }
                pairArr[0] = TuplesKt.to("vs_switch_status", str);
                interfaceC18484075rLJIIJJI.sendLog("interactive_switch_icon_click", MapsKt__MapsKt.mutableMapOf(pairArr), IRoom.class, C274780Aj3.class);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c06r3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.epi.ToolbarEpisodeInteractiveSwitchBehavior", "com_bytedance_android_livesdk_interactivity_interactive_episode_ToolbarEpisodeInteractiveSwitchBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
