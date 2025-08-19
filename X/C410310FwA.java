package X;

import Y.ACallableS392S0100000_4;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0FwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410310FwA extends C0G80<String> {
    public Aweme a;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 4) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS392S0100000_4(objArr, 39), 0);
        Object obj = objArr[0];
        if (obj instanceof Aweme) {
            this.a = (Aweme) obj;
            return true;
        }
        return true;
    }
}
