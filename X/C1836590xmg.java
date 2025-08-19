package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836590xmg extends C1435605ct {
    public static final /* synthetic */ int e = 0;
    public final TextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1836590xmg(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2c5_res_0x7f0ab886);
    }

    @Override // X.C1435605ct
    public final void h2(int i, OtherPublicGroup otherPublicGroup) {
        this.a = otherPublicGroup;
        this.b = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2c5_res_0x7f0ab886), new View.OnClickListener() { // from class: X.0FRw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC394450FRw.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC394450FRw viewOnClickListenerC394450FRw, View view) {
                String simpleName;
                viewOnClickListenerC394450FRw.getClass();
                if (!C1373505Ja.LIZIZ(view, 1200)) {
                    Intrinsics.checkNotNull(view);
                    C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/FansGroup/MasterState", "fans_group_base");
                    c16etLIZ.LIZJ.putExtra("enter_from", "others_fan_group_list");
                    c16etLIZ.LIZIZ();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC394450FRw.toString());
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
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.fan.vie.oth.OtherFakeFansGroupViewHolder$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_viewholder_other_OtherFakeFansGroupViewHolder$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        String str = C1848800y6N.LIZ;
        HashMap map = new HashMap();
        map.put("enter_from", "others_fan_group_list");
        C1866710yZG.LJFF("my_fan_group_list_show", map);
        this.d.setText(this.itemView.getContext().getString(R.string.__res_0x7f11406d));
    }
}
