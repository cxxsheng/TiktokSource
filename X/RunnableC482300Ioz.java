package X;

import Y.ARunnableS347S0100000_11;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.MiniAppIniter;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.origin.OriginHelper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ioz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC482300Ioz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaP = new C473260IaP("mp_launch", this.a, null, null);
        c473260IaP.LIZ.kv("block_gid", ((DiversionTool) this.a.getService(DiversionTool.class)).getBlockGid());
        c473260IaP.LIZ.kv("duration", Long.valueOf(this.b));
        c473260IaP.LIZ.kv("mgl_load_view_state", Integer.valueOf(((PreloadManager) this.a.getService(PreloadManager.class)).getLoadViewState()));
        c473260IaP.LIZ.kv("lang", LocaleManager.getInst().getCurrentLang(BdpBaseApp.getApplication()));
        c473260IaP.LIZ.kv("is_outer", this.a.getAppInfo().getIsOuter());
        c473260IaP.LIZ.kv("enter_type", ((FeedDirectPlayCardService) this.a.getService(FeedDirectPlayCardService.class)).getPlayCardInfo().optString("enter_type"));
        c473260IaP.LIZ.kv("chat_type", this.a.getAppInfo().getSchemeInfo().getCustomField("chat_type"));
        c473260IaP.LIZ.addKVJsonObject(((OriginHelper) this.a.getService(OriginHelper.class)).getOriginJson());
        JSONArray jSONArrayLJII = C482310Ip0.LJII(this.a);
        if (jSONArrayLJII != null) {
            c473260IaP.LIZ.kv("plugins", jSONArrayLJII);
        }
        if (((BdpMiniGameSceneService) BdpManager.getInst().getService(BdpMiniGameSceneService.class)).isFromUG(this.a.getAppInfo().getLaunchFrom())) {
            c473260IaP.LIZIZ(1, "growth_deepevent");
        }
        c473260IaP.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(this.c));
        c473260IaP.LIZ.kv("prepare_plugin_cost", Long.valueOf(this.d));
        c473260IaP.LIZ.kv("launch_cost", Long.valueOf(this.e));
        c473260IaP.LIZIZ(Long.valueOf(this.b + this.d + this.e), "user_feel_cost");
        c473260IaP.LIZIZ(C482310Ip0.LJI(this.a), "load_type");
        MiniAppIniter miniAppIniter = MiniAppIniter.INSTANCE;
        c473260IaP.LIZIZ(miniAppIniter.getInitFrom(), "init_from");
        c473260IaP.LIZIZ(Integer.valueOf(this.a.getAppInfo().isLandScape() ? 1 : 0), "orientation");
        LoadStateManager loadStateManager = (LoadStateManager) this.a.getService(LoadStateManager.class);
        c473260IaP.LIZIZ(loadStateManager.getRenderType(), "render_type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mpLaunch run: MiniAppIniter.INSTANCE.getInitFrom() = ");
        sb.append(miniAppIniter.getInitFrom());
        sb.append(" loadStateManager getRenderType = ");
        sb.append(loadStateManager.getRenderType());
        BdpLogger.d("InnerEventHelper", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(this.a.getAppInfo().getBdpLog());
            String strOptString = jSONObject.optString("sb_msg_id");
            String strOptString2 = jSONObject.optString("sb_template_id");
            String strOptString3 = jSONObject.optString("sb_notify_id");
            String strOptString4 = jSONObject.optString("is_doudi_pic");
            if (!TextUtils.isEmpty(strOptString)) {
                c473260IaP.LIZIZ(strOptString, "subscribe_msg_id");
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                c473260IaP.LIZIZ(strOptString2, "subscribe_template_id");
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                c473260IaP.LIZIZ(strOptString3, "subscribe_notify_id");
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                c473260IaP.LIZIZ(strOptString4, "is_doudi_pic");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ev.InnerEventHelper$24", "ru", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("InnerEventHelper", e);
        }
        SchemaInfo schemeInfo = this.a.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            JSONObject query = schemeInfo.getQuery();
            Object objOptString = "0";
            if (query != null) {
                objOptString = query.optString("is_mp_more_selected_friendlist", "0");
            }
            c473260IaP.LIZIZ(objOptString, "is_mp_more_selected_friendlist");
        }
        c473260IaP.LIZ();
        BdpPool.postMain(100L, new Runnable() { // from class: X.0Io2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LoadStateManager loadStateManager2 = (LoadStateManager) this.a.a.getService(LoadStateManager.class);
                if (loadStateManager2.getRenderType().equals("cloud")) {
                    loadStateManager2.setRenderType("after_cloud");
                }
            }
        });
        BdpAppContext bdpAppContext = this.a;
        if (!bdpAppContext.getAppInfo().isPlayableGame()) {
            BdpPool.runOnAsyncIfMain(new ARunnableS347S0100000_11(bdpAppContext, 50));
        }
    }

    public RunnableC482300Ioz(BdpAppContext bdpAppContext, long j, boolean z, long j2, long j3) {
        this.a = bdpAppContext;
        this.b = j;
        this.c = z;
        this.d = j2;
        this.e = j3;
    }
}
