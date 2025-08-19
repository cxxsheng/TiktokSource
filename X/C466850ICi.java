package X;

import android.os.IBinder;
import com.hihonor.cloudservice.oaid.IOAIDService;

/* renamed from: X.0ICi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466850ICi implements InterfaceC466890ICm<IOAIDService, String> {
    public final /* synthetic */ C466800ICd LIZ;

    public C466850ICi(C466800ICd c466800ICd) {
        this.LIZ = c466800ICd;
    }

    @Override // X.InterfaceC466890ICm
    public final IOAIDService LIZ(IBinder iBinder) {
        return IOAIDService.Stub.asInterface(iBinder);
    }

    @Override // X.InterfaceC466890ICm
    public final String LIZIZ(IOAIDService iOAIDService) {
        IOAIDService iOAIDService2 = iOAIDService;
        if (iOAIDService2 == null) {
            C21655719iK.LIZIZ("honor# service is null", null);
            return null;
        }
        iOAIDService2.getOAID(this.LIZ.LIZJ);
        iOAIDService2.isOAIDTrackingLimited(this.LIZ.LIZLLL);
        return "";
    }
}
