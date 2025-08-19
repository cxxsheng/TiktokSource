package X;

import Y.ACallableS411S0100000_24;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;

/* renamed from: X.0ePb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091920ePb extends C0G80<AwemeAdStatus> {
    public String a;
    public int b;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        int iIntValue;
        if (!super.sendRequest(objArr)) {
            return false;
        }
        this.a = (String) objArr[0];
        if (objArr.length >= 2) {
            iIntValue = ((Integer) objArr[1]).intValue();
        } else {
            iIntValue = 0;
        }
        this.b = iIntValue;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS411S0100000_24(this, 0), 0);
        return true;
    }
}
