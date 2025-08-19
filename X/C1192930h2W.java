package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192930h2W<T> {
    public ArrayList<T> LIZIZ;
    public boolean LIZLLL;
    public ArrayList<T> LIZ = new ArrayList<>();
    public final C1192940h2X<T> LIZJ = new C1192940h2X<>();

    public final ArrayList<T> LIZIZ() {
        if (this.LIZLLL) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new ArrayList<>(this.LIZ);
            }
            ArrayList<T> arrayList = this.LIZIZ;
            Intrinsics.checkNotNull(arrayList);
            return arrayList;
        }
        return this.LIZ;
    }

    public final void LIZ() {
        if (this.LIZLLL) {
            this.LIZLLL = false;
            ArrayList<T> arrayList = this.LIZIZ;
            if (arrayList != null) {
                Intrinsics.checkNotNull(arrayList);
                this.LIZ = arrayList;
                ArrayList<T> arrayList2 = this.LIZJ.LIZ;
                if (arrayList2 != null) {
                    arrayList2.clear();
                    this.LIZJ.LIZIZ = 0;
                } else {
                    "mAccess.mData == null".toString();
                    throw new IllegalStateException("mAccess.mData == null");
                }
            }
            this.LIZIZ = null;
            return;
        }
        "Iteration not started".toString();
        throw new IllegalStateException("Iteration not started");
    }

    public final C1192940h2X<T> LIZJ() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            this.LIZIZ = null;
            C1192940h2X<T> c1192940h2X = this.LIZJ;
            ArrayList<T> arrayList = this.LIZ;
            c1192940h2X.LIZ = arrayList;
            c1192940h2X.LIZIZ = arrayList.size();
            return this.LIZJ;
        }
        "Iteration already started".toString();
        throw new IllegalStateException("Iteration already started");
    }
}
