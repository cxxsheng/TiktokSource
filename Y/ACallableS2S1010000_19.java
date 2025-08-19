package Y;

import android.net.Uri;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes13.dex */
public class ACallableS2S1010000_19 implements Callable {
    public final int $t;
    public String s0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS2S1010000_19 aCallableS2S1010000_19) {
        String str = aCallableS2S1010000_19.s0;
        if (str != null) {
            PoiServiceImpl.LLJJJJLIIL().LLF(str, false, aCallableS2S1010000_19.z1);
            PoiServiceImpl.LLJJJJLIIL().LJIJ(Uri.parse(str), PoiServiceImpl.LLJJJJLIIL().LJLJJL(str));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS2S1010000_19 aCallableS2S1010000_19) {
        PoiServiceImpl.LLJJJJLIIL().LLF(aCallableS2S1010000_19.s0, false, aCallableS2S1010000_19.z1);
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        String str = aCallableS2S1010000_19.s0;
        str.toString();
        PoiServiceImpl.LLJJJJLIIL().LJIJ(Uri.parse(aCallableS2S1010000_19.s0), iPoiServiceLLJJJJLIIL.LJLJJL(str));
        return Unit.INSTANCE;
    }

    public ACallableS2S1010000_19(String str, boolean z, int i) {
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
