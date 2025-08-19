package X;

import androidx.collection.RenamedLruCache;
import com.airbnb.lottie.LottieComposition;

/* renamed from: X.0zXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904000zXP {
    public static final C1904000zXP LIZIZ = new C1904000zXP();
    public final RenamedLruCache<String, LottieComposition> LIZ;

    public C1904000zXP() {
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ) {
            if (c2368311HgY.LJFF && C2367691HfY.LIZ) {
                this.LIZ = new RenamedLruCache<>(12);
                return;
            } else {
                this.LIZ = new RenamedLruCache<>(20);
                return;
            }
        }
        this.LIZ = new RenamedLruCache<>(10485760);
    }

    public final LottieComposition LIZ(String str) {
        if (str == null) {
            return null;
        }
        return this.LIZ.get(str);
    }

    public final void LIZIZ(LottieComposition lottieComposition, String str) {
        if (str == null) {
            return;
        }
        this.LIZ.put(str, lottieComposition);
    }
}
