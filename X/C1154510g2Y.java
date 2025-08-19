package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BaseViewService;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.taskpage.bullet.TaskPageLoadView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154510g2Y extends BaseViewService {
    public final /* synthetic */ C1154470g2U a;
    public final /* synthetic */ C1154170g20 b;

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getErrorViewLayoutParams(String str) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final FrameLayout.LayoutParams getLoadingViewLayoutParams(String str) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.gravity = 17;
        return layoutParams;
    }

    public C1154510g2Y(C1154170g20 c1154170g20, C1154470g2U c1154470g2U) {
        this.b = c1154170g20;
        this.a = c1154470g2U;
    }

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final IErrorView createErrorView(Context context, String str) {
        return new IErrorView() { // from class: X.0g2X
            public C2258408mJ a;

            @Override // com.bytedance.ies.bullet.service.base.IErrorView
            public final void hide() {
                C2258408mJ c2258408mJ = this.a;
                if (c2258408mJ != null) {
                    c2258408mJ.setVisibility(4);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.IErrorView
            public final void show() {
                C2258408mJ c2258408mJ = this.a;
                if (c2258408mJ != null) {
                    c2258408mJ.setVisibility(0);
                }
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [X.08mJ] */
            @Override // com.bytedance.ies.bullet.service.base.IErrorView
            public final View getView(Function0<Unit> function0, Function0<Unit> function02) {
                if (this.a == null) {
                    this.a = new DmtStatusView(this.b.b.getContext(), new C1154490g2W(this.b.a)) { // from class: X.08mJ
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.bul.TaskPageErrorView", "com_ss_android_ugc_aweme_goldbooster_taskpage_bullet_TaskPageErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0);
                            Intrinsics.checkNotNullParameter(context, "context");
                            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                            builder.LIZLLL(R.drawable.__res_0x7f0840ac);
                            builder.title(R.string.__res_0x7f1136cb);
                            builder.desc(R.string.__res_0x7f11365c);
                            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f1136ff, new ACListenerS40S0100000_2(c1154490g2W, 4649));
                            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                            DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
                            dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                            dmtDefaultView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0606e2));
                            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
                            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
                            setBuilder(builderCreateDefaultBuilder);
                            setStatus(2);
                            showError();
                        }
                    };
                }
                return this.a;
            }
        };
    }

    @Override // com.bytedance.ies.bullet.service.base.BaseViewService, com.bytedance.ies.bullet.service.base.IViewService
    public final ILoadingView createLoadingView(Context context, String str) {
        return new ILoadingView() { // from class: X.0g2Z
            public TaskPageLoadView a;

            @Override // com.bytedance.ies.bullet.service.base.ILoadingView
            public final void hide() {
                TaskPageLoadView taskPageLoadView = this.a;
                if (taskPageLoadView != null) {
                    taskPageLoadView.setVisibility(4);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.ILoadingView
            public final void show() {
                TaskPageLoadView taskPageLoadView = this.a;
                if (taskPageLoadView != null) {
                    taskPageLoadView.setVisibility(0);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.ILoadingView
            public final View getView() {
                if (this.a == null) {
                    this.a = new TaskPageLoadView(this.b.b.getContext(), LivePhotoEditExperiments.DEFAULT);
                }
                return this.a;
            }
        };
    }
}
