package X;

import X.C0XNL;
import X.C550030Law;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.SeriesStructV2;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Law, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C550030Law extends JediSimpleViewHolder<SeriesStructV2> {
    public final MediaMixListViewModel a;
    public final String b;
    public final TextView c;
    public final ImageView d;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(SeriesStructV2 seriesStructV2) {
        UrlModel urlModel;
        final SeriesStructV2 item = seriesStructV2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (TiktokSkinHelper.isNightMode()) {
            urlModel = item.darkIconUrl;
        } else {
            urlModel = item.lightIconUrl;
        }
        Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f085061);
        String seriesName = item.seriesName;
        Intrinsics.checkNotNullExpressionValue(seriesName, "seriesName");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaPlayletViewHolder$onBind$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, MediaPlayletViewHolder$onBind$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(MediaPlayletViewHolder$onBind$1 mediaPlayletViewHolder$onBind$1, View view) {
                String simpleName;
                C550030Law c550030Law = this;
                c550030Law.withState(c550030Law.a, new ALambdaS486S0200000_13(item, c550030Law, 120));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(mediaPlayletViewHolder$onBind$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.mixlist.MediaPlayletViewHolder$onBind$1", "com_ss_android_ugc_aweme_profile_tab_adapter_mixlist_MediaPlayletViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.d.setImageDrawable(drawable);
        if (urlModel != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(urlModel);
            lightenImageRequestBuilderLoad.intoImageView(this.d);
            lightenImageRequestBuilderLoad.display();
        }
        this.c.setText(seriesName);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, onClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C550030Law(ViewGroup parent, MediaMixListViewModel mMediaMixListViewModel, String str, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mMediaMixListViewModel, "mMediaMixListViewModel");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = mMediaMixListViewModel;
        this.b = str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.p0o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
