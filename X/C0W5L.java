package X;

import Y.ACallableS114S0200000_19;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;

/* renamed from: X.0W5L, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W5L extends C0G80<PushSettings> {
    public final /* synthetic */ C0W5K a;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    public C0W5L(C0W5K c0w5k) {
        this.a = c0w5k;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS114S0200000_19(this, objArr, 9), 0);
        return true;
    }
}
