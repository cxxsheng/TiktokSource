package X;

import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16RF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16RF implements C16RO {
    public final CopyOnWriteArrayList<C16RY> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C16RX> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<InterfaceC20814116Qe> LIZJ = new CopyOnWriteArrayList<>();
    public Boolean LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;

    @Override // X.C16RO
    public final void LIZLLL(C16RX callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.remove(callback);
    }

    @Override // X.C16RO
    public final void LIZ(String str) {
        Iterator<InterfaceC20814116Qe> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onLoadSuccess(str);
        }
    }

    @Override // X.C16RO
    public final void LIZIZ(C16RX callback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Intrinsics.areEqual(this.LIZLLL, Boolean.TRUE)) {
            Log.d("DRSM", "add but has done first card Load,just notify");
            Boolean bool = this.LJ;
            boolean zBooleanValue2 = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean bool2 = this.LJFF;
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            }
            callback.LIZ(zBooleanValue, zBooleanValue2);
            return;
        }
        this.LIZIZ.addIfAbsent(callback);
    }

    @Override // X.C16RO
    public final void LIZJ(boolean z, AbsDitoBaseLynxView<C20806916Nk> absDitoBaseLynxView, Throwable th) {
        Intrinsics.checkNotNullParameter(absDitoBaseLynxView, "absDitoBaseLynxView");
        if (C16GN.LJ(absDitoBaseLynxView)) {
            this.LIZLLL = Boolean.TRUE;
            Iterator<C16RX> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(false, z);
            }
        }
        Iterator<C16RY> it2 = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
    }

    @Override // X.C16RO
    public final void LJ(boolean z, boolean z2, AbsDitoBaseLynxView<C20806916Nk> absDitoBaseLynxView) {
        Intrinsics.checkNotNullParameter(absDitoBaseLynxView, "absDitoBaseLynxView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify renderFinish,listeners size:");
        sb.append(this.LIZ.size());
        Log.d("DRSM", StringBuilderCache.release(sb));
        if (C16GN.LJ(absDitoBaseLynxView)) {
            this.LIZLLL = Boolean.TRUE;
            this.LJ = Boolean.valueOf(z);
            this.LJFF = Boolean.valueOf(z2);
            Iterator<C16RX> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(z, z2);
            }
        }
        Iterator<C16RY> it2 = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
    }
}
