package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0Ovz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639520Ovz implements InterfaceC639530Ow0 {
    public final ArrayList<InterfaceC639540Ow1> LIZ = new ArrayList<>();
    public final ArrayList<InterfaceC639510Ovy> LIZIZ = new ArrayList<>();

    public final void LIZ() {
        Iterator<InterfaceC639510Ovy> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyListener: ");
        sb.append(this.LIZ.size());
        sb.append(", ");
        sb.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        Iterator<InterfaceC639540Ow1> it = this.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC639540Ow1 next = it.next();
            next.LJZI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("notifyListener: ");
            sb2.append(next);
            sb2.append(" notify end, ");
            sb2.append(System.currentTimeMillis());
            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb2));
        }
    }

    public final void LJ(InterfaceC639540Ow1 interfaceC639540Ow1) {
        this.LIZ.remove(interfaceC639540Ow1);
    }

    public final void LIZJ(InterfaceC639510Ovy interfaceC639510Ovy) {
        if (!this.LIZIZ.contains(interfaceC639510Ovy)) {
            this.LIZIZ.add(interfaceC639510Ovy);
        }
    }

    public final void LIZLLL(InterfaceC639540Ow1 interfaceC639540Ow1) {
        if (!this.LIZ.contains(interfaceC639540Ow1)) {
            this.LIZ.add(interfaceC639540Ow1);
        }
    }
}
