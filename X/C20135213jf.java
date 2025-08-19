package X;

import org.json.JSONObject;

/* renamed from: X.13jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20135213jf implements InterfaceC20053613Rr {
    public static volatile C20135213jf b;
    public InterfaceC20135413jh a;

    @Override // X.InterfaceC20053613Rr
    public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
    }

    @Override // X.InterfaceC20053613Rr
    public final void onDownloadProgress(String str, long j, long j2) {
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
        C1024360ced.LIZIZ(this, i, jSONObject);
    }

    public static C20135213jf LIZ() {
        if (b == null) {
            synchronized (C20135213jf.class) {
                if (b == null) {
                    b = new C20135213jf();
                }
            }
        }
        return b;
    }

    @Override // X.InterfaceC20053613Rr
    public void onStrategyEvent(String str, int i, int i2, String str2) {
        InterfaceC20135413jh interfaceC20135413jh = this.a;
        if (interfaceC20135413jh != null && i == 2500) {
            if (2 == i2) {
                C20135513ji c20135513ji = (C20135513ji) interfaceC20135413jh;
                if (C19576411bj.LIZ != 0) {
                    c20135513ji.LIZJ();
                    return;
                }
                return;
            }
            if (1 != i2) {
                return;
            }
            C20135513ji c20135513ji2 = (C20135513ji) interfaceC20135413jh;
            if (C19576411bj.LIZ == 0) {
                return;
            }
            c20135513ji2.LIZ(false);
        }
    }
}
