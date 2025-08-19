package X;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.util.SecurityMgAdCheatCheck;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0Icq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474770Icq implements TaskResultCallback {
    public final /* synthetic */ BdpAppContext LIZ;
    public final /* synthetic */ Bitmap LIZIZ;
    public final /* synthetic */ File LIZJ;
    public final /* synthetic */ StringBuilder LIZLLL;
    public final /* synthetic */ JSONObject LJ;
    public final /* synthetic */ long LJFF;
    public final /* synthetic */ int LJI;

    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
        String summary;
        C474960Id9 c474960Id9 = SecurityMgAdCheatCheck.LIZ;
        BdpAppContext bdpAppContext = this.LIZ;
        Bitmap bitmap = this.LIZIZ;
        File file = this.LIZJ;
        StringBuilder sb = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("【err: ");
        if (strategyError != null) {
            summary = strategyError.getSummary();
        } else {
            summary = null;
        }
        sb2.append(summary);
        sb2.append((char) 12305);
        sb.append(StringBuilderCache.release(sb2));
        SecurityMgAdCheatCheck.LIZ(bdpAppContext, bitmap, file, z, sb, this.LJ, jSONObject, jSONObject2, this.LJFF, this.LJI);
    }

    public C474770Icq(BdpAppContext bdpAppContext, Bitmap bitmap, File file, StringBuilder sb, JSONObject jSONObject, long j, int i) {
        this.LIZ = bdpAppContext;
        this.LIZIZ = bitmap;
        this.LIZJ = file;
        this.LIZLLL = sb;
        this.LJ = jSONObject;
        this.LJFF = j;
        this.LJI = i;
    }
}
