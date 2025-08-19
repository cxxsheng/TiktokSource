package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.setting.AdRouterUrlCheckSwitchExp;
import com.ss.android.ugc.aweme.commercialize.setting.AppLinkInterceptOptExp;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.OpenUrlModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1557610qWi extends AbsAdRouterHandler {
    public OpenUrlModel LJJLIIIJJI;

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final boolean LJII() {
        Lazy lazy = AppLinkInterceptOptExp.LIZ;
        if (((Boolean) AppLinkInterceptOptExp.LIZ.getValue()).booleanValue() && this.LIZIZ.LIZ.LJIILJJIL != 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        String url;
        long jLongValue;
        Long id;
        OpenUrlModel openUrlModel = this.LJJLIIIJJI;
        if (openUrlModel != null && (url = openUrlModel.getUrl()) != null) {
            OpenUrlModel openUrlModel2 = this.LJJLIIIJJI;
            if (openUrlModel2 != null && (id = openUrlModel2.getId()) != null) {
                jLongValue = id.longValue();
            } else {
                jLongValue = 0;
            }
            boolean zLJIIL = LJIIL(jLongValue, url);
            this.LJJLIIIJJI = null;
            if (zLJIIL) {
                return true;
            }
        }
        return LJIIL(0L, this.LIZIZ.LIZJ.LIZ);
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        String url;
        C1554600qRr c1554600qRr = this.LIZIZ.LIZJ;
        if (c1554600qRr.LIZJ) {
            return false;
        }
        String str = c1554600qRr.LIZ;
        List<OpenUrlModel> list = c1554600qRr.LIZIZ;
        if (TextUtils.isEmpty(str) && list.isEmpty()) {
            return false;
        }
        C1554520qRj c1554520qRj = this.LIZIZ;
        if (!c1554520qRj.LIZJ.LJFF && (TextUtils.equals(c1554520qRj.LJ.LIZIZ, "name") || TextUtils.equals(this.LIZIZ.LJ.LIZIZ, UGCMonitor.TYPE_PHOTO))) {
            return false;
        }
        if (!list.isEmpty()) {
            for (OpenUrlModel openUrlModel : list) {
                if (openUrlModel != null && (url = openUrlModel.getUrl()) != null && LJIIJJI(LJFF(), url)) {
                    this.LJJLIIIJJI = openUrlModel;
                    return true;
                }
            }
        }
        return LJIIJJI(LJFF(), str);
    }

    public final boolean LJIIJJI(Context context, String str) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Lazy lazy = AdRouterUrlCheckSwitchExp.LIZIZ;
        if (((C1557620qWj) lazy.getValue()).LIZ() && Uri.parse(str).isOpaque() && !C1557630qWk.LIZ(str)) {
            Aweme aweme = this.LIZIZ.LIZ.LIZ;
            if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "0";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThirdAppOpenUrlHandler：Illegal open url, cid is ");
            sb.append(creativeIdStr);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme awemeLIZLLL = LIZLLL();
            if (awemeLIZLLL != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "ad_url_check_fail", null);
            c19818112ZcLJ.LIZJ("ThirdAppOpenUrlHandler", "process_handler");
            c19818112ZcLJ.LIZJ(str, "url");
            c19818112ZcLJ.LJIIIZ();
            if (((C1557620qWj) lazy.getValue()).LIZIZ()) {
                return false;
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra("open_url", str);
        return ToolUtils.isInstalledApp(context, intent);
    }

    public final boolean LJIIL(long j, String url) {
        JSONObject jSONObject;
        String aid;
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = false;
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        if (j == 0) {
            jSONObject = new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("open_url", url)));
        } else {
            jSONObject = new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("open_url", url), TuplesKt.to("open_url_id", Long.valueOf(j))));
        }
        C1550150qKg c1550150qKg = this.LIZIZ.LIZJ.LJIIIIZZ;
        if (c1550150qKg == null) {
            c1550150qKg = new C1550150qKg();
            C1554520qRj c1554520qRj = this.LIZIZ;
            C1558850qYi c1558850qYi = c1554520qRj.LIZ;
            c1550150qKg.LIZ = c1558850qYi.LIZIZ;
            c1550150qKg.LIZIZ = c1558850qYi.LIZJ;
            c1550150qKg.LIZJ = url;
            String str = c1554520qRj.LJ.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1550150qKg.LJ = str;
            c1550150qKg.LJI = jSONObject;
            C1554520qRj c1554520qRj2 = this.LIZIZ;
            C1554560qRn c1554560qRn = c1554520qRj2.LJ;
            c1550150qKg.LJFF = c1554560qRn.LIZIZ;
            c1550150qKg.LJII = c1554560qRn.LIZLLL;
            c1550150qKg.LJIIIIZZ = Long.valueOf(c1554520qRj2.LIZ.LIZLLL);
        }
        if (LJII()) {
            c1550150qKg.LJIILIIL = new ALambdaS862S0100000_31(this, 351);
        }
        if (C1570310qrC.LIZIZ.LJIIIIZZ(LJFF(), c1550150qKg)) {
            return true;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        intent.putExtra("open_url", url);
        Uri uriBuild = Uri.parse(url);
        Aweme awemeLIZLLL = LIZLLL();
        String aid2 = null;
        if (awemeLIZLLL != null) {
            aid = awemeLIZLLL.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            Aweme awemeLIZLLL2 = LIZLLL();
            if (awemeLIZLLL2 != null) {
                aid2 = awemeLIZLLL2.getAid();
            }
            uriBuild = builderBuildUpon.appendQueryParameter("source_aid", aid2).build();
        }
        intent.setData(uriBuild);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        Context contextLJFF = LJFF();
        if (contextLJFF != null) {
            if (!(contextLJFF instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                AppJumpEntry.startActivity(contextLJFF, intent, TokenCert.Companion.with("bpea-third_app_open_url_appjump"));
                z = true;
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adr.ha.thi11", "stacsaf1", "java/lang/Exception", ProfileManager.VERSION);
                AdALogHelper.LIZJ("ThirdAppOpenUrlHandler", e.getMessage());
            }
        }
        return z;
    }
}
