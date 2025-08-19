package X;

import android.content.Context;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_base.ILokiContextHolder;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0qyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574830qyU implements ILokiContextHolder {
    public Context LIZ;
    public IHostResourceLoadDepend LIZLLL;
    public C1574080qxH LJFF;
    public InterfaceC1559530qZo LJI;
    public Map<String, ? extends List<String>> LJIIIIZZ;
    public final C1519400pX5 LJIIIZ;
    public final C1574470qxu LJIIJ;
    public final InterfaceC1574150qxO LJIIJJI;
    public final C1574750qyM LJIIL;
    public final String LJIILIIL;
    public final C1525440pgp LJIILJJIL;
    public final C1553790qQY LJIILL;
    public final C1574940qyf LJIILLIIL;
    public final ComponentLifecycleWrapper LIZIZ = new ComponentLifecycleWrapper();
    public final Map<String, InterfaceC1519340pWz> LIZJ = new ConcurrentHashMap();
    public final C1574240qxX LJ = new C1574240qxX();
    public List<? extends Object> LJII = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final Map<String, InterfaceC1519340pWz> LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final Map<String, List<String>> LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1553790qQY LIZLLL() {
        return this.LJIILL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574240qxX LJ() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574750qyM LJFF() {
        return this.LJIIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final String LJI() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final InterfaceC1574150qxO LJII() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final ComponentLifecycleWrapper LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1525440pgp LJIIIZ() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1519400pX5 LJIIJ() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574080qxH LJIIJJI() {
        return this.LJFF;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final InterfaceC1559530qZo LJIIL() {
        return this.LJI;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574470qxu getContainerInfo() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574940qyf getData() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final IHostResourceLoadDepend getHostResourceLoadDepend() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final List<Object> getLynxBehaviors() {
        return this.LJII;
    }

    public C1574830qyU(C1519400pX5 c1519400pX5, C1574470qxu c1574470qxu, InterfaceC1574150qxO interfaceC1574150qxO, C1574750qyM c1574750qyM, String str, C1525440pgp c1525440pgp, C1553790qQY c1553790qQY, C1574940qyf c1574940qyf) {
        this.LJIIIZ = c1519400pX5;
        this.LJIIJ = c1574470qxu;
        this.LJIIJJI = interfaceC1574150qxO;
        this.LJIIL = c1574750qyM;
        this.LJIILIIL = str;
        this.LJIILJJIL = c1525440pgp;
        this.LJIILL = c1553790qQY;
        this.LJIILLIIL = c1574940qyf;
    }
}
