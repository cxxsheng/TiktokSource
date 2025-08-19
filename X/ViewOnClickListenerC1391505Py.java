package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1391505Py extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final C1391605Pz a;
    public final DmtTextView b;
    public final View c;
    public final ImageView d;
    public C1434605cj e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1391505Py.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1391505Py(View view, C1391605Pz adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.line);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dh3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public static void h2(ViewOnClickListenerC1391505Py viewOnClickListenerC1391505Py, View view) {
        String simpleName;
        C1434605cj c1434605cj = viewOnClickListenerC1391505Py.e;
        if (c1434605cj != null) {
            if (Intrinsics.areEqual(c1434605cj.LIZIZ, ProfileManager.VERSION)) {
                Iterator<C1434605cj> it = viewOnClickListenerC1391505Py.a.a.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZIZ, ProfileManager.VERSION)) {
                        i++;
                    }
                }
                if (i > 1) {
                    c1434605cj.LIZIZ = "0";
                    viewOnClickListenerC1391505Py.a.notifyDataSetChanged();
                } else {
                    C1745020vOz.LJII(viewOnClickListenerC1391505Py.itemView.getContext(), R.string.__res_0x7f114602, 0, 12);
                }
            } else if (Intrinsics.areEqual(c1434605cj.LIZIZ, "0")) {
                c1434605cj.LIZIZ = ProfileManager.VERSION;
                viewOnClickListenerC1391505Py.a.notifyDataSetChanged();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1391505Py.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.GroupMsgPartRemindNewStyleSecondPageDialog$PartMsgReminderSettingViewHolderNewStyle", "com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgPartRemindNewStyleSecondPageDialog$PartMsgReminderSettingViewHolderNewStyle_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
