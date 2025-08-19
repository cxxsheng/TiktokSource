package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;

/* renamed from: X.0BeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C297380BeP implements C078W, Observer<KVData>, OnMessageListener {
    public View a;
    public View b;
    public View c;
    public TextView d;
    public DataCenter e;
    public Context f;
    public boolean g;
    public IMessageManager h;
    public RedDotView i;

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

    public void onMessage(IMessage iMessage) {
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

    public final void LIZ() {
        RedDotView redDotView;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 29) {
            Boolean boolLIZ = LivePluginProperties.LJJIL.LIZ();
            if ((boolLIZ == null || !boolLIZ.booleanValue()) && (redDotView = this.i) != null) {
                redDotView.setVisibility(0);
            }
        }
    }

    public final void LIZIZ(int i) {
        if (!this.g) {
            return;
        }
        UIUtils.setViewVisibility(this.a, i);
    }

    public final void LIZJ(int i) {
        if (this.g && this.a != null) {
            if (i > 0) {
                UIUtils.setViewVisibility(this.b, 8);
                UIUtils.setViewVisibility(this.c, 0);
            } else {
                UIUtils.setViewVisibility(this.b, 0);
                UIUtils.setViewVisibility(this.c, 8);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            iVoiceChatAdminServiceLIZ.showInviteAndPermitDialog(false, "bottom", -1);
        }
        RedDotView redDotView = this.i;
        if (redDotView != null && redDotView.b && C309430Bxq.LJI().intValue() == 29) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIL;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            RedDotView redDotView2 = this.i;
            if (redDotView2 != null) {
                redDotView2.setVisibility(8);
            }
        }
        HashMap map = new HashMap();
        map.put("action_type", "click");
        TalkRoomLogUtils.LJLIL(Integer.valueOf(C309430Bxq.LJ()), map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor", map, IRoom.class);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        KVData kVData2 = kVData;
        if (kVData2 != null && !kVData2.getKey().isEmpty() && kVData2.getData() != null && kVData2.getKey().equals("data_audio_talk_dot_with_number_show")) {
            String str = (String) kVData2.getData();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119c9b);
            if (TextUtils.isEmpty(str)) {
                this.d.setVisibility(8);
                LIZ();
                LiveAccessibilityHelper.LIZIZ(this.a, strLJJIII, true);
            } else {
                this.d.setText(str);
                this.d.setVisibility(0);
                RedDotView redDotView = this.i;
                if (redDotView != null) {
                    redDotView.setVisibility(8);
                }
                if (this.g && C0Q6W.LJIJI()) {
                    this.d.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = this.d.getMeasuredWidth();
                        if (layoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams).gravity = 48;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
                    }
                }
                View view = this.a;
                new StringBuilder();
                LiveAccessibilityHelper.LIZIZ(view, O.C(strLJJIII, "，", str), true);
            }
            try {
                LIZJ(Integer.parseInt(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.to.too35", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                LIZJ(0);
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        this.e.removeObserver(this);
        IMessageManager iMessageManager = this.h;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        this.e = dataCenter;
        dataCenter.observe("data_audio_talk_dot_with_number_show", this);
        this.g = ((Boolean) this.e.get("data_is_anchor", (String) Boolean.TRUE)).booleanValue();
        DataCenter dataCenter2 = this.e;
        if (dataCenter2 != null) {
            this.h = (IMessageManager) dataCenter2.get("data_message_manager");
        }
        IMessageManager iMessageManager = this.h;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        this.a = view;
        this.f = view.getContext();
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.slm);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._471_res_0x7f0aca08);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.sgb);
        this.i = (RedDotView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._4p__res_0x7f0ac739);
        if (this.g && C0Q6W.LJIJI()) {
            UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._09q_res_0x7f0ab116), 0);
            View view2 = this.a;
            if (view2 instanceof ViewGroup) {
                ((ViewGroup) view2).setClipChildren(false);
                ((ViewGroup) this.a).setClipToPadding(false);
            }
        }
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.a, 0);
        UIUtils.setViewVisibility(this.c, 8);
        UIUtils.setViewVisibility(this.d, 8);
        if (this.g) {
            HashMap map = new HashMap();
            map.put("action_type", "show");
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor", map, IRoom.class);
        }
        LIZ();
    }
}
