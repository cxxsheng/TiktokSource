package X;

import Y.ACallableS411S0100000_24;

/* renamed from: X.0eIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087750eIs extends C0G80 {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr == null || objArr.length < 1 || !(objArr[0] instanceof C2266311DgQ)) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS411S0100000_24(objArr, 17), 0);
        return true;
    }
}
