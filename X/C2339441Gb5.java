package X;

import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;

/* renamed from: X.1Gb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339441Gb5 {
    public int LJ;
    public long LJFF;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public long LJIIJ;
    public ECLocation LJIIJJI;
    public Map<String, Integer> LJIILIIL;
    public final Map<String, AddressItemVO> LIZ = new LinkedHashMap();
    public final C2339571GbI LIZIZ = new C2339571GbI();
    public final C2339571GbI LIZJ = new C2339571GbI();
    public final C2339571GbI LIZLLL = new C2339571GbI();
    public C2339481Gb9 LJI = new C2339481Gb9(true);
    public final WeakHashMap<Object, Unit> LJIIL = new WeakHashMap<>();

    public final void LIZ() {
        int iLJ = this.LJI.LJ().LJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.LJFF) / 60000 > iLJ) {
            this.LJFF = jCurrentTimeMillis;
            ECBaseHostService.INSTANCE.getIECSPService().setLong("ec_address_dialog_stat_timestamp", this.LJFF);
            this.LJ = 0;
        }
    }
}
