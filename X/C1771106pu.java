package X;

import java.util.List;

/* renamed from: X.06pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1771106pu implements InterfaceC1771006pt {
    public final /* synthetic */ ViewOnClickListenerC1771206pv LIZ;

    public final long LIZ() {
        ViewOnClickListenerC1771206pv viewOnClickListenerC1771206pv = this.LIZ;
        List<C2429909Xi> list = viewOnClickListenerC1771206pv.b;
        viewOnClickListenerC1771206pv.getClass();
        if (list != null && list.size() > 0) {
            int size = list.size() - 1;
            int i = 0;
            int i2 = -1;
            while (i <= size) {
                int i3 = ((size - i) / 2) + i;
                if (list.get(i3).LIZJ + list.get(i3).LIZLLL > System.currentTimeMillis() / 1000) {
                    size = i3 - 1;
                    i2 = i3;
                } else {
                    i = i3 + 1;
                }
            }
            if (i2 >= 0) {
                return (list.get(i2).LIZJ + list.get(i2).LIZLLL) - (System.currentTimeMillis() / 1000);
            }
            return -1L;
        }
        return -1L;
    }

    public C1771106pu(ViewOnClickListenerC1771206pv viewOnClickListenerC1771206pv) {
        this.LIZ = viewOnClickListenerC1771206pv;
    }
}
