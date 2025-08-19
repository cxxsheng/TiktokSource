package X;

import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import org.json.JSONObject;

/* renamed from: X.0Id8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474950Id8 {
    public Integer LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final /* synthetic */ SecurityCheckServiceImpl LIZLLL;

    public final void LIZ() {
        Integer num;
        if (this.LIZIZ && (num = this.LIZ) != null) {
            BdpPool.cancelTask(num.intValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("取消延时请求 rules 任务，id = ");
            sb.append(this.LIZ);
            BdpLogger.i("SecurityCheckService", StringBuilderCache.release(sb));
            this.LIZ = null;
        }
    }

    public C474950Id8(SecurityCheckServiceImpl securityCheckServiceImpl) {
        this.LIZLLL = securityCheckServiceImpl;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
        this.LIZIZ = settings != null ? settings.optBoolean("delay_fetch_rules_enable", false) : false;
        JSONObject settings2 = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
        this.LIZJ = settings2 != null ? settings2.optInt("delay_fetch_rules_time", 5) : 5;
    }
}
