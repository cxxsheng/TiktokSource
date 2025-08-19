package androidx.compose.runtime.saveable;

import X.C02D6;
import X.C0F5S;
import X.C0F5X;
import X.C0FAC;
import X.C0FAH;
import X.C1IOV;
import X.C385290Ewu;
import X.C385940Exx;
import X.InterfaceC388110F3m;
import X.InterfaceC595802Dx;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS77S0301000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class SaveableStateHolderImpl implements InterfaceC388110F3m {
    public static final C0FAH LIZLLL = new C0FAH((SaveableStateHolderImpl$Companion$Saver$1) new Function2<InterfaceC595802Dx, SaveableStateHolderImpl, Map<Object, Map<String, ? extends List<? extends Object>>>>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Map<Object, Map<String, ? extends List<? extends Object>>> invoke(InterfaceC595802Dx interfaceC595802Dx, SaveableStateHolderImpl saveableStateHolderImpl) {
            SaveableStateHolderImpl saveableStateHolderImpl2 = saveableStateHolderImpl;
            Map<Object, Map<String, List<Object>>> mutableMap = MapsKt__MapsKt.toMutableMap(saveableStateHolderImpl2.LIZ);
            Iterator it = ((LinkedHashMap) saveableStateHolderImpl2.LIZIZ).values().iterator();
            while (it.hasNext()) {
                ((SaveableStateHolderImpl.RegistryHolder) it.next()).LIZ(mutableMap);
            }
            if (mutableMap.isEmpty()) {
                return null;
            }
            return mutableMap;
        }
    }, AFLambdaS360S0000000_8.get$arr$(54));
    public final Map<Object, Map<String, List<Object>>> LIZ;
    public final Map<Object, RegistryHolder> LIZIZ;
    public C0FAC LIZJ;

    public SaveableStateHolderImpl() {
        this(0);
    }

    public SaveableStateHolderImpl(Map<Object, Map<String, List<Object>>> map) {
        this.LIZ = map;
        this.LIZIZ = new LinkedHashMap();
    }

    public final class RegistryHolder {
        public final Object LIZ;
        public boolean LIZIZ = true;
        public final C02D6 LIZJ;

        public final void LIZ(Map<Object, Map<String, List<Object>>> map) {
            if (this.LIZIZ) {
                Map<String, List<Object>> mapLJFF = this.LIZJ.LJFF();
                if (mapLJFF.isEmpty()) {
                    map.remove(this.LIZ);
                } else {
                    map.put(this.LIZ, mapLJFF);
                }
            }
        }

        public RegistryHolder(SaveableStateHolderImpl saveableStateHolderImpl, Object obj) {
            this.LIZ = obj;
            Map<String, List<Object>> map = saveableStateHolderImpl.LIZ.get(obj);
            ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(saveableStateHolderImpl, 50);
            C385940Exx c385940Exx = SaveableStateRegistryKt.LIZ;
            this.LIZJ = new C02D6(map, aLambdaS892S0100000_8);
        }
    }

    public /* synthetic */ SaveableStateHolderImpl(int i) {
        this(new LinkedHashMap());
    }

    @Override // X.InterfaceC388110F3m
    public final void LIZIZ(Object obj) {
        RegistryHolder registryHolder = (RegistryHolder) ((LinkedHashMap) this.LIZIZ).get(obj);
        if (registryHolder != null) {
            registryHolder.LIZIZ = false;
        } else {
            this.LIZ.remove(obj);
        }
    }

    @Override // X.InterfaceC388110F3m
    public final void LJ(Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1198538093);
        composerImplLJIJJLI.LJIILJJIL(444418301);
        composerImplLJIJJLI.LJJIFFI(obj);
        composerImplLJIJJLI.LJIILJJIL(-492369756);
        Object objLJII = composerImplLJIJJLI.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            C0FAC c0fac = this.LIZJ;
            if (c0fac != null && !c0fac.LIZ(obj)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Type of the key ");
                sb.append(obj);
                sb.append(" is not supported. On Android you can only use types which can be stored inside the Bundle.");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            objLJII = new RegistryHolder(this, obj);
            composerImplLJIJJLI.LJIILIIL(objLJII);
        }
        composerImplLJIJJLI.LJJJJ(false);
        RegistryHolder registryHolder = (RegistryHolder) objLJII;
        CompositionLocalKt.LIZ(SaveableStateRegistryKt.LIZ.LIZIZ(registryHolder.LIZJ), function2, composerImplLJIJJLI, i & 112);
        C385290Ewu.LIZIZ(Unit.INSTANCE, new ALambdaS231S0300000_8(this, obj, registryHolder, 9), composerImplLJIJJLI);
        composerImplLJIJJLI.LJI();
        composerImplLJIJJLI.LJJJJ(false);
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS77S0301000_8(this, (SaveableStateHolderImpl) obj, (Object) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, 2);
        }
    }
}
