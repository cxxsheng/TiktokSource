package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329450Cp2 {
    public final InterfaceC329490Cp6 LIZ;
    public final HashSet<InterfaceC329520Cp9> LIZIZ;

    public C329450Cp2() {
        this(null);
    }

    public C329450Cp2(InterfaceC329490Cp6 interfaceC329490Cp6) {
        this.LIZ = interfaceC329490Cp6;
        this.LIZIZ = new HashSet<>();
    }

    public final void LIZ(InterfaceC329520Cp9 collisionMember) {
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(collisionMember, "collisionMember");
        if (this.LIZ != null) {
            return;
        }
        HashSet<InterfaceC329520Cp9> hashSet = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC329520Cp9> it = hashSet.iterator();
        while (it.hasNext()) {
            InterfaceC329520Cp9 next = it.next();
            if (!Intrinsics.areEqual(next, collisionMember)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC329520Cp9 interfaceC329520Cp9 = (InterfaceC329520Cp9) it2.next();
            if (!interfaceC329520Cp9.LIZJ()) {
                interfaceC329520Cp9.LIZ();
            }
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.toggleLiveAudio(false);
        }
    }

    public final void LIZIZ(InterfaceC329520Cp9 collisionMember) {
        Intrinsics.checkNotNullParameter(collisionMember, "collisionMember");
        if (this.LIZ != null) {
            return;
        }
        HashSet<InterfaceC329520Cp9> hashSet = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC329520Cp9> it = hashSet.iterator();
        while (it.hasNext()) {
            InterfaceC329520Cp9 next = it.next();
            if (!Intrinsics.areEqual(next, collisionMember)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC329520Cp9 interfaceC329520Cp9 = (InterfaceC329520Cp9) it2.next();
            if (interfaceC329520Cp9.isPlaying() && !interfaceC329520Cp9.LIZJ()) {
                interfaceC329520Cp9.LIZ();
            }
        }
    }

    public final void LIZJ(InterfaceC329520Cp9 collisionMember) {
        Intrinsics.checkNotNullParameter(collisionMember, "collisionMember");
        if (this.LIZ != null) {
            return;
        }
        HashSet<InterfaceC329520Cp9> hashSet = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC329520Cp9> it = hashSet.iterator();
        while (it.hasNext()) {
            InterfaceC329520Cp9 next = it.next();
            if (!Intrinsics.areEqual(next, collisionMember)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC329520Cp9 interfaceC329520Cp9 = (InterfaceC329520Cp9) it2.next();
            if (interfaceC329520Cp9.isPlaying()) {
                interfaceC329520Cp9.LIZIZ();
            }
        }
    }
}
