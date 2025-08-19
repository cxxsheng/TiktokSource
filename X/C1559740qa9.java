package X;

import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.IESGurdUpdatePriority;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qa9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559740qa9 {
    public boolean LIZ;
    public boolean LIZIZ;
    public GeckoUpdateListener LIZJ;
    public final C1557600qWh LIZLLL;
    public final Map<String, Boolean> LJ;
    public final String LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final IESGurdUpdatePriority LJIIJ;
    public final Function1<C1557600qWh, Unit> LJIIJJI;
    public final Function1<C347501Gk, Unit> LJIIL;
    public final boolean LJIILIIL;
    public final Map<String, String> LJIILJJIL;

    public final void LIZ(String str) {
        if (this.LJIIJJI == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF);
        sb.append('-');
        sb.append(this.LJI);
        sb.append(" update failed: ");
        sb.append(str);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        C1557600qWh c1557600qWh = this.LIZLLL;
        if (c1557600qWh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        c1557600qWh.getClass();
        C1557600qWh c1557600qWh2 = this.LIZLLL;
        if (c1557600qWh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        c1557600qWh2.getClass();
        Function1<C1557600qWh, Unit> function1 = this.LJIIJJI;
        if (function1 == null) {
            Intrinsics.throwNpe();
        }
        C1557600qWh c1557600qWh3 = this.LIZLLL;
        if (c1557600qWh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        function1.invoke(c1557600qWh3);
    }

    public final void LIZIZ(String str, String str2) {
        if (this.LJIIJJI == null) {
            return;
        }
        LIZJ(str, new C404600Fmx(false, 0L, str2));
    }

    public final void LIZJ(String str, C404600Fmx c404600Fmx) {
        Map<String, Boolean> map = this.LJ;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelFinish");
        }
        Object obj = ((LinkedHashMap) map).get(str);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateFinish repeat: ");
            sb.append(str);
            sb.append(", ");
            C1557600qWh c1557600qWh = this.LIZLLL;
            if (c1557600qWh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("result");
            }
            sb.append(((LinkedHashMap) c1557600qWh.LIZ).get(str));
            GeckoLogger.LJFF(StringBuilderCache.release(sb));
            return;
        }
        Map<String, Boolean> map2 = this.LJ;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelFinish");
        }
        map2.put(str, bool);
        if (!c404600Fmx.LIZ) {
            C1557600qWh c1557600qWh2 = this.LIZLLL;
            if (c1557600qWh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("result");
            }
            c1557600qWh2.getClass();
        }
        C1557600qWh c1557600qWh3 = this.LIZLLL;
        if (c1557600qWh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        c1557600qWh3.getClass();
        C1557600qWh c1557600qWh4 = this.LIZLLL;
        if (c1557600qWh4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        c1557600qWh4.getClass();
        C1557600qWh c1557600qWh5 = this.LIZLLL;
        if (c1557600qWh5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        c1557600qWh5.LIZ.put(str, c404600Fmx);
        Map<String, Boolean> map3 = this.LJ;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelFinish");
        }
        Iterator it = ((LinkedHashMap) map3).entrySet().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return;
            }
        }
        Function1<C1557600qWh, Unit> function1 = this.LJIIJJI;
        if (function1 == null) {
            Intrinsics.throwNpe();
        }
        C1557600qWh c1557600qWh6 = this.LIZLLL;
        if (c1557600qWh6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
        }
        function1.invoke(c1557600qWh6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1559740qa9(String str, String str2, List list, String str3, boolean z, IESGurdUpdatePriority iESGurdUpdatePriority, Function1 function1, boolean z2, int i) {
        str2 = (i & 2) != 0 ? null : str2;
        list = (i & 4) != 0 ? null : list;
        str3 = (i & 8) != 0 ? null : str3;
        z = (i & 16) != 0 ? false : z;
        iESGurdUpdatePriority = (i & 32) != 0 ? IESGurdUpdatePriority.MIDDLE : iESGurdUpdatePriority;
        function1 = (i & 64) != 0 ? null : function1;
        z2 = (i & 256) != 0 ? true : z2;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = list;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = z;
        this.LJIIJ = iESGurdUpdatePriority;
        this.LJIIJJI = function1;
        this.LJIIL = null;
        this.LJIILIIL = z2;
        this.LJIILJJIL = null;
        this.LIZ = true;
        this.LIZIZ = true;
        if (function1 != null) {
            this.LIZLLL = new C1557600qWh();
            this.LJ = new LinkedHashMap();
            if (list != null) {
                for (Object obj : list) {
                    Map<String, Boolean> map = this.LJ;
                    if (map == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("channelFinish");
                    }
                    map.put(obj, Boolean.FALSE);
                }
            }
        }
    }
}
