package X;

import android.os.Message;
import android.util.Pair;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0I5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC465190I5y<T> implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final Map<String, String> b;
    public final List<Pair<String, String>> c;
    public C0I66<T> d;
    public final SoftReference<C0I64<T>> e;
    public boolean f;
    public T g;
    public Exception h;

    public abstract T LIZJ(String str);

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.a;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Map<String, String> map = this.b;
        if (map != null) {
            iHashCode2 = map.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        C0I66<T> c0i66 = this.d;
        if (c0i66 != null) {
            iHashCode3 = c0i66.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        SoftReference<C0I64<T>> softReference = this.e;
        if (softReference != null) {
            iHashCode4 = softReference.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (((i3 + iHashCode4) * 31) + (this.f ? 1 : 0)) * 31;
        List<Pair<String, String>> list = this.c;
        if (list != null) {
            iHashCode5 = list.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final void LIZ(Exception exc) {
        C0I66<T> c0i66 = this.d;
        if (c0i66 != null) {
            C0I62 c0i62 = (C0I62) c0i66;
            c0i62.LIZ.h = exc;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c0i62.LIZ;
            messageObtain.what = 1;
            c0i62.LIZIZ.LIZIZ.sendMessage(messageObtain);
        }
    }

    public final void LIZIZ(T t2) {
        C0I66<T> c0i66 = this.d;
        if (c0i66 != null) {
            C0I62 c0i62 = (C0I62) c0i66;
            c0i62.LIZ.g = t2;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c0i62.LIZ;
            messageObtain.what = 0;
            c0i62.LIZIZ.LIZIZ.sendMessage(messageObtain);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractRunnableC465190I5y abstractRunnableC465190I5y = (AbstractRunnableC465190I5y) obj;
        if (this.f != abstractRunnableC465190I5y.f) {
            return false;
        }
        String str = this.a;
        if (str != null) {
            if (!str.equals(abstractRunnableC465190I5y.a)) {
                return false;
            }
        } else if (abstractRunnableC465190I5y.a != null) {
            return false;
        }
        Map<String, String> map = this.b;
        if (map != null) {
            if (!map.equals(abstractRunnableC465190I5y.b)) {
                return false;
            }
        } else if (abstractRunnableC465190I5y.b != null) {
            return false;
        }
        List<Pair<String, String>> list = this.c;
        if (list != null) {
            if (!list.equals(abstractRunnableC465190I5y.c)) {
                return false;
            }
        } else if (abstractRunnableC465190I5y.c != null) {
            return false;
        }
        C0I66<T> c0i66 = this.d;
        if (c0i66 != null) {
            if (!c0i66.equals(abstractRunnableC465190I5y.d)) {
                return false;
            }
        } else if (abstractRunnableC465190I5y.d != null) {
            return false;
        }
        SoftReference<C0I64<T>> softReference = this.e;
        SoftReference<C0I64<T>> softReference2 = abstractRunnableC465190I5y.e;
        if (softReference != null) {
            return softReference.equals(softReference2);
        }
        if (softReference2 == null) {
            return true;
        }
        return false;
    }

    public AbstractRunnableC465190I5y(String str, Map<String, String> map, List<Pair<String, String>> list, C0I64<T> c0i64) {
        this.a = str;
        this.b = map;
        this.c = list == null ? new ArrayList<>() : list;
        this.e = new SoftReference<>(c0i64);
    }
}
