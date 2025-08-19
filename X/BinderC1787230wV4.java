package X;

import Y.ARunnableS167S0200000_35;
import Y.ARunnableS51S1100000_35;
import android.os.Binder;
import android.os.RemoteException;
import com.ss.android.ugc.cut_downloader.AbsDownloadService;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class BinderC1787230wV4 extends AbstractBinderC1787200wV1 {
    public final /* synthetic */ AbsDownloadService b;

    public BinderC1787230wV4(AbsDownloadService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this.b = this$0;
    }

    @Override // X.InterfaceC1787170wUy
    public final void LJJIJIL(InterfaceC1787130wUu interfaceC1787130wUu) {
        if (interfaceC1787130wUu != null) {
            AbsDownloadService absDownloadService = this.b;
            absDownloadService.a.post(new ARunnableS167S0200000_35(absDownloadService, interfaceC1787130wUu, 5));
            return;
        }
        throw new RemoteException("callback null");
    }

    @Override // X.InterfaceC1787170wUy
    public final void LJLJJL(String str) {
        if (str != null) {
            AbsDownloadService absDownloadService = this.b;
            absDownloadService.a.post(new ARunnableS51S1100000_35(absDownloadService, str, 3));
            return;
        }
        throw new RemoteException("url null");
    }

    public final void LLJJ(String str) {
        C1787240wV5 c1787240wV5 = (C1787240wV5) ((LinkedHashMap) this.b.c).get(str);
        if (c1787240wV5 != null) {
            c1787240wV5.LIZJ.remove(Integer.valueOf(Binder.getCallingPid()));
            if (c1787240wV5.LIZJ.isEmpty()) {
                LLJJ(str);
            }
        }
    }
}
