package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395780FWz extends C0FX0 {
    public final String d;
    public final /* synthetic */ C390620FDd e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395780FWz(C390620FDd c390620FDd, View itemView, String conversationId) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.e = c390620FDd;
        this.d = conversationId;
    }

    @Override // X.C0FX0
    public final void h2(IMMember iMMember, final boolean z, boolean z2) {
        if (z2) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.a);
        c555440Ljf.LIZ("cause_SilentMemberViewHolder");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJ = R.drawable.im_ic_input_multi_panel_opt;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        this.b.setText(this.itemView.getResources().getString(R.string.__res_0x7f114071));
        if (z) {
            this.itemView.setAlpha(0.5f);
            new C0MXZ();
            C0MXZ.LJIIJJI(this.itemView);
        } else {
            new C0MXZ().LJIIJ(this.itemView);
            this.itemView.setAlpha(1.0f);
        }
        View view = this.itemView;
        final C390620FDd c390620FDd = this.e;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.0Etw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC383450Etw.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC383450Etw viewOnClickListenerC383450Etw, View view2) {
                String simpleName;
                if (z) {
                    DuxToast.showText(this.itemView.getContext(), "已达到添加上限");
                } else {
                    C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
                    String str = this.d;
                    C390620FDd c390620FDd2 = c390620FDd;
                    String str2 = c390620FDd2.g;
                    Integer numValueOf = Integer.valueOf(c390620FDd2.d);
                    C390620FDd c390620FDd3 = c390620FDd;
                    c1839270xr0.LJJII(str, str2, numValueOf, c390620FDd3.e, c390620FDd3.f, 0);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC383450Etw.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.ManagerMemberAdapter$AddMemberViewHolder$bind$1", "com_ss_android_ugc_aweme_im_sdk_detail_ManagerMemberAdapter$AddMemberViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
