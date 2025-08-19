package X;

import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611360Nrf extends AbstractC608170NmW {
    public final List<InterfaceC611420Nrl> LIZ = new ArrayList();
    public final C611450Nro LIZIZ = new C611640Ns7() { // from class: X.0Nro
        @Override // X.InterfaceC611610Ns4
        public final void LIZLLL(AbstractC611490Nrs playable) {
            InterfaceC611420Nrl interfaceC611420Nrl;
            WindowPlayAbleType windowPlayAbleTypeLJLJJLL;
            Intrinsics.checkNotNullParameter(playable, "playable");
            C611360Nrf c611360Nrf = this.LIZ;
            WindowPlayAbleType windowPlayAbleType = WindowPlayAbleType.VIDEO;
            Iterator it = ((ArrayList) c611360Nrf.LIZ).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), playable)) {
                    if (i == -1) {
                        return;
                    }
                    do {
                        i++;
                        if (i >= ((ArrayList) c611360Nrf.LIZ).size()) {
                            return;
                        }
                        interfaceC611420Nrl = (InterfaceC611420Nrl) CollectionsKt___CollectionsKt.getOrNull(c611360Nrf.LIZ, i);
                        if (interfaceC611420Nrl != null) {
                            windowPlayAbleTypeLJLJJLL = interfaceC611420Nrl.LJLJJLL();
                        } else {
                            windowPlayAbleTypeLJLJJLL = null;
                        }
                    } while (windowPlayAbleTypeLJLJJLL != windowPlayAbleType);
                    if (interfaceC611420Nrl == null) {
                        return;
                    }
                    interfaceC611420Nrl.LIZLLL();
                    return;
                }
                i++;
            }
        }
    };
    public final Map<WindowPlayAbleType, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(WindowPlayAbleType.VIDEO, 1), TuplesKt.to(WindowPlayAbleType.OTHER, Integer.valueOf(UserPublishActiveness.INVALID_VALUE)));
    public final Map<WindowPlayAbleType, Integer> LIZLLL;

    @Override // X.AbstractC608170NmW
    public final void LIZJ() {
        LJFF();
    }

    @Override // X.AbstractC608170NmW
    public final List<InterfaceC611420Nrl> LIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZ);
    }

    @Override // X.AbstractC608170NmW
    public final void LIZIZ() {
        Iterator<InterfaceC611420Nrl> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().pausePlay();
        }
    }

    @Override // X.AbstractC608170NmW
    public final boolean LIZLLL() {
        boolean z = false;
        for (InterfaceC611420Nrl interfaceC611420Nrl : this.LIZ) {
            if (!interfaceC611420Nrl.s() && !z) {
                z = false;
            } else {
                z = true;
            }
            if (interfaceC611420Nrl.s()) {
                interfaceC611420Nrl.resumePlay();
            } else if (interfaceC611420Nrl.LJLJJLL() != WindowPlayAbleType.VIDEO) {
                interfaceC611420Nrl.LIZLLL();
            }
        }
        return z;
    }

    @Override // X.AbstractC608170NmW
    public final void LJFF() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC611420Nrl interfaceC611420Nrl = (InterfaceC611420Nrl) it.next();
            interfaceC611420Nrl.stopPlay();
            interfaceC611420Nrl.g0(null);
        }
        ((ArrayList) this.LIZ).clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nro] */
    public C611360Nrf() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (WindowPlayAbleType windowPlayAbleType : WindowPlayAbleType.values()) {
            linkedHashMap.put(windowPlayAbleType, 0);
        }
        this.LIZLLL = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC608170NmW
    public final void LJ(List<? extends InterfaceC611420Nrl> playableList, List<? extends InterfaceC611420Nrl> excludedPlayableList) {
        Intrinsics.checkNotNullParameter(playableList, "playableList");
        Intrinsics.checkNotNullParameter(excludedPlayableList, "excludedPlayableList");
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZ).addAll(playableList);
        Iterator it = ((LinkedHashMap) this.LIZLLL).keySet().iterator();
        while (it.hasNext()) {
            this.LIZLLL.put(it.next(), 0);
        }
        for (InterfaceC611420Nrl interfaceC611420Nrl : excludedPlayableList) {
            if (interfaceC611420Nrl.isPlaying()) {
                this.LIZLLL.put(interfaceC611420Nrl.LJLJJLL(), Integer.valueOf(C337620D5h.LJI((Integer) ((LinkedHashMap) this.LIZLLL).get(interfaceC611420Nrl.LJLJJLL())) + 1));
            }
        }
        Iterator<T> it2 = excludedPlayableList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC611420Nrl) it2.next()).g0(this.LIZIZ);
        }
        for (InterfaceC611420Nrl interfaceC611420Nrl2 : playableList) {
            interfaceC611420Nrl2.g0(this.LIZIZ);
            if (!excludedPlayableList.contains(interfaceC611420Nrl2) && !interfaceC611420Nrl2.isPlaying()) {
                WindowPlayAbleType windowPlayAbleTypeLJLJJLL = interfaceC611420Nrl2.LJLJJLL();
                int iLJI = C337620D5h.LJI(this.LIZJ.get(windowPlayAbleTypeLJLJJLL));
                if (C337620D5h.LJI((Integer) ((LinkedHashMap) this.LIZLLL).get(windowPlayAbleTypeLJLJJLL)) < iLJI) {
                    this.LIZLLL.put(windowPlayAbleTypeLJLJJLL, Integer.valueOf(iLJI + 1));
                    interfaceC611420Nrl2.LIZLLL();
                }
            }
        }
    }
}
