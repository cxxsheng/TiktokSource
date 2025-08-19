package X;

import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520490KMq {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public List<String> LJIIIIZZ;
    public boolean LJIIIZ;
    public Double LJIIJ;
    public Double LJIIJJI;
    public String LJIIL;
    public Number LJIILIIL;
    public Number LJIILJJIL;
    public Number LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public C520490KMq() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZIZ = string;
    }

    public final String toString() {
        return "ImageItem(id='" + this.LIZIZ + "', path=" + this.LIZJ + ", originPath=" + this.LIZLLL + ", base64=" + this.LJ + ", stickers=null, interactionStickers=null, contentSource=" + this.LJFF + ", uri=" + this.LJI + ", rawUri=" + this.LJII + ", customStickersUri=" + this.LJIIIIZZ + ", latitude=" + this.LJIIJ + ", longitude=" + this.LJIIJJI + ')';
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C520490KMq.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.crossplatform.business.ImageItem");
        if (Intrinsics.areEqual(this.LIZIZ, ((C520490KMq) obj).LIZIZ)) {
            return true;
        }
        return false;
    }
}
