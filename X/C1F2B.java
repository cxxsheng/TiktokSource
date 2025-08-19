package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.BstEventInterceptor;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1F2B, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2B {
    public final BtmItemBuilder LIZ;
    public final List<String> LIZIZ;
    public final ArrayList<BstEventInterceptor> LIZJ;
    public final int LIZLLL;
    public final Map<String, BcmParams> LJ;
    public final IBstReporter LJFF;
    public final String LJI;

    public C1F2B(BtmItemBuilder btmItemBuilder, List list, ArrayList arrayList, int i, Map map, IBstReporter iBstReporter, String str, int i2) {
        btmItemBuilder = (i2 & 2) != 0 ? null : btmItemBuilder;
        list = (i2 & 4) != 0 ? new ArrayList() : list;
        arrayList = (i2 & 8) != 0 ? new ArrayList() : arrayList;
        map = (i2 & 32) != 0 ? new LinkedHashMap() : map;
        iBstReporter = (i2 & 64) != 0 ? null : iBstReporter;
        str = (i2 & 128) != 0 ? null : str;
        this.LIZ = btmItemBuilder;
        this.LIZIZ = list;
        this.LIZJ = arrayList;
        this.LIZLLL = i;
        this.LJ = map;
        this.LJFF = iBstReporter;
        this.LJI = str;
    }
}
