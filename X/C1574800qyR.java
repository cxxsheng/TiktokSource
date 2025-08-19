package X;

import android.content.Context;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574800qyR {
    public IHostResourceLoadDepend LIZ;
    public InterfaceC1559530qZo LIZIZ;
    public Map<String, ? extends List<String>> LIZJ;
    public final Context LIZLLL;
    public final ILokiBus LJ;
    public final LokiComponentData LJFF;
    public final C1565490qjQ LJI;
    public final C1574470qxu LJII;
    public final InterfaceC1574150qxO LJIIIIZZ;
    public final C1525440pgp LJIIIZ;
    public final ILokiComponentLifeCycle LJIIJ;
    public final Map<String, Object> LJIIJJI;
    public final String LJIIL;
    public final C1574080qxH LJIILIIL;
    public final List<Object> LJIILJJIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1574800qyR) {
            return CheckNpe.checkEqual(((C1574800qyR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentPackage:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1574800qyR(Context context, ILokiBus iLokiBus, LokiComponentData componentData, C1565490qjQ c1565490qjQ, C1574470qxu c1574470qxu, C21506918zQ c21506918zQ, C1525440pgp c1525440pgp, C21504518z2 c21504518z2, Map map, C1574080qxH componentConfig, List lynxBehavior) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        Intrinsics.checkNotNullParameter(lynxBehavior, "lynxBehavior");
        this.LIZLLL = context;
        this.LJ = iLokiBus;
        this.LJFF = componentData;
        this.LJI = c1565490qjQ;
        this.LJII = c1574470qxu;
        this.LJIIIIZZ = c21506918zQ;
        this.LJIIIZ = c1525440pgp;
        this.LJIIJ = c21504518z2;
        this.LJIIJJI = map;
        this.LJIIL = null;
        this.LJIILIIL = componentConfig;
        this.LJIILJJIL = lynxBehavior;
    }
}
