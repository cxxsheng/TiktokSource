package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C07BA;
import X.C0XNL;
import X.C1621630sBy;
import X.C1673506aA;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C270180Abd;
import X.C289910BHu;
import X.InterfaceC1645106Pm;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarAudioCommentBehavior implements C078W, Observer<KVData> {
    public final Context a;
    public DataCenter b;
    public View c;
    public View d;
    public boolean e;
    public String f;
    public final Lazy g;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
        return !LivePluginProperties.RED_DOT_HAS_SHOWN_AUDIO_COMMENT.LIZ().booleanValue();
    }

    public final void LIZ() {
        boolean z;
        Room room;
        DataCenter dataCenter = this.b;
        if (dataCenter == null) {
            return;
        }
        Intrinsics.checkNotNull(dataCenter);
        boolean z2 = false;
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        DataCenter dataCenter2 = this.b;
        Intrinsics.checkNotNull(dataCenter2);
        Object obj = dataCenter2.get("data_room");
        if ((obj instanceof Room) && (room = (Room) obj) != null) {
            z = room.isScreenshot;
        } else {
            z = false;
        }
        Intrinsics.checkNotNull(num);
        if (!C270180Abd.LIZ(num.intValue(), 8) && !z) {
            z2 = true;
        }
        this.e = z2;
        int i = R.drawable.__res_0x7f0868c5;
        if (z2) {
            View view = this.d;
            if (view != null) {
                DataCenter dataCenter3 = this.b;
                Intrinsics.checkNotNull(dataCenter3);
                if (((Boolean) dataCenter3.get("data_room_audio_comment_enable", (String) Boolean.TRUE)).booleanValue()) {
                    i = R.drawable.__res_0x7f0868c4;
                }
                view.setBackgroundResource(i);
                return;
            }
            return;
        }
        if (C270180Abd.LIZ(num.intValue(), 8)) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119048);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            this.f = strLJJIII;
        } else if (z) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119056);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            this.f = strLJJIII2;
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f0868c5);
        }
        View view3 = this.c;
        if (view3 == null) {
            return;
        }
        view3.setAlpha(0.4f);
    }

    public ToolbarAudioCommentBehavior(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.e = true;
        this.f = "";
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 291));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarAudioCommentBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 872172481 && key.equals("data_link_state")) {
                LIZ();
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        dataCenter.removeObserver(this);
        this.b = null;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.c = view;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        dataCenter.observe("data_link_state", this);
        this.b = dataCenter;
        LIZ();
    }

    public static void LIZIZ(ToolbarAudioCommentBehavior toolbarAudioCommentBehavior, View view) {
        String simpleName;
        toolbarAudioCommentBehavior.getClass();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.RED_DOT_HAS_SHOWN_AUDIO_COMMENT;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        if (!toolbarAudioCommentBehavior.e) {
            if (TextUtils.isEmpty(toolbarAudioCommentBehavior.f)) {
                ToastUtil.centerToast(R.string.__res_0x7f11904c);
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11904d, toolbarAudioCommentBehavior.f));
            }
        } else {
            InterfaceC1645106Pm interfaceC1645106Pm = (InterfaceC1645106Pm) toolbarAudioCommentBehavior.g.getValue();
            interfaceC1645106Pm.setDataCenter(toolbarAudioCommentBehavior.b);
            interfaceC1645106Pm.showDialog();
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audio_comment_click", Room.class);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarAudioCommentBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAudioCommentBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAudioCommentBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
