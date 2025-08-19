package X;

import android.text.TextUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;

/* renamed from: X.0HQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444940HQb {
    public final Collection<String> LIZ;
    public final Collection<String> LIZIZ;
    public final Collection<String> LIZJ;
    public final Collection<String> LIZLLL;
    public final boolean LJ;

    public final void LIZJ() {
        if (this.LJ) {
            synchronized (this) {
                this.LIZJ.clear();
                this.LIZJ.addAll(this.LIZ);
                this.LIZJ.addAll(this.LIZIZ);
            }
            return;
        }
        this.LIZJ.clear();
        this.LIZJ.addAll(this.LIZ);
        this.LIZJ.addAll(this.LIZIZ);
    }

    public final void LIZ(Collection<String> collection) {
        if (this.LJ) {
            synchronized (this) {
                this.LIZ.addAll(collection);
                LIZJ();
            }
        } else {
            this.LIZ.addAll(collection);
            LIZJ();
        }
    }

    public final void LJ(JSONArray jSONArray) {
        if (this.LJ) {
            synchronized (this) {
                LIZIZ(jSONArray);
            }
        } else {
            LIZIZ(jSONArray);
        }
    }

    public final void LIZIZ(JSONArray jSONArray) {
        this.LIZIZ.clear();
        if (jSONArray == null) {
            this.LIZIZ.addAll(this.LIZLLL);
        } else {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i, "");
                if (!TextUtils.isEmpty(strOptString)) {
                    hashSet.add(strOptString);
                }
            }
            this.LIZIZ.addAll(hashSet);
        }
        LIZJ();
    }

    public final void LIZLLL(Collection<String> collection) {
        if (this.LJ) {
            synchronized (this) {
                this.LIZIZ.clear();
                if (collection == null) {
                    this.LIZIZ.addAll(this.LIZLLL);
                } else {
                    this.LIZIZ.addAll(collection);
                }
                LIZJ();
            }
            return;
        }
        this.LIZIZ.clear();
        if (collection != null) {
            this.LIZIZ.addAll(collection);
        } else {
            this.LIZIZ.addAll(this.LIZLLL);
        }
        LIZJ();
    }

    public C444940HQb(Collection<String> collection, boolean z) {
        this.LJ = z;
        collection = collection == null ? new HashSet<>() : collection;
        this.LIZLLL = collection;
        if (z) {
            this.LIZ = new HashSet();
            this.LIZIZ = new HashSet();
            this.LIZJ = new HashSet();
        } else {
            this.LIZ = new CopyOnWriteArraySet();
            this.LIZIZ = new CopyOnWriteArraySet();
            this.LIZJ = new CopyOnWriteArraySet();
        }
        if (!collection.isEmpty()) {
            this.LIZIZ.addAll(collection);
            this.LIZJ.addAll(this.LIZIZ);
        }
    }
}
