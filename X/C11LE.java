package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.downloadopt.localinfo.DownloadLocalInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11LE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ JSONObject c;
    public final /* synthetic */ boolean d;

    public C11LE(Context context, String str, JSONObject jSONObject, boolean z) {
        this.a = str;
        this.b = context;
        this.c = jSONObject;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        try {
            if (!TextUtils.isEmpty(this.a) && this.b != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("raw_data", this.c);
                jSONObject.putOpt("time_stamp", Long.valueOf(System.currentTimeMillis()));
                String strLIZ = C0HJ7.LIZ(this.a);
                DownloadLocalInfoManager.LIZLLL.edit().putString(strLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
                DownloadLocalInfoManager.LJ.edit().putString(strLIZ, this.a).apply();
                String strOptString = this.c.optString("task_group", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                DownloadLocalInfoManager.LJFF.edit().putString(this.a, strOptString).apply();
                DownloadLocalInfoManager.LJI.edit().putInt(this.a, 1).apply();
                DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
                String str = this.a;
                Intrinsics.checkNotNull(str);
                DownloadLocalInfoManager.LJI(str, this.c);
            }
        } catch (ConcurrentModificationException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager$onDownloadStart$runnable$1", "ru", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            if (this.d) {
                DownloadComponentManager downloadComponentManager = DownloadComponentManager.getInstance();
                DownloadLocalInfoManager downloadLocalInfoManager2 = DownloadLocalInfoManager.LIZ;
                downloadComponentManager.submitCustomScheduledTask(new C11LE(this.b, this.a, this.c, false), 50L);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager$onDownloadStart$runnable$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
