package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.toolbar.ToolbarRoomIntroBehavior;
import com.bytedance.android.livesdk.chatroom.liverecord.RecordEntranceDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1769606pf implements C078W {
    public final List<ToolbarButton> a;
    public DataCenter b;
    public View c;
    public final C1769706pg d;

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
        return C1770006pj.LJIIZILJ;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        Boolean boolLIZ = LivePluginProperties.LIVE_SHOW_BROADCAST_INFO_RED_DOT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.06pg] */
    public C1769606pf(List<? extends ToolbarButton> childButtons) {
        Intrinsics.checkNotNullParameter(childButtons, "childButtons");
        this.a = childButtons;
        this.d = new InterfaceC1768706pW() { // from class: X.06pg
            @Override // X.InterfaceC1768706pW
            public final void LIZ(C1768906pY item, View itemView) {
                C078W c06pm;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                int i = item.LIZ;
                if (i == ToolbarButton.ROOM_INTRO.ordinal()) {
                    c06pm = new ToolbarRoomIntroBehavior();
                } else if (i == ToolbarButton.HASH_TAG.ordinal()) {
                    c06pm = new C300570BjY();
                } else if (i == ToolbarButton.LIVE_CONTENT.ordinal()) {
                    c06pm = new C06PM();
                } else {
                    return;
                }
                DataCenter dataCenter = this.LIZ.b;
                if (dataCenter == null) {
                    return;
                }
                c06pm.LLLLLLIL(itemView, dataCenter);
                c06pm.onClick(itemView);
                c06pm.j0(itemView, dataCenter);
            }
        };
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1769606pf.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c = view;
        this.b = dataCenter;
    }

    public static void LIZ(C1769606pf c1769606pf, View v) {
        c1769606pf.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHOW_BROADCAST_INFO_RED_DOT;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        C1673506aA.LIZJ();
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(v.getContext());
        if (fragmentActivityLIZIZ != null) {
            C1768806pX c1768806pX = RecordEntranceDialog.Companion;
            ArrayList arrayList = new ArrayList();
            List<ToolbarButton> list = c1769606pf.a;
            ToolbarButton toolbarButton = ToolbarButton.ROOM_INTRO;
            if (list.contains(toolbarButton)) {
                int iOrdinal = toolbarButton.ordinal();
                String strLJJIII = C1621630sBy.LJJIII(toolbarButton.getTitleId());
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                arrayList.add(new C1768906pY(iOrdinal, C1621630sBy.LJIIJJI(toolbarButton.getDrawableFolded()), strLJJIII));
            }
            List<ToolbarButton> list2 = c1769606pf.a;
            ToolbarButton toolbarButton2 = ToolbarButton.LIVE_CONTENT;
            if (list2.contains(toolbarButton2)) {
                int iOrdinal2 = toolbarButton2.ordinal();
                String strLJJIII2 = C1621630sBy.LJJIII(toolbarButton2.getTitleId());
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                arrayList.add(new C1768906pY(iOrdinal2, C1621630sBy.LJIIJJI(toolbarButton2.getBroadcastDrawableFolded()), strLJJIII2));
            }
            C1769706pg c1769706pg = c1769606pf.d;
            c1768806pX.getClass();
            C1768806pX.LIZ(fragmentActivityLIZIZ, arrayList, c1769706pg, true);
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_anchor_content_mgnt_click", MapsKt__MapsKt.emptyMap(), new Object[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1769606pf.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.ToolbarBroadcastInfoBehavior", "com_bytedance_android_live_broadcast_toolbar_ToolbarBroadcastInfoBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
