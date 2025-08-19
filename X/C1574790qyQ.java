package X;

import android.content.Context;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_base.ILokiContextHolder;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0qyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574790qyQ implements ILokiContextHolder {
    public Context LIZ;
    public C1574940qyf LIZIZ;
    public C1519400pX5 LIZJ;
    public C1574470qxu LIZLLL;
    public InterfaceC1574150qxO LJ;
    public C1574750qyM LJFF;
    public String LJI;
    public C1525440pgp LJII;
    public C1553790qQY LJIIJ;
    public IHostResourceLoadDepend LJIIJJI;
    public boolean LJIIL;
    public List<Object> LJIILIIL;
    public C1574080qxH LJIILL;
    public InterfaceC1559530qZo LJIILLIIL;
    public Map<String, ? extends List<String>> LJIJ;
    public final ComponentLifecycleWrapper LJIIIIZZ = new ComponentLifecycleWrapper();
    public final Map<String, InterfaceC1519340pWz> LJIIIZ = new ConcurrentHashMap();
    public final C1574240qxX LJIILJJIL = new C1574240qxX();
    public final List<? extends Object> LJIIZILJ = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final Map<String, InterfaceC1519340pWz> LIZ() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final Map<String, List<String>> LIZIZ() {
        return this.LJIJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final boolean LIZJ() {
        return this.LJIIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1553790qQY LIZLLL() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574240qxX LJ() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574750qyM LJFF() {
        return this.LJFF;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final String LJI() {
        return this.LJI;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final InterfaceC1574150qxO LJII() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final ComponentLifecycleWrapper LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1525440pgp LJIIIZ() {
        return this.LJII;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1519400pX5 LJIIJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574080qxH LJIIJJI() {
        return this.LJIILL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final InterfaceC1559530qZo LJIIL() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574470qxu getContainerInfo() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final C1574940qyf getData() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final IHostResourceLoadDepend getHostResourceLoadDepend() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.ies.android.loki_base.ILokiContextHolder
    public final List<Object> getLynxBehaviors() {
        return this.LJIIZILJ;
    }
}
