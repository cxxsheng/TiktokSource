package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587750Mug implements InterfaceC587780Muj {
    public final Set<InterfaceC587780Muj> LIZ = new LinkedHashSet();
    public volatile boolean LIZIZ;

    public final void LIZLLL(InterfaceC587780Muj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.LIZ) {
            this.LIZ.add(callback);
        }
    }

    @Override // X.InterfaceC587780Muj
    public final void LIZ(Long l, Map<String, ECHybridNetworkDTO> apiConfigDTOMap) {
        Intrinsics.checkNotNullParameter(apiConfigDTOMap, "apiConfigDTOMap");
        synchronized (this.LIZ) {
            Iterator<InterfaceC587780Muj> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(l, apiConfigDTOMap);
            }
        }
    }

    @Override // X.InterfaceC587780Muj
    public final void LIZJ(Long l, String str, Throwable th) {
        synchronized (this.LIZ) {
            this.LIZIZ = true;
            Iterator<InterfaceC587780Muj> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(l, str, th);
            }
        }
    }

    @Override // X.InterfaceC587780Muj
    public final void LIZIZ(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
        synchronized (this.LIZ) {
            this.LIZIZ = true;
            Iterator<InterfaceC587780Muj> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(str, l, eCHybridConfigDTO, null);
            }
        }
    }
}
