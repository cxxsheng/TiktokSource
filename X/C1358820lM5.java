package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358820lM5 extends RecyclerView.ViewHolder {
    public final FragmentActivity a;
    public final VideoItemParams b;
    public final C1358790lM2 c;
    public ViewPropertyAnimator d;
    public Pair<? extends Aweme, Integer> e;
    public final View f;
    public final TextView g;
    public final TextView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1358820lM5(View itemView, FragmentActivity context, VideoItemParams videoItemParams, Set<Integer> splitSet, final String titleText) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(splitSet, "splitSet");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.a = context;
        this.b = videoItemParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yuz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yu1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C1358790lM2 c1358790lM2 = (C1358790lM2) ViewModelProviders.of(context).get(C1358790lM2.class);
        this.c = c1358790lM2;
        c1358790lM2.a = splitSet;
        c1358790lM2.e.observe(context, new Observer() { // from class: X.0lM4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Aweme first;
                Pair<? extends Aweme, Integer> pair = this.a.e;
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                if (Intrinsics.areEqual(first, obj)) {
                    ViewPropertyAnimator viewPropertyAnimator = this.a.d;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    this.a.f.setVisibility(0);
                    this.a.f.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a.f, new View.OnClickListener() { // from class: X.04i9
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1213404i9.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1213404i9 viewOnClickListenerC1213404i9, View view) {
                            String simpleName;
                            viewOnClickListenerC1213404i9.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1213404i9.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.hot.f.PoiTalentMaskViewHolder$1$1", "com_ss_android_ugc_aweme_discover_hotspot_feed_PoiTalentMaskViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    C1358820lM5 c1358820lM5 = this.a;
                    c1358820lM5.g.setText(c1358820lM5.a.getText(R.string.__res_0x7f111bc8));
                    this.a.h.setText(titleText);
                }
            }
        });
    }
}
