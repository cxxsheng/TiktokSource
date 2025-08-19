package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Map;

/* renamed from: X.06uK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1798506uK implements C078W {
    public View a;
    public View b;
    public boolean c;
    public View d;
    public final /* synthetic */ C1439560nSJ e;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public C1798506uK(C1439560nSJ c1439560nSJ) {
        this.e = c1439560nSJ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1798506uK.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r11) {
        /*
            r10 = this;
            android.view.View r0 = r10.a
            if (r0 == 0) goto L90
            X.0nSJ r0 = r10.e
            r0.getClass()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.KEY_LIVE_CAMERA_MIRROR
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
            X.0nSJ r0 = r10.e
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r0.dataCenter
            r0.getClass()
            r9 = 0
            r8 = 1
            if (r3 == 0) goto L81
            java.lang.String r1 = "data_is_anchor"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r3.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            java.lang.String r0 = "data_live_mode"
            java.lang.Object r0 = r3.get(r0, r1)
            if (r2 == 0) goto L81
            if (r0 != r1) goto L81
            android.view.View r1 = r10.b
            if (r4 == 0) goto L7d
            r0 = 2131258199(0x7f086b57, float:1.8133235E38)
        L41:
            r1.setBackgroundResource(r0)
        L44:
            if (r11 == 0) goto L90
            r7 = 2
            android.view.View[] r6 = new android.view.View[r7]
            android.view.View r0 = r10.b
            r6[r9] = r0
            android.view.View r0 = r10.d
            r6[r8] = r0
            r5 = 0
        L52:
            r4 = r6[r5]
            float[] r3 = new float[r7]
            boolean r2 = r10.c
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L7a
            r0 = 1056964608(0x3f000000, float:0.5)
        L5e:
            r3[r9] = r0
            if (r2 != 0) goto L65
            r1 = 1053609165(0x3ecccccd, float:0.4)
        L65:
            r3[r8] = r1
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r4, r0, r3)
            r0 = 100
            r2.setDuration(r0)
            r2.start()
            int r5 = r5 + 1
            if (r5 >= r7) goto L90
            goto L52
        L7a:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L5e
        L7d:
            r0 = 2131258200(0x7f086b58, float:1.8133237E38)
            goto L41
        L81:
            android.view.View r1 = r10.b
            if (r4 == 0) goto L8c
            r0 = 2131259769(0x7f087179, float:1.813642E38)
        L88:
            r1.setBackgroundResource(r0)
            goto L44
        L8c:
            r0 = 2131259770(0x7f08717a, float:1.8136421E38)
            goto L88
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1798506uK.LIZIZ(boolean):void");
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        this.a = null;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean z;
        this.a = view;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ob2);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        if (((Integer) C289870BHq.LIZIZ(pluginProperty)).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (!z) {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.KEY_LIVE_CAMERA_MIRROR;
            Boolean bool = Boolean.FALSE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool);
            LIZIZ(true);
        } else {
            LIZIZ(false);
        }
        this.e.getClass();
    }

    public static void LIZ(C1798506uK c1798506uK, View view) throws Resources.NotFoundException {
        String string;
        String simpleName = null;
        if (c1798506uK.c) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_MIRROR;
            boolean z = !pluginProperty.LIZ().booleanValue();
            C289910BHu.LJ(pluginProperty, Boolean.valueOf(z));
            AbstractC659440Pn1 abstractC659440Pn1 = c1798506uK.e.j;
            if (abstractC659440Pn1 != null) {
                abstractC659440Pn1.LIZIZ();
            }
            Context context = c1798506uK.e.context;
            if (z) {
                string = context.getResources().getString(R.string.__res_0x7f11a464);
            } else {
                string = context.getResources().getString(R.string.__res_0x7f11a465);
            }
            C1478810oTc.LIZIZ(context, string);
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Map<String, String> mapLIZ = C1162804Zz.LIZ(c1798506uK.e.dataCenter, null);
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live_take";
            c274780Aj3.LJFF = "click";
            c274780Aj3.LIZIZ = "live_take_detail";
            iLiveLoggerLIZLLL.sendLog("pm_live_mirror_click", mapLIZ, c274780Aj3, new RemoveStagingFlagLog());
            c1798506uK.LIZIZ(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1798506uK.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.VideoWidget2$ToolbarReverseMirrorBehavior", "com_bytedance_android_live_broadcast_widget_VideoWidget2$ToolbarReverseMirrorBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
