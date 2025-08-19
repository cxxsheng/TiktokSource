package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229490hzU implements InterfaceC564930Lyy {
    public final C1379905Lm a;

    @Override // X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
    }

    @Override // X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
    }

    @Override // X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return LivePhotoEditExperiments.DEFAULT;
    }

    @Override // X.InterfaceC2287771EZw
    public final void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    @Override // X.InterfaceC2287771EZw
    public final View getView() {
        return this.a;
    }

    @Override // X.InterfaceC2287771EZw
    public final C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.05Lm, android.view.View, com.bytedance.ies.dmt.ui.widget.DmtStatusView] */
    public C1229490hzU(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r6 = new DmtStatusView(context) { // from class: X.05Lm
            @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
            public final void reset() {
                super.reset();
            }

            @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
            public final void showLoading() {
                super.showLoading();
            }

            @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.poc.PocketRefreshHeader$Companion$createStatusView$statusView$1", "com_ss_android_ugc_aweme_detail_pocket_PocketRefreshHeader$Companion$createStatusView$statusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, new RecyclerView.LayoutParams(-1, (int) UIUtils.dip2Px(context, 60.0f)));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setGravity(17);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewInflate2;
        textView2.setText(R.string.load_status_click_retry);
        textView2.setGravity(17);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setEmptyView(textView);
        builderCreateDefaultBuilder.setErrorView(textView2);
        r6.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: X.04g4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1200504g4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1200504g4 viewOnClickListenerC1200504g4, View view) {
                String simpleName;
                viewOnClickListenerC1200504g4.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1200504g4.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.poc.PocketRefreshHeader$Companion$createStatusView$1", "com_ss_android_ugc_aweme_detail_pocket_PocketRefreshHeader$Companion$createStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.a = r6;
    }

    @Override // X.InterfaceC2287841Ea3
    public final void LJIILLIIL(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChanged: old:");
        sb.append(oldState);
        sb.append(",new:");
        sb.append(newState);
        CrashlyticsWrapper.log(4, "PocketRefreshHeader", StringBuilderCache.release(sb));
        int i = C618740O8n.LIZ[newState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        showLoading();
    }
}
