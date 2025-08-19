package X;

import com.ss.android.ugc.aweme.socialrelation.model.SRException;

/* renamed from: X.0EsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382600EsZ<T> {
    public static final /* synthetic */ int LIZJ = 0;
    public final Object LIZ;
    public final AbstractC382840Esx LIZIZ;

    public final boolean LIZJ() {
        return !(this.LIZ instanceof C382590EsY);
    }

    public final SRException LIZ() {
        Object obj = this.LIZ;
        if (obj instanceof C382590EsY) {
            return ((C382590EsY) obj).LIZ;
        }
        return null;
    }

    public final T LIZIZ() {
        T t2 = (T) this.LIZ;
        if ((t2 instanceof C382590EsY) || t2 == null) {
            return null;
        }
        return t2;
    }

    public C382600EsZ(Object obj, AbstractC382840Esx abstractC382840Esx) {
        this.LIZ = obj;
        this.LIZIZ = abstractC382840Esx;
    }
}
