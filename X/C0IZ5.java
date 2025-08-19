package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0IZ5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZ5 {
    public final GroupConfig LIZ = BdpTask.Companion.produceGroup();
    public String LIZIZ = "";
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public JSONObject LJI;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerScene:");
        sb.append(this.LIZIZ);
        sb.append(", touchCount:");
        sb.append(this.LIZJ);
        sb.append(", taskCount:");
        sb.append(this.LIZLLL);
        sb.append(",triggerTimeStamp:");
        sb.append(this.LJ);
        sb.append(", lastTaskTimeStamp:");
        sb.append(this.LJFF);
        sb.append(", execLeisureParams:");
        JSONObject jSONObject = this.LJI;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return StringBuilderCache.release(sb);
    }
}
