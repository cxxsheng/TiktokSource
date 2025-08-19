package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget;
import com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.17R3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17R3 extends LiveRecyclableWidget implements View.OnClickListener {
    public GoldCoinEntranceWidget a;
    public GoldCoinEntranceWidgetNew b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3fb8;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a = null;
        this.b = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, C17R3.class.getName());
            Ig(this, view);
        }
    }

    public final void Jg(boolean z) {
        GoldCoinEntranceWidget goldCoinEntranceWidget = this.a;
        if (goldCoinEntranceWidget != null) {
            if (z) {
                ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC = goldCoinEntranceWidget.c;
                if (viewOnTouchListenerC1131350fRC != null) {
                    C1638160scd.LJ(viewOnTouchListenerC1131350fRC);
                }
            } else {
                ViewOnTouchListenerC1131350fRC viewOnTouchListenerC1131350fRC2 = goldCoinEntranceWidget.c;
                if (viewOnTouchListenerC1131350fRC2 != null) {
                    C1638160scd.LIZLLL(viewOnTouchListenerC1131350fRC2);
                }
            }
        }
        GoldCoinEntranceWidgetNew goldCoinEntranceWidgetNew = this.b;
        if (goldCoinEntranceWidgetNew != null) {
            if (z) {
                ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ = goldCoinEntranceWidgetNew.c;
                if (viewOnTouchListenerC1147700frZ != null) {
                    C1638160scd.LJ(viewOnTouchListenerC1147700frZ);
                    return;
                }
                return;
            }
            ViewOnTouchListenerC1147700frZ viewOnTouchListenerC1147700frZ2 = goldCoinEntranceWidgetNew.c;
            if (viewOnTouchListenerC1147700frZ2 == null) {
                return;
            }
            C1638160scd.LIZLLL(viewOnTouchListenerC1147700frZ2);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        enableSubWidgetManager();
        if (C1641000shD.LIZIZ() || C1641000shD.LIZJ()) {
            if (C17R6.LIZ().LIZ()) {
                this.b = new GoldCoinEntranceWidgetNew();
                this.subWidgetManager.load(R.id.j4__res_0x7f0a44b7, this.b);
            } else {
                this.a = new GoldCoinEntranceWidget();
                this.subWidgetManager.load(R.id.j4__res_0x7f0a44b7, this.a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    @Override // com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onConfigurationChanged(android.content.res.Configuration r6) {
        /*
            r5 = this;
            X.17R9 r0 = X.C17R9.LIZ
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            r4 = 0
            if (r0 == 0) goto L54
            r3 = 2
            if (r6 == 0) goto L70
            int r0 = r6.orientation
            if (r0 != r3) goto L70
        L10:
            kotlin.Pair r1 = new kotlin.Pair
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.<init>(r0, r0)
            X.C17N0.LIZLLL(r1)
            kotlin.Pair r2 = new kotlin.Pair
            int r0 = X.C17R9.LIZLLL()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r1, r0)
            X.C17N0.LIZJ(r2)
            X.17R7 r0 = X.C17R6.LIZ()
            boolean r0 = r0.LIZ()
            r2 = 2131379383(0x7f0a44b7, float:1.8379025E38)
            if (r0 == 0) goto L58
            com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew r1 = r5.b
            if (r1 == 0) goto L46
            com.bytedance.ies.sdk.widgets.WidgetManager r0 = r5.subWidgetManager
            r0.unload(r1)
        L46:
            com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew r0 = new com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew
            r0.<init>()
            r5.b = r0
            com.bytedance.ies.sdk.widgets.WidgetManager r1 = r5.subWidgetManager
            com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidgetNew r0 = r5.b
            r1.load(r2, r0)
        L54:
            super.onConfigurationChanged(r6)
            return
        L58:
            com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget r1 = r5.a
            if (r1 == 0) goto L61
            com.bytedance.ies.sdk.widgets.WidgetManager r0 = r5.subWidgetManager
            r0.unload(r1)
        L61:
            com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget r0 = new com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget
            r0.<init>()
            r5.a = r0
            com.bytedance.ies.sdk.widgets.WidgetManager r1 = r5.subWidgetManager
            com.bytedance.android.goldboxentrance.container.GoldCoinEntranceWidget r0 = r5.a
            r1.load(r2, r0)
            goto L54
        L70:
            android.content.res.Resources r0 = X.C1621630sBy.LJIJI()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "hw-magic-windows"
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r2, r1, r4, r3, r0)
            if (r0 == 0) goto L54
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17R3.onConfigurationChanged(android.content.res.Configuration):void");
    }

    public static void Ig(C17R3 c17r3, View view) {
        String simpleName;
        c17r3.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c17r3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.LiveRightPanelWidget", "com_bytedance_android_goldboxentrance_container_LiveRightPanelWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
