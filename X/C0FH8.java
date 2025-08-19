package X;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import kotlin.Function;

/* renamed from: X.0FH8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FH8 {
    public static final Class<? extends Object>[] LIZ = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean LIZ(Object obj) {
        if (obj instanceof C0FAI) {
            C0FAI c0fai = (C0FAI) obj;
            C0FOO c0fooLIZ = c0fai.LIZ();
            C388910F6o.LJI();
            if (c0fooLIZ != C0F0U.LIZ) {
                C0FOO c0fooLIZ2 = c0fai.LIZ();
                C388910F6o.LJIILIIL();
                if (c0fooLIZ2 != C385960Exz.LIZ) {
                    C0FOO c0fooLIZ3 = c0fai.LIZ();
                    C388910F6o.LJIIJ();
                    if (c0fooLIZ3 != C0F7U.LIZ) {
                        return false;
                    }
                }
            }
            T value = c0fai.getValue();
            if (value == 0) {
                return true;
            }
            return LIZ(value);
        }
        if ((obj instanceof Function) && (obj instanceof Serializable)) {
            return false;
        }
        Class<? extends Object>[] clsArr = LIZ;
        int i = 0;
        while (!clsArr[i].isInstance(obj)) {
            i++;
            if (i >= 7) {
                return false;
            }
        }
        return true;
    }
}
