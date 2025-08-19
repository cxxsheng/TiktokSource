package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LivePluginGuideProgressView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0ODU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODU extends FrameLayout implements InterfaceC920560ZxD {
    public final VHPreviewContext a;
    public final ViewGroup b;
    public final LivePluginGuideProgressView c;
    public final TextView d;
    public final TextView e;
    public final TransmitHandler f;

    @Override // X.InterfaceC920560ZxD
    public final void LIZ() {
    }

    @Override // X.InterfaceC920560ZxD
    public final void LIZJ() {
    }

    @Override // X.InterfaceC920560ZxD
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC920560ZxD
    public final void reset() {
    }

    @Override // X.InterfaceC920560ZxD
    public void setAdViewTag(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC920560ZxD
    public void setGuideIconUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC920560ZxD
    public void setGuideText(String str) {
    }

    @Override // X.InterfaceC920560ZxD
    public void setRollingTips(List<String> list) {
    }

    public final ViewGroup getAllGuideContainer() {
        return this.b;
    }

    public final Handler getMainHandler() {
        return this.f;
    }

    public final VHPreviewContext getPreviewContext() {
        return this.a;
    }

    @Override // X.InterfaceC920560ZxD
    public final void unbind() throws Resources.NotFoundException {
        String string;
        TextView textView = this.e;
        Resources resources = getContext().getResources();
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f1152d6);
        } else {
            string = null;
        }
        textView.setText(string);
    }

    @Override // X.InterfaceC920560ZxD
    public final void LIZIZ(String str) {
        this.e.setText(str);
    }

    @Override // X.InterfaceC920560ZxD
    public final View LJFF(boolean z) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return this.d;
        }
        return viewGroup;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LivePluginEnterView", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LivePluginEnterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i) {
        this.d.setText(getContext().getResources().getString(R.string.__res_0x7f1152da, Integer.valueOf(i)));
        LivePluginGuideProgressView livePluginGuideProgressView = this.c;
        livePluginGuideProgressView.getClass();
        livePluginGuideProgressView.g = RangesKt___RangesKt.coerceIn(i / 100.0f, 0.0f, 1.0f);
        livePluginGuideProgressView.invalidate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadProgressUpdate  ");
        sb.append(i);
        sb.append("  ");
        sb.append(i);
        C1EWD.LIZJ(3, "DetailPreviewLive_", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    @Override // X.InterfaceC920560ZxD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C922050Zzc r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.feed.widget.enterguidearea.view.LivePluginGuideProgressView r3 = r8.c
            java.lang.String r0 = "#33FFFFFF"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r5 = 1
            float r0 = (float) r5
            float r0 = X.C915890Zpg.LIZ(r0)
            java.lang.Float r6 = java.lang.Float.valueOf(r0)
            r3.getClass()
            r7 = 0
            r4 = 0
            if (r2 == 0) goto Lab
            int r1 = r2.intValue()
            int r0 = r3.c
            if (r1 == r0) goto Lab
            int r0 = r2.intValue()
            r3.c = r0
            r2 = 1
        L2c:
            if (r6 == 0) goto La8
            float r1 = r6.floatValue()
            float r0 = r3.b
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto La8
            float r0 = r6.floatValue()
            r3.b = r0
        L3e:
            int r0 = r3.getWidth()
            float r1 = (float) r0
            int r0 = r3.getHeight()
            float r0 = (float) r0
            r3.LIZ(r1, r0)
            r3.invalidate()
        L4e:
            android.widget.TextView r1 = r8.d
            java.lang.String r6 = "#80000000"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r6)
            r3 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r1.setShadowLayer(r3, r2, r3, r0)
            android.widget.TextView r1 = r8.e
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r6)
            r1.setShadowLayer(r3, r2, r3, r0)
            android.widget.TextView r2 = r8.e
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r1 = r0.getResources()
            if (r1 == 0) goto L78
            r0 = 2131841750(0x7f1152d6, float:1.9316817E38)
            java.lang.String r7 = r1.getString(r0)
        L78:
            r2.setText(r7)
            android.widget.TextView r1 = r8.d
            X.04gc r0 = new android.view.View.OnClickListener() { // from class: X.04gc
                static {
                    /*
                        X.04gc r0 = new X.04gc
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.04gc) X.04gc.a X.04gc
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1203904gc.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1203904gc.<init>():void");
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.route_monitor.impl.ViewEventTracker.onViewClick(r2)
                        android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        boolean r0 = com.ss.android.ugc.aweme.preinstall.PreinstallUtils.LIZIZ(r0)
                        if (r0 == 0) goto L11
                        LIZ(r1, r2)
                        return
                    L11:
                        java.lang.Class<X.04gc> r0 = X.ViewOnClickListenerC1203904gc.class
                        java.lang.String r0 = r0.getName()
                        com.ss.android.ugc.aweme.juggle.log.OperateMonitor.onClick(r2, r0)
                        LIZ(r1, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1203904gc.onClick(android.view.View):void");
                }

                public static void LIZ(X.ViewOnClickListenerC1203904gc r4, android.view.View r5) {
                    /*
                        r4.getClass()
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L52
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L52
                        if (r0 == 0) goto L5e
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L52
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L52
                        if (r0 == 0) goto L5e
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L52
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52
                        r2.<init>()     // Catch: java.lang.Exception -> L52
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L52
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L52
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> L52
                        if (r5 == 0) goto L35
                        goto L37
                    L35:
                        r0 = 0
                        goto L3f
                    L37:
                        java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L52
                        java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L52
                    L3f:
                        r2.append(r0)     // Catch: java.lang.Exception -> L52
                        r2.append(r1)     // Catch: java.lang.Exception -> L52
                        r2.append(r3)     // Catch: java.lang.Exception -> L52
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L52
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L52
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> L52
                        return
                    L52:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.f.w.ent17.v.LivePluginEnterView$onBind$1"
                        java.lang.String r2 = "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LivePluginEnterView$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    L5e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1203904gc.LIZ(X.04gc, android.view.View):void");
                }
            }
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            android.widget.TextView r0 = r8.d
            r0.setClickable(r4)
            android.widget.TextView r3 = r8.d
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r5]
            X.0ZsU r0 = X.C917630ZsU.LIZ
            int r0 = X.C917630ZsU.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r4] = r0
            r0 = 2131841754(0x7f1152da, float:1.9316825E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r3.setText(r0)
            return
        La8:
            if (r2 == 0) goto L4e
            goto L3e
        Lab:
            r2 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ODU.LJI(X.0Zzc):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ODU(Context context, ViewGroup viewGroup, VHPreviewContext previewContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.a = previewContext;
        this.b = viewGroup;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d223c, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.byv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LivePluginGuideProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_t_res_0x7f0a130c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePluginEnterView_<init>_mainHandler");
        this.f = transmitHandler;
    }
}
