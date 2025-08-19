package X;

import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0txl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689700txl extends DPlayBaseProvider implements InterfaceC1689510txS, InterfaceC1689710txm {
    public final CopyOnWriteArraySet<InterfaceC1689720txn> k;
    public final CopyOnWriteArraySet<InterfaceC1689710txm> l;

    @Override // X.InterfaceC1689710txm
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJIJJ() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIIJZLJL() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIIZ() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIJLIJ() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean LJJIZ() {
        return true;
    }

    @Override // X.InterfaceC1689510txS
    public final C1689700txl LJLI() {
        return this;
    }

    @Override // X.InterfaceC1689710txm
    public final boolean canUseSimReport() {
        return true;
    }

    @Override // X.InterfaceC1689710txm
    public final EventPlayType LJJIJIIJI() {
        return EventPlayType.VIDEO;
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJLIIJ() {
        LJJIFFI();
    }

    @Override // X.InterfaceC1689710txm
    public final BusinessType businessType() {
        this.a.getClass();
        return BusinessType.DEFAULT;
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJIFFI() {
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().LJJIIZ();
        }
        this.k.clear();
        this.l.clear();
        LJJJLZIJ().getConfigSetter().clearSdkReporterListener(this);
    }

    @Override // X.InterfaceC1689510txS
    public final void LLJI(InterfaceC1689720txn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k.remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689700txl(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.k = new CopyOnWriteArraySet<>();
        this.l = new CopyOnWriteArraySet<>();
    }

    @Override // X.InterfaceC1689510txS
    public final void LJJJJJ(C20058813Tr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l.remove(listener);
        LJJJLZIJ().getConfigSetter().clearSdkReporterListener(this);
    }

    @Override // X.InterfaceC1689510txS
    public final void LJJJZ(InterfaceC1689720txn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.k.contains(listener)) {
            return;
        }
        this.k.add(listener);
    }

    public final void LJJLIIIJILLIZJL(HashMap<String, Object> map) {
        map.put("oplayer_scene", this.a.LIZ.getValue());
        map.put("sub_oplayer_scene", this.a.LJIIJ.LJIIIZ);
    }

    @Override // X.InterfaceC1689510txS
    public final void LLFII(C20058813Tr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.l.contains(listener)) {
            this.l.add(listener);
        }
        LJJJLZIJ().getConfigSetter().setSdkReporterListener(this);
    }

    @Override // X.InterfaceC1689510txS
    public final void LLILLIZIL(C20120613hJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJJZ(listener);
        LJJJLZIJ().getConfigSetter().setSdkReporterListener(this);
    }

    @Override // X.InterfaceC1689710txm
    public final HashMap<String, Object> onReportPlayResponse(String str) {
        HashMap<String, Object> mapOnReportPlayResponse;
        HashMap<String, Object> map = new HashMap<>();
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1689720txn next = it.next();
            if (next.LJIJJ()) {
                next.LJJIJIL(map);
            }
        }
        Iterator<InterfaceC1689710txm> it2 = this.l.iterator();
        while (it2.hasNext()) {
            InterfaceC1689710txm next2 = it2.next();
            if (next2.LJIJJ() && (mapOnReportPlayResponse = next2.onReportPlayResponse(str)) != null) {
                map.putAll(mapOnReportPlayResponse);
            }
        }
        LJJLIIIJILLIZJL(map);
        return map;
    }

    @Override // X.InterfaceC1689710txm
    public final HashMap<String, Object> onReportPreparePlay(String str) {
        HashMap<String, Object> mapOnReportPreparePlay;
        HashMap<String, Object> map = new HashMap<>();
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1689720txn next = it.next();
            if (next.LJFF()) {
                next.LJJIJIIJIL(map);
            }
        }
        Iterator<InterfaceC1689710txm> it2 = this.l.iterator();
        while (it2.hasNext()) {
            InterfaceC1689710txm next2 = it2.next();
            if (next2.LJFF() && (mapOnReportPreparePlay = next2.onReportPreparePlay(str)) != null) {
                map.putAll(mapOnReportPreparePlay);
            }
        }
        LJJLIIIJILLIZJL(map);
        return map;
    }

    @Override // X.InterfaceC1689710txm
    public final HashMap<String, Object> LJJIJIIJIL(String str, JSONObject jSONObject) {
        HashMap<String, Object> mapLJJIJIIJIL;
        HashMap<String, Object> map = new HashMap<>();
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1689720txn next = it.next();
            if (next.LJJIIJZLJL()) {
                next.LJJIJL(str, map, jSONObject);
            }
        }
        Iterator<InterfaceC1689710txm> it2 = this.l.iterator();
        while (it2.hasNext()) {
            InterfaceC1689710txm next2 = it2.next();
            if (next2.LJJIIJZLJL() && (mapLJJIJIIJIL = next2.LJJIJIIJIL(str, jSONObject)) != null) {
                map.putAll(mapLJJIJIIJIL);
            }
        }
        LJJLIIIJILLIZJL(map);
        return map;
    }

    @Override // X.InterfaceC1689710txm
    public final HashMap<String, Object> LJJJI(String str, boolean z) {
        HashMap<String, Object> mapLJJJI;
        HashMap<String, Object> map = new HashMap<>();
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1689720txn next = it.next();
            if (next.LIZJ()) {
                next.LJJIJIIJI(str, map, z);
            }
        }
        Iterator<InterfaceC1689710txm> it2 = this.l.iterator();
        while (it2.hasNext()) {
            InterfaceC1689710txm next2 = it2.next();
            if (next2.LIZJ() && (mapLJJJI = next2.LJJJI(str, z)) != null) {
                map.putAll(mapLJJJI);
            }
        }
        LJJLIIIJILLIZJL(map);
        return map;
    }

    @Override // X.InterfaceC1689710txm
    public final HashMap onReportPlayFailed(int i, String str) {
        HashMap mapOnReportPlayFailed;
        HashMap<String, Object> map = new HashMap<>();
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1689720txn next = it.next();
            if (next.LJJIII()) {
                next.LJJIJ(str, map);
            }
        }
        Iterator<InterfaceC1689710txm> it2 = this.l.iterator();
        while (it2.hasNext()) {
            InterfaceC1689710txm next2 = it2.next();
            if (next2.LJJIII() && (mapOnReportPlayFailed = next2.onReportPlayFailed(i, str)) != null) {
                map.putAll(mapOnReportPlayFailed);
            }
        }
        LJJLIIIJILLIZJL(map);
        return map;
    }

    @Override // X.InterfaceC1689710txm
    public final HashMap<String, Object> onReportVideoBuffering(String str, boolean z) {
        HashMap<String, Object> mapOnReportVideoBuffering;
        HashMap<String, Object> map = new HashMap<>();
        Iterator<InterfaceC1689720txn> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1689720txn next = it.next();
            if (next.LJ()) {
                next.LJJIIZI(str, map);
            }
        }
        Iterator<InterfaceC1689710txm> it2 = this.l.iterator();
        while (it2.hasNext()) {
            InterfaceC1689710txm next2 = it2.next();
            if (next2.LJ() && (mapOnReportVideoBuffering = next2.onReportVideoBuffering(str, z)) != null) {
                map.putAll(mapOnReportVideoBuffering);
            }
        }
        LJJLIIIJILLIZJL(map);
        return map;
    }
}
