package X;

import com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService;
import com.bytedance.android.live.multilink.service.common.MultiLinkGlobalServiceWrapper;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0ogs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487030ogs implements InterfaceC1487050ogu {
    public final List<InterfaceC1487050ogu> LIZ;

    public C1487030ogs() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new InterfaceC1487050ogu() { // from class: X.0ogt
            @Override // X.InterfaceC1487050ogu
            public final void LIZ() {
            }

            @Override // X.InterfaceC1487050ogu
            public final void LIZJ() {
                LIZIZ();
            }

            @Override // X.InterfaceC1487050ogu
            public final void LIZIZ() {
                ServiceManager.registerService(IMultiLinkExternalService.class, new MultiLinkGlobalServiceWrapper());
            }
        });
    }

    @Override // X.InterfaceC1487050ogu
    public final void LIZ() {
        Iterator<InterfaceC1487050ogu> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC1487050ogu
    public final void LIZIZ() {
        Iterator<InterfaceC1487050ogu> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.InterfaceC1487050ogu
    public final void LIZJ() {
        Iterator<InterfaceC1487050ogu> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }
}
