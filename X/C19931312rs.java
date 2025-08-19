package X;

import bolts.Task;
import com.bytedance.keva.Keva;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19931312rs {
    public static final /* synthetic */ int LIZLLL = 0;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C19931612rv> LIZIZ = new ConcurrentHashMap<>();
    public boolean LIZJ;

    public final void LIZ() {
        Iterator<Map.Entry<String, C19931612rv>> it = this.LIZIZ.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().getValue().LIZ()) {
                z = true;
            }
        }
        this.LIZJ = z;
    }

    public final ConcurrentHashMap<String, String> LIZLLL() {
        if (this.LIZJ) {
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
            for (Map.Entry<String, C19931612rv> entry : this.LIZIZ.entrySet()) {
                if (entry.getValue().LIZ()) {
                    LJ(entry.getKey(), entry.getValue());
                }
            }
            LIZ();
            if (C19908812oF.LIZ) {
                System.currentTimeMillis();
            }
        }
        return this.LIZ;
    }

    public final String LIZJ(String str) {
        C19931612rv c19931612rv;
        if (str == null) {
            return null;
        }
        String str2 = this.LIZ.get(str);
        if (str2 == null && this.LIZJ && (c19931612rv = this.LIZIZ.get(str)) != null && c19931612rv.LIZ()) {
            String strLJ = LJ(str, c19931612rv);
            LIZ();
            return strLJ;
        }
        return str2;
    }

    public final void LJI(Object obj, String str) {
        String string;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        LJFF(str, string);
    }

    public final void LIZIZ(String str, C19931912ry c19931912ry) {
        C19931612rv c19931612rv = this.LIZIZ.get(str);
        if (c19931612rv == null) {
            c19931612rv = new C19931612rv();
            this.LIZIZ.put(str, c19931612rv);
        }
        c19931612rv.LIZIZ = c19931912ry;
        if (c19931612rv.LIZ()) {
            this.LIZJ = true;
        }
    }

    public final String LJ(String str, C19931612rv c19931612rv) {
        C19931512ru c19931512ru = C19931712rw.LIZ;
        String string = null;
        if (str != null) {
            Keva kevaLIZ = c19931512ru.LIZ();
            if (kevaLIZ != null) {
                string = kevaLIZ.getString(str, null);
            }
        } else {
            c19931512ru.getClass();
        }
        if (string != null && !c19931612rv.LIZ) {
            this.LIZ.put(str, string);
        }
        c19931612rv.LIZ = true;
        return string;
    }

    public final boolean LJFF(final String str, final String str2) {
        if (str == null || !(!Intrinsics.areEqual(this.LIZ.get(str), str2))) {
            return false;
        }
        if (str2 != null) {
            this.LIZ.put(str, str2);
        } else {
            this.LIZ.remove(str);
        }
        C19931612rv c19931612rv = this.LIZIZ.get(str);
        if (c19931612rv == null) {
            C19931612rv c19931612rv2 = new C19931612rv();
            c19931612rv2.LIZ = true;
            this.LIZIZ.put(str, c19931612rv2);
        } else {
            if (!c19931612rv.LIZ) {
                c19931612rv.LIZ = true;
                LIZ();
            }
            C19931912ry c19931912ry = c19931612rv.LIZIZ;
            if (c19931912ry != null && c19931912ry.LIZ && (c19931912ry.LIZIZ <= 0 || c19931612rv.LIZJ <= 0 || System.currentTimeMillis() - c19931612rv.LIZJ >= c19931912ry.LIZIZ)) {
                c19931612rv.LIZJ = System.currentTimeMillis();
                final C19931512ru c19931512ru = C19931712rw.LIZ;
                c19931512ru.getClass();
                Task.callInBackground(new Callable<Unit>() { // from class: X.12rt
                    @Override // java.util.concurrent.Callable
                    public final Unit call() {
                        if (str2 == null) {
                            Keva kevaLIZ = c19931512ru.LIZ();
                            if (kevaLIZ != null) {
                                kevaLIZ.erase(str);
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                        Keva kevaLIZ2 = c19931512ru.LIZ();
                        if (kevaLIZ2 != null) {
                            kevaLIZ2.storeString(str, str2);
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                });
            }
        }
        return true;
    }
}
