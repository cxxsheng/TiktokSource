package X;

import Y.ACListenerS84S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.rebranding.NiceWidthTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameManager;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;

/* renamed from: X.1CmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class ViewOnClickListenerC2244471CmI extends RecyclerView.ViewHolder implements View.OnClickListener {
    public AvatarImageView a;
    public TextView b;
    public TextView c;
    public NiceWidthTextView d;
    public final Context e;
    public final int f;
    public IMUser g;
    public String h;
    public String i;
    public final SharePackage j;
    public boolean k;
    public final Map<String, Boolean> l;

    public final void h2() {
        Context context;
        Boolean bool = this.l.get(this.h);
        int i = R.string.__res_0x7f117ff1;
        if (bool != null) {
            this.d.setSelected(bool.booleanValue());
            NiceWidthTextView niceWidthTextView = this.d;
            if (bool.booleanValue()) {
                context = this.e;
                i = R.string.__res_0x7f1105cf;
            } else {
                context = this.e;
            }
            niceWidthTextView.setText(context.getString(i));
            return;
        }
        this.d.setSelected(false);
        this.d.setText(this.e.getString(R.string.__res_0x7f117ff1));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            i2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2244471CmI.class.getName());
            i2(this, view);
        }
    }

    public static void i2(final ViewOnClickListenerC2244471CmI viewOnClickListenerC2244471CmI, View view) {
        String str;
        viewOnClickListenerC2244471CmI.getClass();
        if (view.getId() == R.id.ch_) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str2 = "recommend";
            if (viewOnClickListenerC2244471CmI.k) {
                str = "recommend";
            } else {
                str = "friends";
            }
            eventMapBuilderNewBuilder.appendParam("share_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mp_share_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_share_viewHolder_GameShareViewHolder__onClick$___twin___", "(Landroid/view/View;)V", "0");
            if (viewOnClickListenerC2244471CmI.j != null && (viewOnClickListenerC2244471CmI.e instanceof Activity) && !viewOnClickListenerC2244471CmI.d.isSelected()) {
                Activity activity = (Activity) viewOnClickListenerC2244471CmI.e;
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                if (!viewOnClickListenerC2244471CmI.k) {
                    str2 = "friends";
                }
                eventMapBuilderNewBuilder2.appendParam("share_type", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_mp_dialog", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "updateFollowStatus", "()V", "0");
                try {
                    ImService_extension.showShareDialog(IMProxy.get(), activity, viewOnClickListenerC2244471CmI.j, viewOnClickListenerC2244471CmI.g, new Callback() { // from class: X.1CmJ
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            ViewOnClickListenerC2244471CmI viewOnClickListenerC2244471CmI2 = this.LIZ;
                            Boolean bool = (Boolean) obj;
                            viewOnClickListenerC2244471CmI2.getClass();
                            String str3 = "recommend";
                            if (bool.booleanValue()) {
                                DmtToast.makeNeutralToast(viewOnClickListenerC2244471CmI2.e, R.string.__res_0x7f113456, 1).show();
                                viewOnClickListenerC2244471CmI2.d.setSelected(true);
                                viewOnClickListenerC2244471CmI2.l.put(viewOnClickListenerC2244471CmI2.h, Boolean.TRUE);
                                viewOnClickListenerC2244471CmI2.d.setText(viewOnClickListenerC2244471CmI2.e.getString(R.string.__res_0x7f1105cf));
                                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder3.appendParam("final_status", "send");
                                if (!viewOnClickListenerC2244471CmI2.k) {
                                    str3 = "friends";
                                }
                                eventMapBuilderNewBuilder3.appendParam("share_type", str3);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mp_dialog", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "lambda$updateFollowStatus$2", "(Ljava/lang/Boolean;)V", "0");
                            } else {
                                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder4.appendParam("final_status", "cancel");
                                if (!viewOnClickListenerC2244471CmI2.k) {
                                    str3 = "friends";
                                }
                                eventMapBuilderNewBuilder4.appendParam("share_type", str3);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mp_dialog", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.viewHolder.GameShareViewHolder", "lambda$updateFollowStatus$2", "(Ljava/lang/Boolean;)V", "0");
                            }
                            bool.booleanValue();
                            EventBusWrapper.post(new Object() { // from class: X.1CmL
                            });
                        }
                    }, new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId()));
                } catch (OfgException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.sha.vie6.gam41", "ufolsta", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                    BdpLogger.e("GameShareViewHolder", "showShareDialog error appId:" + MiniGameAppInfoUtil.getInstance().getAppId());
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2244471CmI.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.dep1.sha.vie6.gam41", "com_ss_android_ugc_aweme_minigame_impl_merge_dependImpl_share_viewHolder_GameShareViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC2244471CmI(View view, int i, SharePackage sharePackage) {
        super(view);
        this.e = view.getContext();
        this.f = i;
        this.j = sharePackage;
        this.l = MiniGameManager.inst().getShareMaps();
        this.a = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f0w);
        NiceWidthTextView niceWidthTextView = (NiceWidthTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ch_);
        this.d = niceWidthTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(niceWidthTextView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS84S0100000_48(this, 38));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS84S0100000_48(this, 39));
    }
}
