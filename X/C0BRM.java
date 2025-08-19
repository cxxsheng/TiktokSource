package X;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.livewallpaper.model.LiveWallPaperBean;
import com.ss.android.ugc.aweme.livewallpaper.ui.LiveWallPaperPreviewActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0BRM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BRM extends RecyclerView.Adapter<C0BRN> implements View.OnClickListener {
    public static final int c = ScreenUtils.getScreenSize()[0] / 3;
    public static final int d = (int) (ScreenUtils.getScreenSize()[0] * 0.44f);
    public final List<LiveWallPaperBean> a = new ArrayList();
    public C0BRP b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLLIL(this, view);
        } else {
            OperateMonitor.onClick(view, C0BRM.class.getName());
            LLLLIL(this, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e23, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        return new C0BRN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        LiveWallPaperBean liveWallPaperBean;
        C0BRN c0brn = (C0BRN) viewHolder;
        if (i < ((ArrayList) this.a).size() && i >= 0 && (liveWallPaperBean = (LiveWallPaperBean) ((ArrayList) this.a).get(i)) != null) {
            RemoteImageView remoteImageView = c0brn.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(liveWallPaperBean.getThumbnailPath());
            FrescoHelper.LJIILIIL(remoteImageView, StringBuilderCache.release(sb), c, d);
            c0brn.itemView.setTag(liveWallPaperBean);
        }
    }

    public static void LLLLIL(C0BRM c0brm, View view) {
        String simpleName;
        C0BRP c0brp = c0brm.b;
        if (c0brp != null) {
            LiveWallPaperBean liveWallPaperBean = (LiveWallPaperBean) view.getTag();
            C0BRO c0bro = (C0BRO) c0brp;
            Intent intent = new Intent(c0bro.LIZ, (Class<?>) LiveWallPaperPreviewActivity.class);
            intent.putExtra("live_wall_paper", liveWallPaperBean);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c0bro.LIZ, intent);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0brm.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.ada.LiveWallPaperAdapter", "com_ss_android_ugc_aweme_livewallpaper_adapter_LiveWallPaperAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
