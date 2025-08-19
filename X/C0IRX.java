package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.NearLineInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IRX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRX {
    public final Keva LIZ;
    public final ArrayList<C470670IRa> LIZIZ;
    public C470670IRa LIZJ;

    public final void LIZ() {
        if (this.LIZIZ.size() > 32) {
            synchronized (this.LIZIZ) {
                HashSet hashSet = new HashSet();
                Iterator<C470670IRa> it = this.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C470670IRa next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C470670IRa c470670IRa = next;
                    if (c470670IRa.LIZJ == 3) {
                        hashSet.add(c470670IRa);
                        if (hashSet.size() > 4) {
                            break;
                        }
                    }
                }
                if (!hashSet.isEmpty()) {
                    this.LIZIZ.removeAll(hashSet);
                }
            }
        }
    }

    public C0IRX(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new C470670IRa();
    }

    public final void LIZIZ(ArrayList<NearLineInfo> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this.LIZIZ) {
                Iterator<C470670IRa> it = this.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C470670IRa next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C470670IRa c470670IRa = next;
                    if (c470670IRa.LIZJ == 2) {
                        c470670IRa.LIZJ = 4;
                    }
                }
            }
            C19946012uF.LIZ(new C0IRV(this));
        }
    }

    public final void LIZJ(ArrayList<NearLineInfo> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this.LIZIZ) {
                Iterator<C470670IRa> it = this.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C470670IRa next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C470670IRa c470670IRa = next;
                    if (c470670IRa.LIZJ == 2) {
                        c470670IRa.LIZJ = 3;
                    }
                }
            }
            C19946012uF.LIZ(new C0IRV(this));
        }
    }
}
