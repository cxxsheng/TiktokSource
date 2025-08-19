package X;

import Y.ACListenerS531S0100000_2;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;

/* renamed from: X.05ZK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05ZK implements View.OnLongClickListener {
    public final /* synthetic */ C13462058n a;

    public C05ZK(C13462058n c13462058n) {
        this.a = c13462058n;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, C05ZK.class.getName());
        return LIZ(this, view);
    }

    public static boolean LIZ(C05ZK c05zk, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(c05zk.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.ada.BaseDownloadItemViewHolder$bind$1", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_adapter_BaseDownloadItemViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        C13462058n c13462058n = c05zk.a;
        c13462058n.getClass();
        AlertDialog.Builder builder = new AlertDialog.Builder(c13462058n.itemView.getContext());
        builder.setItems(new String[]{"删除"}, new ACListenerS531S0100000_2(c13462058n, 20));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
