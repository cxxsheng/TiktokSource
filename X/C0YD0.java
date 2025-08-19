package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YD0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YD0 {
    public DynamicPatch LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public ItemMobParam LIZLLL;
    public WeakReference<View> LJ;
    public final Set<WeakReference<View>> LJFF;
    public WeakReference<InterfaceC872110Y3a> LJI;
    public Integer LJII;
    public final List<Integer> LJIIIIZZ;
    public final Map<Integer, Integer> LJIIIZ;
    public AbstractC1023460cdB<?, ?> LJIIJ;
    public C875950YHu LJIIJJI;
    public int LJIIL;
    public WeakReference<InterfaceC873680Y9b> LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public final Map<String, Object> LJIILLIIL;
    public WeakReference<View> LJIIZILJ;
    public Integer LJIJ;
    public String LJIJI;
    public InterfaceC873380Y7x LJIJJ;
    public InterfaceC872170Y3g LJIJJLI;

    public final Set<WeakReference<View>> LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJIILJJIL;
    }

    public final DynamicPatch LIZJ() {
        return this.LIZ;
    }

    public final ItemMobParam LIZLLL() {
        return this.LIZLLL;
    }

    public final C875950YHu LJ() {
        return this.LJIIJJI;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LJIIL;
    }

    public final WeakReference<View> LJIIIIZZ() {
        return this.LJ;
    }

    public final void LJIIIZ(WeakReference<InterfaceC873680Y9b> weakReference) {
        this.LJIILIIL = weakReference;
        LJIIJ(this.LJII, weakReference);
    }

    public C0YD0(DynamicPatch dynamicPatch) {
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        this.LIZ = dynamicPatch;
        this.LJFF = new LinkedHashSet();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIL = -1;
        new LinkedHashSet();
        this.LJIILJJIL = -1;
        this.LJIILLIIL = new LinkedHashMap();
    }

    public static void LJIIJ(Integer num, WeakReference weakReference) {
        InterfaceC873680Y9b interfaceC873680Y9b;
        if (num != null) {
            num.intValue();
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(num.intValue());
            if (c0yd0LIZIZ != null) {
                InterfaceC873680Y9b interfaceC873680Y9b2 = null;
                if (weakReference != null) {
                    interfaceC873680Y9b = (InterfaceC873680Y9b) weakReference.get();
                } else {
                    interfaceC873680Y9b = null;
                }
                WeakReference<InterfaceC873680Y9b> weakReference2 = c0yd0LIZIZ.LJIILIIL;
                if (weakReference2 != null) {
                    interfaceC873680Y9b2 = weakReference2.get();
                }
                if ((interfaceC873680Y9b instanceof C0YD3) && interfaceC873680Y9b2 != null) {
                    ((C0YD3) interfaceC873680Y9b).setParent(interfaceC873680Y9b2);
                }
            }
        }
    }
}
