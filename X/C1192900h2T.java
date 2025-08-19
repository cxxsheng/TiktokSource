package X;

import java.util.ArrayList;

/* renamed from: X.0h2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192900h2T<T> {
    public ArrayList<T> LIZIZ;
    public boolean LIZLLL;
    public ArrayList<T> LIZ = new ArrayList<>();
    public final C1192910h2U<T> LIZJ = new C1192910h2U<>();

    public final ArrayList<T> LIZIZ() {
        if (this.LIZLLL) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new ArrayList<>(this.LIZ);
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final void LIZ() {
        if (this.LIZLLL) {
            this.LIZLLL = false;
            ArrayList<T> arrayList = this.LIZIZ;
            if (arrayList != null) {
                this.LIZ = arrayList;
                ArrayList<T> arrayList2 = this.LIZJ.LIZ;
                if (arrayList2 != null) {
                    arrayList2.clear();
                    this.LIZJ.LIZIZ = 0;
                } else {
                    throw new IllegalStateException("mAccess.mData == null");
                }
            }
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Iteration not started");
    }
}
