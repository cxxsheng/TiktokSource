package X;

import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1GWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337881GWp {
    public long LIZJ;
    public int LIZLLL;
    public long LJ;
    public BidInfo LIZ = new BidInfo();
    public SwitchConfig LIZIZ = new SwitchConfig();
    public Map<String, Integer> LJFF = new HashMap();
    public Set<String> LJI = new HashSet();
    public CheckFilter LJII = new CheckFilter(0);

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridSettingResponse{bidInfo=");
        sb.append(this.LIZ);
        sb.append(", switchConfig=");
        sb.append(this.LIZIZ);
        sb.append(", updateTime='");
        sb.append(this.LIZJ);
        sb.append("', duration=");
        sb.append(this.LIZLLL);
        sb.append(", settingId=");
        sb.append(this.LJ);
        sb.append("', allEventSample=");
        sb.append(this.LJFF);
        sb.append(", hostWhiteSet=");
        sb.append(this.LJI);
        sb.append(", checkFilter=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
