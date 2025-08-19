package X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0IbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473930IbU implements TaskResultCallback {
    public final /* synthetic */ C473820IbJ LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ Flow LIZJ;
    public final /* synthetic */ PuppetValue<Bitmap> LIZLLL;
    public final /* synthetic */ Bitmap LJ;

    public C473930IbU(C473820IbJ c473820IbJ, long j, Flow flow, PuppetValue<Bitmap> puppetValue, Bitmap bitmap) {
        this.LIZ = c473820IbJ;
        this.LIZIZ = j;
        this.LIZJ = flow;
        this.LIZLLL = puppetValue;
        this.LJ = bitmap;
    }

    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
        boolean z2;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「半白屏检测」success = ");
        sb.append(z);
        sb.append(", outputData = ");
        sb.append(jSONObject);
        BdpLogger.i("BlankScreenUtil", StringBuilderCache.release(sb));
        this.LIZ.LJII = SystemClock.elapsedRealtime() - this.LIZIZ;
        String summary = null;
        if (jSONObject != null && (numValueOf = Integer.valueOf(jSONObject.optInt("result", 0))) != null && numValueOf.intValue() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        File file = (File) this.LIZJ.get("snapshot_file");
        if (file != null) {
            try {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.BlankScreenUtil$checkPartialBlank$callback$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("删除临时截图文件错误：\n");
                sb2.append(e);
                BdpLogger.e("BlankScreenUtil", StringBuilderCache.release(sb2));
            }
        }
        C473820IbJ c473820IbJ = this.LIZ;
        c473820IbJ.LIZIZ = z;
        c473820IbJ.LIZLLL = z2;
        if (!z) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(c473820IbJ.LJFF);
            sb3.append("【checkPartialBlank: ");
            if (strategyError != null) {
                summary = strategyError.getSummary();
            }
            sb3.append(summary);
            sb3.append(".】");
            c473820IbJ.LIZ(sb3.toString());
        }
        BdpLogger.i("BlankScreenUtil", "「半白屏检测」isPartialBlank = " + z2);
        this.LIZLLL.resume(this.LJ);
    }
}
