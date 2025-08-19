package X;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: X.0Vav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC804820Vav {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public final int LJ;

    public abstract String LIZ();

    public abstract String LIZIZ();

    public abstract String LIZJ();

    public AbstractC804820Vav() {
        this(-1);
    }

    public final boolean LIZLLL() {
        if (TextUtils.isEmpty(this.LIZIZ) || this.LIZJ <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public Bundle LJ() {
        if (!LIZLLL()) {
            return null;
        }
        Bundle bundle = new Bundle();
        LJII(bundle);
        this.LIZIZ = null;
        this.LIZJ = -1L;
        return bundle;
    }

    public Bundle LJFF() {
        if (TextUtils.isEmpty(this.LIZ)) {
            return null;
        }
        Bundle bundle = new Bundle();
        LJII(bundle);
        return bundle;
    }

    public Bundle LJI() {
        if (!LIZLLL()) {
            return null;
        }
        Bundle bundle = new Bundle();
        LJII(bundle);
        this.LIZIZ = null;
        this.LIZJ = -1L;
        return bundle;
    }

    public AbstractC804820Vav(int i) {
        this.LJ = i;
        this.LIZJ = -1L;
    }

    public final void LJII(Bundle bundle) {
        bundle.putString("carrier_app_id", LIZ());
        bundle.putString("net_type", LIZJ());
        bundle.putString("carrier_from", LIZIZ());
        bundle.putString("raw_result", this.LIZLLL);
        bundle.putString("security_phone", this.LIZ);
        if (LIZLLL()) {
            bundle.putString("access_token", this.LIZIZ);
            bundle.putString("expires_in", String.valueOf((this.LIZJ - System.currentTimeMillis()) / 1000));
            bundle.putString("expires_time", String.valueOf(this.LIZJ));
        }
    }
}
