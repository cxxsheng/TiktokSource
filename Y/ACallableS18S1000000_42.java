package Y;

import X.C20716515vE;
import X.C2266301DgP;
import X.C818800VxT;
import X.C818910Vxe;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import java.util.concurrent.Callable;
import kotlin.Unit;
import okhttp3.HttpUrl;

/* loaded from: classes38.dex */
public class ACallableS18S1000000_42 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS18S1000000_42 aCallableS18S1000000_42) {
        return QRCodeApi.LJFF(aCallableS18S1000000_42.s0);
    }

    public static final Object call$1(ACallableS18S1000000_42 aCallableS18S1000000_42) throws Exception {
        C2266301DgP c2266301DgP = new C2266301DgP();
        c2266301DgP.LIZIZ = aCallableS18S1000000_42.s0;
        c2266301DgP.LJJJIL = 1;
        AwemeStatsApi.LIZJ(c2266301DgP.LIZ(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS18S1000000_42 aCallableS18S1000000_42) {
        String strHost;
        String str = aCallableS18S1000000_42.s0;
        for (String str2 : C818910Vxe.LIZ.LJIILIIL().getCache()) {
            HttpUrl httpUrl = HttpUrl.parse(str);
            if (httpUrl != null) {
                strHost = httpUrl.host();
            } else {
                strHost = null;
            }
            if (TextUtils.equals(strHost, str2)) {
                return str;
            }
        }
        if (C818800VxT.LIZ(str)) {
            return C20716515vE.LJII(str);
        }
        return "";
    }

    public ACallableS18S1000000_42(String str, int i) {
        this.$t = i;
        if (i != 0) {
            this.s0 = str;
        } else {
            this.s0 = str;
        }
    }
}
