package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104E {
    public final Object LIZ = new Object();
    public final List<C100K> LIZIZ;
    public volatile boolean LIZJ;
    public final MutableLiveData<List<C100K>> LIZLLL;

    public final List<C100K> LIZLLL() {
        List<C100K> list;
        synchronized (this.LIZ) {
            list = this.LIZIZ;
        }
        return list;
    }

    public final void LJ() {
        if (!this.LIZJ) {
            return;
        }
        RecUserUtilsKt.LIZ(this.LIZLLL, this.LIZIZ);
    }

    public final int LJI() {
        int size;
        synchronized (this.LIZ) {
            size = ((ArrayList) this.LIZIZ).size();
        }
        return size;
    }

    public C104E() {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = true;
        this.LIZLLL = new MutableLiveData<>(arrayList);
    }

    public final C100K LIZJ() {
        synchronized (this.LIZ) {
            if (((ArrayList) this.LIZIZ).size() <= 0) {
                return null;
            }
            return (C100K) ((ArrayList) this.LIZIZ).get(0);
        }
    }

    public final void LJFF() {
        synchronized (this.LIZ) {
            if (((ArrayList) this.LIZIZ).size() <= 0) {
                return;
            }
            LJ();
        }
    }

    public final void LIZ(C100M item) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        synchronized (this.LIZ) {
            LIZIZ(item);
            if (!LIZIZ(item)) {
                ((ArrayList) this.LIZIZ).add(item);
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            LJ();
        }
    }

    public final boolean LIZIZ(C100K item) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        String id = item.id();
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.LIZ) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C100K) next).id(), id)) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        }
        return z;
    }
}
