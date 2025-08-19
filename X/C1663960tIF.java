package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.IHorizonProvider;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663960tIF {
    public final Map<Integer, IHorizonProvider<?>> LIZ;
    public int LIZIZ;
    public final HorizonParams LIZJ;
    public final IHorizonProvider<?> LIZLLL;

    public final List<InterfaceC1661330tE0> LIZJ() {
        return this.LIZJ.LIZIZ().LJJIJ.LJFF;
    }

    public final IHorizonProvider<?> LIZIZ(int i) {
        IHorizonProvider<?> iHorizonProvider = (IHorizonProvider) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        if (iHorizonProvider == null) {
            return this.LIZLLL;
        }
        return iHorizonProvider;
    }

    public final int LIZ(int i, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        HorizonStruct horizonStruct = (HorizonStruct) ((ArrayList) items).get(i);
        int size = this.LIZ.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i2));
            Intrinsics.checkNotNull(obj);
            if (((InterfaceC1664060tIP) obj).LIZJ(horizonStruct, i, this.LIZJ)) {
                return i2;
            }
        }
        if (this.LIZLLL != null) {
            return 2147483646;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No HorizonProvider added that matches position=");
        sb.append(i);
        sb.append(" in holder manager, ");
        sb.append("provider's size: ");
        sb.append(this.LIZ.size());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public final HorizonPagerAdapter.Holder LJ(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        IHorizonProvider<?> iHorizonProviderLIZIZ = LIZIZ(i);
        if (iHorizonProviderLIZIZ != null) {
            HorizonPagerAdapter.Holder holderLJIIL = iHorizonProviderLIZIZ.LJIIL(parent, this.LIZJ);
            holderLJIIL.i = iHorizonProviderLIZIZ.LJIILIIL(holderLJIIL);
            Iterator it = ((ArrayList) LIZJ()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1661330tE0) it.next()).LJJIJ(holderLJIIL);
            }
            if (this.LIZJ.LIZIZ().LIZ) {
                InterfaceC1660870tDG interfaceC1660870tDGLIZIZ = iHorizonProviderLIZIZ.LIZIZ(holderLJIIL.j);
                holderLJIIL.h = interfaceC1660870tDGLIZIZ;
                Iterator it2 = ((ArrayList) LIZJ()).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1661330tE0) it2.next()).LJIIL(holderLJIIL, interfaceC1660870tDGLIZIZ);
                }
            }
            return holderLJIIL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No HorizonProvider added for ViewType ");
        sb.append(i);
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public final void LJFF(HorizonPagerAdapter.Holder holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IHorizonProvider<?> iHorizonProviderLIZIZ = LIZIZ(holder.d);
        if (iHorizonProviderLIZIZ != null) {
            iHorizonProviderLIZIZ.LJIIJ(holder, z);
            Iterator it = ((ArrayList) LIZJ()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1661330tE0) it.next()).LJJI(holder);
            }
            HorizonVHOwner horizonVHOwner = holder.j.LJ;
            LifecycleRegistry lifecycleRegistry = horizonVHOwner.a;
            if (lifecycleRegistry == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
            }
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            horizonVHOwner.a = new LifecycleRegistry(horizonVHOwner);
            LifecycleRegistry lifecycleRegistry2 = horizonVHOwner.a;
            if (lifecycleRegistry2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
            }
            lifecycleRegistry2.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.f);
        sb.append(" and viewType = ");
        sb.append(holder.d);
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1663960tIF(HorizonParams horizonParams, IHorizonProvider<?> iHorizonProvider, List<? extends IHorizonProvider<?>> providers) {
        Intrinsics.checkNotNullParameter(horizonParams, "horizonParams");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.LIZJ = horizonParams;
        this.LIZLLL = iHorizonProvider;
        this.LIZ = new LinkedHashMap();
        for (Object provider : providers) {
            Map<Integer, IHorizonProvider<?>> providers2 = this.LIZ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(providers2, "providers");
            int i = this.LIZIZ;
            this.LIZIZ = i + 1;
            if (i != 2147483646) {
                if (providers2.get(Integer.valueOf(i)) == null) {
                    providers2.put(Integer.valueOf(i), provider);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An HorizonProvider is already registered for the viewType = ");
                    sb.append(i);
                    sb.append(". ");
                    sb.append("Already registered HorizonProvider is ");
                    sb.append(providers2.get(Integer.valueOf(i)));
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                throw new IllegalArgumentException("The view type = 2147483646 is reserved for fallback holder provider (see setFallbackProvider() ). Please use another view type.");
            }
        }
    }

    public final void LIZLLL(HorizonPagerAdapter.Holder holder, List<? extends HorizonStruct> items, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(items, "items");
        IHorizonProvider<?> iHorizonProviderLIZIZ = LIZIZ(holder.d);
        if (iHorizonProviderLIZIZ != null) {
            LifecycleRegistry lifecycleRegistry = holder.j.LJ.a;
            if (lifecycleRegistry == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycle");
            }
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
            if (this.LIZJ.LIZIZ().LIZ && holder.h == null) {
                InterfaceC1660870tDG interfaceC1660870tDGLIZIZ = iHorizonProviderLIZIZ.LIZIZ(holder.j);
                if (interfaceC1660870tDGLIZIZ == null) {
                    interfaceC1660870tDGLIZIZ = new C1662350tFe(holder.j);
                }
                holder.h = interfaceC1660870tDGLIZIZ;
                Iterator it = ((ArrayList) LIZJ()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1661330tE0) it.next()).LJIIL(holder, interfaceC1660870tDGLIZIZ);
                }
            }
            iHorizonProviderLIZIZ.LJIIIZ(holder, (HorizonStruct) ((ArrayList) items).get(i), this.LIZJ);
            Iterator it2 = ((ArrayList) LIZJ()).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1661330tE0) it2.next()).LJIJJLI(holder);
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for item at position = ");
        sb.append(i);
        sb.append(" and viewType = ");
        sb.append(holder.d);
        throw new NullPointerException(StringBuilderCache.release(sb));
    }
}
