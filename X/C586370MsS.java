package X;

import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.hybrid.list.ListEngineOptConfig;
import com.huawei.updatesdk.service.appmgr.bean.a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586370MsS {
    public static final C584130Moq LJJIIJ = new Object() { // from class: X.0Moq
    };
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public Map<String, String> LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Integer LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final int LJIIZILJ;
    public final Integer LJIJ;
    public Long LJIJI;
    public final int LJIJJ;
    public final long LJIJJLI;
    public final long LJIL;
    public final String LJJ;
    public final ListEngineOptConfig LJJI;
    public final C582430Mm6 LJJIFFI;
    public final C361430DzW LJJII;
    public final Map<String, Object> LJJIII;

    public C586370MsS() {
        throw null;
    }

    public C586370MsS(String sceneId, String str, String hostPageName, String lynxConsumerBid, Map lynxConsumerMonitor, String str2, boolean z, boolean z2, boolean z3, Integer num, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, int i2, Integer num2, Long l, int i3, long j, long j2, String str3, ListEngineOptConfig listEngineOptConfig, C582430Mm6 c582430Mm6, C361430DzW c361430DzW, C360620DyD c360620DyD, Map map, int i4) {
        C361430DzW c361430DzW2 = c361430DzW;
        C582430Mm6 c582430Mm62 = c582430Mm6;
        long j3 = j2;
        ListEngineOptConfig listEngineOptConfig2 = listEngineOptConfig;
        long j4 = j;
        String str4 = str3;
        int i5 = (i4 & 2097152) != 0 ? 5 : i3;
        j4 = (i4 & 4194304) != 0 ? 150L : j4;
        j3 = (i4 & 8388608) != 0 ? 200L : j3;
        str4 = (i4 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0 ? null : str4;
        listEngineOptConfig2 = (i4 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0 ? null : listEngineOptConfig2;
        c582430Mm62 = (i4 & 67108864) != 0 ? null : c582430Mm62;
        c361430DzW2 = (i4 & 134217728) != 0 ? null : c361430DzW2;
        Map map2 = (i4 & 536870912) == 0 ? map : null;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(hostPageName, "hostPageName");
        Intrinsics.checkNotNullParameter(lynxConsumerBid, "lynxConsumerBid");
        Intrinsics.checkNotNullParameter(lynxConsumerMonitor, "lynxConsumerMonitor");
        this.LIZ = sceneId;
        this.LIZIZ = str;
        this.LIZJ = hostPageName;
        this.LIZLLL = lynxConsumerBid;
        this.LJ = lynxConsumerMonitor;
        this.LJFF = str2;
        this.LJI = false;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = num;
        this.LJIIJJI = z4;
        this.LJIIL = z5;
        this.LJIILIIL = i;
        this.LJIILJJIL = z6;
        this.LJIILL = z7;
        this.LJIILLIIL = z8;
        this.LJIIZILJ = i2;
        this.LJIJ = num2;
        this.LJIJI = l;
        this.LJIJJ = i5;
        this.LJIJJLI = j4;
        this.LJIL = j3;
        this.LJJ = str4;
        this.LJJI = listEngineOptConfig2;
        this.LJJIFFI = c582430Mm62;
        this.LJJII = c361430DzW2;
        this.LJJIII = map2;
    }
}
