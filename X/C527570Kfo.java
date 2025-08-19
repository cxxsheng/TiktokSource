package X;

import cn.ever.cloud.sdk.entity.EcTaskItem;
import cn.ever.cloud.sdk.exception.EcException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527570Kfo {
    public final long LIZ;
    public String LIZIZ;
    public final ConcurrentHashMap<String, C527580Kfp> LIZJ = new ConcurrentHashMap<>();
    public final HashMap<String, String> LIZLLL = new HashMap<>();

    public final void LIZIZ(EcTaskItem ecTaskItem) {
        boolean z;
        Long l;
        Intrinsics.checkNotNullParameter(ecTaskItem, "ecTaskItem");
        String strLIZ = C524470Kao.LIZ(ecTaskItem);
        C527580Kfp data = this.LIZJ.get(strLIZ);
        if (ecTaskItem.getState() == 1) {
            if (data == null) {
                this.LIZJ.put(C524470Kao.LIZ(ecTaskItem), new C527580Kfp(this.LIZ, ecTaskItem.getAssetId(), 0, Long.valueOf(System.currentTimeMillis()), this.LIZLLL.get(strLIZ), null, null, this.LIZIZ));
                return;
            } else {
                if (data.LJ != null) {
                    return;
                }
                data.LJ = Long.valueOf(System.currentTimeMillis());
                return;
            }
        }
        if (ecTaskItem.getState() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (data == null) {
                return;
            }
            data.LIZJ = 2;
            CreativeMonitorExperiment.LJII("ec_item_download", new ALambdaS896S0100000_12(data, 537));
            this.LIZJ.remove(strLIZ);
            return;
        }
        if (data == null || (l = data.LJ) == null) {
            return;
        }
        if (ecTaskItem.getState() == 2 || ecTaskItem.getState() == 4 || ecTaskItem.getState() == 5) {
            data.LIZLLL += System.currentTimeMillis() - l.longValue();
            data.LJ = null;
        }
        if (ecTaskItem.getState() == 4) {
            data.LJI = ecTaskItem.getErrCode();
            data.LJII = ecTaskItem.getErrMsg();
            data.LIZJ = 1;
        }
        if (ecTaskItem.getState() != 4 && ecTaskItem.getState() != 5) {
            return;
        }
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("ec_item_download", new ALambdaS896S0100000_12(data, 537));
        this.LIZJ.remove(strLIZ);
    }

    public C527570Kfo(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }

    public final void LIZ(Throwable th, List assets) {
        int code;
        String message;
        Intrinsics.checkNotNullParameter(assets, "assets");
        Iterator it = assets.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            long j = this.LIZ;
            HashMap<String, String> map = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append('-');
            sb.append(str);
            String str2 = map.get(StringBuilderCache.release(sb));
            if (th instanceof EcException) {
                code = ((EcException) th).getCode();
            } else {
                code = Integer.MIN_VALUE;
            }
            Integer numValueOf = Integer.valueOf(code);
            if (th != null) {
                message = th.getMessage();
            } else {
                message = "DownloadApi not Initialized";
            }
            CreativeMonitorExperiment.LJII("ec_item_download", new ALambdaS896S0100000_12(new C527580Kfp(j, str, 1, 0L, str2, numValueOf, message, this.LIZIZ), 537));
        }
    }
}
