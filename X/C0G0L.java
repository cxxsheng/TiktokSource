package X;

import Y.ACallableS396S0100000_9;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0G0L, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0L extends C0G80<NearbyCities> {
    public final NearbyPageType a;
    public final String b;
    public final int c;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS396S0100000_9(this, 25), 0);
        return true;
    }

    public C0G0L(int i, NearbyPageType nearbyPageType, String str) {
        this.a = nearbyPageType;
        this.b = str;
        this.c = i;
    }
}
