package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC475000IdD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ BdpAppContext b;
    public final /* synthetic */ C475010IdE c;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2 = this.a;
        BdpAppContext bdpAppContext = this.b;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str2, bdpAppContext, bdpAppContext.getAppInfo().getSchemeInfo(), null);
        c473260IaPLIZ.LIZ.kv("input", this.c.LIZIZ);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_name", this.b.getAppInfo().getAppName());
        c473260IaPLIZ.LIZ.kv("mp_id", this.b.getAppInfo().getAppId());
        c473260IaPLIZ.LIZ.kv("algorithm_duration", this.c.LIZLLL);
        c473260IaPLIZ.LIZ.kv("output", this.c.LIZJ);
        c473260IaPLIZ.LIZ.kv("duration", this.c.LJFF);
        c473260IaPLIZ.LIZ.kv("error_msg", this.c.LJ);
        c473260IaPLIZ.LIZ.kv("screen_pic", this.c.LJI);
        if (this.c.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c473260IaPLIZ.LIZ.kv("result", str);
        c473260IaPLIZ.LIZ.kv("status_code", this.c.LJII);
        c473260IaPLIZ.LIZ.kv("business_scene", "mg_video_ad_illegal");
        c473260IaPLIZ.LIZ();
    }

    public RunnableC475000IdD(String str, BdpAppContext bdpAppContext, C475010IdE c475010IdE) {
        this.a = str;
        this.b = bdpAppContext;
        this.c = c475010IdE;
    }
}
