package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiResult;
import com.tt.miniapp.database.ProcessSpData;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.favorite.FavoriteGuideModel;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import t.TimonTransmit;

/* renamed from: X.0JAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC491790JAg {
    public final BdpAppContext LIZ;
    public final FavoriteGuideModel LIZIZ;
    public final InterfaceC491960JAx LIZLLL;
    public View LJ;
    public final RunnableC491980JAz LJFF = new Runnable() { // from class: X.0JAz
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZIZ(false);
        }
    };
    public long LJI = -1;
    public final C491810JAi LIZJ = new C491810JAi();

    public abstract FavoriteService.Type LIZLLL();

    public abstract int LJ();

    public abstract int LJI();

    public abstract int LJII();

    public abstract int LJIIIIZZ();

    public abstract boolean LJIIIZ();

    public final String LJFF() {
        C491810JAi c491810JAi = this.LIZJ;
        if (!c491810JAi.LIZIZ) {
            return c491810JAi.LIZ;
        }
        if (TextUtils.isEmpty(this.LIZIZ.content)) {
            return this.LIZJ.LIZ;
        }
        return this.LIZIZ.content;
    }

    public void LJIIJ() {
        ((FavoriteService) this.LIZ.getService(FavoriteService.class)).setCurrentType(LIZLLL());
        MenuDialog menuDialog = ((MenuService) this.LIZ.getService(MenuService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.setOpenSource(LIZLLL());
        }
    }

    public ApiResult LIZ() {
        int i;
        long j;
        IAppInfo appInfo = this.LIZ.getAppInfo();
        if (appInfo != null && (appInfo.getVersionType() == SchemaInfo.VersionType.current || appInfo.getVersionType() == SchemaInfo.VersionType.audit)) {
            int i2 = ProcessSpData.getInt("MiniAppSpData", LIZJ("showCount"), 0);
            if (LJIIIZ()) {
                i = 2;
            } else {
                i = 5;
            }
            if (i2 >= i) {
                return ApiResult.fail("reach the maximum show count limit");
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ProcessSpData.getLong("MiniAppSpData", LIZJ("lastShowTime"), 0L);
            if (LJIIIZ()) {
                j = this.LIZJ.LIZLLL;
            } else {
                j = this.LIZJ.LJ;
            }
            if (jCurrentTimeMillis <= j) {
                return ApiResult.fail("unreach the minimum show time interval limit");
            }
        }
        return ApiResult.success();
    }

    public void LJIIJJI() throws Throwable {
        long j;
        View view;
        Activity activity = this.LIZLLL.getActivity();
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.nn__res_0x7f0a5bba);
        if (viewGroup == null && this.LIZ.getAppInfo().getType() == 7) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), LJ(), viewGroup, false);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.text_view)).setText(FavoriteUtils.endEllipsize(LJFF(), 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.cya), new ACListenerS40S0100000_2(this, 1032));
        View view2 = this.LJ;
        RunnableC491980JAz runnableC491980JAz = this.LJFF;
        if (LJIIIZ()) {
            j = 6000;
        } else {
            j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        TimonTransmit.android_view_View_postDelayed(view2, runnableC491980JAz, j);
        LJIIJ();
        int iLJI = LJI();
        int iLJII = LJII();
        int iLJIIIIZZ = LJIIIIZZ();
        if (viewGroup != null && (view = this.LJ) != null) {
            if (iLJII < 0) {
                iLJII = 0;
            }
            if (iLJIIIIZZ < 0) {
                iLJIIIIZZ = 0;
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
                    layoutParams2.topMargin = iLJIIIIZZ;
                }
                if ((iLJI & 80) == 80) {
                    layoutParams2.bottomMargin = iLJIIIIZZ;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams);
        }
        ProcessSpData.saveInt("MiniAppSpData", LIZJ("showCount"), ProcessSpData.getInt("MiniAppSpData", LIZJ("showCount"), 0) + 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = jCurrentTimeMillis;
        ProcessSpData.saveLong("MiniAppSpData", LIZJ("lastShowTime"), jCurrentTimeMillis);
        BdpAppContext bdpAppContext = this.LIZ;
        FavoriteService.Type typeLIZLLL = LIZLLL();
        String strLJFF = LJFF();
        Event.Builder builder = Event.builder("mp_collect_guide_show", bdpAppContext, null, null);
        builder.kv("button_location", "inside");
        builder.kv("type", typeLIZLLL.getType());
        builder.kv(MiPushMessage.KEY_TITLE, strLJFF);
        builder.flush();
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r9) {
        /*
            r8 = this;
            android.view.View r0 = r8.LJ
            if (r0 != 0) goto L5
            return
        L5:
            android.view.ViewParent r1 = r0.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L68
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.view.View r0 = r8.LJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
            X.0JAx r0 = r8.LIZLLL
            r0.onDismiss()
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r8.LIZ
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService> r0 = com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService r1 = (com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService) r1
            com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService$Type r0 = com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService.Type.NoBubble
            r1.setCurrentType(r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r6 = r8.LIZ
            boolean r7 = r8.LJIIIZ()
            long r1 = r8.LJI
            r4 = 0
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 >= 0) goto L76
            r2 = 0
        L38:
            r4 = r2
        L39:
            java.lang.String r3 = r8.LJFF()
            java.lang.String r1 = "mp_collect_guide_close"
            r0 = 0
            com.tt.miniapp.event.Event$Builder r2 = com.tt.miniapp.event.Event.builder(r1, r6, r0, r0)
            if (r9 == 0) goto L73
            java.lang.String r1 = "user"
        L49:
            java.lang.String r0 = "closed_by"
            r2.kv(r0, r1)
            if (r7 == 0) goto L70
            java.lang.String r1 = "bubble"
        L52:
            java.lang.String r0 = "closed_at"
            r2.kv(r0, r1)
            java.lang.String r1 = "duration"
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r2.kv(r1, r0)
            java.lang.String r0 = "title"
            r2.kv(r0, r3)
            r2.flush()
        L68:
            android.view.View r1 = r8.LJ
            X.0JAz r0 = r8.LJFF
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
            return
        L70:
            java.lang.String r1 = "float"
            goto L52
        L73:
            java.lang.String r1 = "system"
            goto L49
        L76:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r8.LJI
            long r2 = r2 - r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L38
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC491790JAg.LIZIZ(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0JAz] */
    public AbstractC491790JAg(BdpAppContext bdpAppContext, FavoriteGuideModel favoriteGuideModel, InterfaceC491960JAx interfaceC491960JAx) {
        this.LIZ = bdpAppContext;
        this.LIZIZ = favoriteGuideModel;
        this.LIZLLL = interfaceC491960JAx;
        bdpAppContext.addLifeObserver(new ILifecycleObserver() { // from class: X.0JAt
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.LIZIZ(false);
                }
            }
        });
    }
}
