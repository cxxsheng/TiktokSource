package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import t.TimonTransmit;

/* renamed from: X.0JAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC491830JAk {
    public final BdpAppContext LIZ;
    public final C491900JAr LIZIZ;
    public final InterfaceC491970JAy LIZLLL;
    public View LJ;
    public final C0JB1 LJFF = new Runnable() { // from class: X.0JB1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZIZ(false);
        }
    };
    public long LJI = -1;
    public final C491820JAj LIZJ = new C491820JAj();

    public abstract int LIZLLL();

    public abstract int LJI();

    public abstract int LJII();

    public abstract int LJIIIIZZ();

    public abstract boolean LJIIIZ();

    public void LJIIJ() {
    }

    public final String LJ() {
        C491820JAj c491820JAj = this.LIZJ;
        if (!c491820JAj.LIZIZ) {
            return c491820JAj.LIZ;
        }
        if (TextUtils.isEmpty(this.LIZIZ.LIZIZ)) {
            return this.LIZJ.LIZ;
        }
        return this.LIZIZ.LIZIZ;
    }

    public final int LJFF() throws NumberFormatException {
        int i = 0;
        try {
            i = Integer.parseInt(C483820IrR.LIZLLL(LIZJ("showCount"), String.valueOf(0)));
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.pro45", "gint3", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public C491740JAb LIZ() throws NumberFormatException {
        int i;
        long j;
        IAppInfo appInfo = this.LIZ.getAppInfo();
        if (appInfo != null && (appInfo.getVersionType() == SchemaInfo.VersionType.current || appInfo.getVersionType() == SchemaInfo.VersionType.audit)) {
            int iLJFF = LJFF();
            if (LJIIIZ()) {
                i = 2;
            } else {
                i = 5;
            }
            if (iLJFF >= i) {
                return C491740JAb.LIZ("reach the maximum show count limit");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = 0;
            try {
                j2 = Long.parseLong(C483820IrR.LIZLLL(LIZJ("lastShowTime"), String.valueOf(0L)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.dat1.pro45", "glon", "java/lang/Exception", ProfileManager.VERSION);
            }
            long j3 = jCurrentTimeMillis - j2;
            if (LJIIIZ()) {
                j = this.LIZJ.LIZLLL;
            } else {
                j = this.LIZJ.LJ;
            }
            if (j3 <= j) {
                return C491740JAb.LIZ("unreach the minimum show time interval limit");
            }
        }
        return new C491740JAb(true, "");
    }

    public void LJIIJJI() throws Throwable {
        long j;
        String str;
        View view;
        Activity activity = this.LIZLLL.getActivity();
        if (activity == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.nn__res_0x7f0a5bba);
        if (viewGroup == null && (viewGroup = (ViewGroup) activity.findViewById(R.id.q7u)) == null && this.LIZ.getAppInfo().getType() == 7) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        }
        int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), LIZLLL(), viewGroup, false);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qx3)).setText(FavoriteUtils.endEllipsize(LJ(), 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.cya), new ACListenerS40S0100000_2(this, 1219));
        View view2 = this.LJ;
        C0JB1 c0jb1 = this.LJFF;
        if (LJIIIZ()) {
            j = 6000;
        } else {
            j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        TimonTransmit.android_view_View_postDelayed(view2, c0jb1, j);
        LJIIJ();
        int iLJI = LJI();
        int iLJII = LJII();
        int iLJIIIIZZ = LJIIIIZZ();
        if (viewGroup != null && (view = this.LJ) != null) {
            if (iLJII < 0) {
                iLJII = 0;
            }
            if (iLJIIIIZZ >= 0) {
                i = iLJIIIIZZ;
            }
            viewGroup.addView(view);
            ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (iLJI == 0) {
                    iLJI = 51;
                }
                layoutParams2.gravity = iLJI;
                if ((iLJI & 3) == 3) {
                    layoutParams2.leftMargin = iLJII;
                }
                if ((iLJI & 5) == 5) {
                    layoutParams2.rightMargin = iLJII;
                }
                if ((iLJI & 48) == 48) {
                    layoutParams2.topMargin = i;
                }
                if ((iLJI & 80) == 80) {
                    layoutParams2.bottomMargin = i;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams);
        }
        int iLJFF = LJFF() + 1;
        String strLIZJ = LIZJ("showCount");
        String strValueOf = String.valueOf(iLJFF);
        BdpTask.TaskType taskType = BdpTask.TaskType.IO;
        BdpPool.execute(taskType, new RunnableC473620Iaz(strLIZJ, strValueOf));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = jCurrentTimeMillis;
        BdpPool.execute(taskType, new RunnableC473620Iaz(LIZJ("lastShowTime"), String.valueOf(jCurrentTimeMillis)));
        BdpAppContext bdpAppContext = this.LIZ;
        boolean zLJIIIZ = LJIIIZ();
        String strLJ = LJ();
        C473260IaP c473260IaP = new C473260IaP("mp_collect_guide_show", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("button_location", "inside");
        if (zLJIIIZ) {
            str = "bubble";
        } else {
            str = "float";
        }
        c473260IaP.LIZ.kv("type", str);
        c473260IaP.LIZ.kv(MiPushMessage.KEY_TITLE, strLJ);
        c473260IaP.LIZ();
    }

    public final String LIZJ(String str) {
        String str2;
        boolean zLJIIIZ = LJIIIZ();
        String appId = this.LIZ.getAppInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        if (zLJIIIZ) {
            str2 = "tip";
        } else {
            str2 = "bar";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r10) {
        /*
            r9 = this;
            android.view.View r0 = r9.LJ
            if (r0 != 0) goto L5
            return
        L5:
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L62
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.view.View r0 = r9.LJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
            X.0JAy r0 = r9.LIZLLL
            r0.onDismiss()
            com.bytedance.bdp.appbase.context.BdpAppContext r7 = r9.LIZ
            boolean r8 = r9.LJIIIZ()
            long r1 = r9.LJI
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L70
            r2 = 0
        L29:
            r5 = r2
        L2a:
            java.lang.String r4 = r9.LJ()
            X.0IaP r3 = new X.0IaP
            java.lang.String r1 = "mp_collect_guide_close"
            r0 = 0
            r3.<init>(r1, r7, r0, r0)
            if (r10 == 0) goto L6d
            java.lang.String r2 = "user"
        L3b:
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r3.LIZ
            java.lang.String r0 = "closed_by"
            r1.kv(r0, r2)
            if (r8 == 0) goto L6a
            java.lang.String r2 = "bubble"
        L46:
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r3.LIZ
            java.lang.String r0 = "closed_at"
            r1.kv(r0, r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r3.LIZ
            java.lang.String r0 = "duration"
            r1.kv(r0, r2)
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r3.LIZ
            java.lang.String r0 = "title"
            r1.kv(r0, r4)
            r3.LIZ()
        L62:
            android.view.View r1 = r9.LJ
            X.0JB1 r0 = r9.LJFF
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
            return
        L6a:
            java.lang.String r2 = "float"
            goto L46
        L6d:
            java.lang.String r2 = "system"
            goto L3b
        L70:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r9.LJI
            long r2 = r2 - r0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 >= 0) goto L29
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC491830JAk.LIZIZ(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0JB1] */
    public AbstractC491830JAk(BdpAppContext bdpAppContext, C491900JAr c491900JAr, InterfaceC491970JAy interfaceC491970JAy) {
        this.LIZ = bdpAppContext;
        this.LIZIZ = c491900JAr;
        this.LIZLLL = interfaceC491970JAy;
    }
}
