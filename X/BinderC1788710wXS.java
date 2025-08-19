package X;

import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* renamed from: X.0wXS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class BinderC1788710wXS extends AbstractBinderC1788700wXR {
    public final /* synthetic */ MultiInstanceInvalidationService b;

    public BinderC1788710wXS(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.b = multiInstanceInvalidationService;
    }

    @Override // X.InterfaceC1788660wXN
    public final void LJJIJIIJIL(InterfaceC1788730wXU interfaceC1788730wXU, int i) {
        synchronized (this.b.c) {
            unregister(interfaceC1788730wXU);
            this.b.b.remove(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC1788660wXN
    public final int LJJIJ(InterfaceC1788730wXU interfaceC1788730wXU, String str) {
        if (str == null) {
            return 0;
        }
        synchronized (this.b.c) {
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.b;
            int i = multiInstanceInvalidationService.a + 1;
            multiInstanceInvalidationService.a = i;
            if (multiInstanceInvalidationService.c.register(interfaceC1788730wXU, Integer.valueOf(i))) {
                this.b.b.put(Integer.valueOf(i), str);
                return i;
            }
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.b;
            multiInstanceInvalidationService2.a--;
            return 0;
        }
    }

    @Override // X.InterfaceC1788660wXN
    public final void LLI(int i, String[] strArr) {
        synchronized (this.b.c) {
            String str = this.b.b.get(Integer.valueOf(i));
            if (str == null) {
                return;
            }
            int iBeginBroadcast = beginBroadcast();
            for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                try {
                    int iIntValue = ((Integer) getBroadcastCookie(i2)).intValue();
                    String str2 = this.b.b.get(Integer.valueOf(iIntValue));
                    if (i != iIntValue && str.equals(str2)) {
                        try {
                            getBroadcastItem(i2).LJJIJLIJ(strArr);
                        } catch (RemoteException unused) {
                        }
                    }
                } finally {
                    finishBroadcast();
                }
            }
        }
    }
}
