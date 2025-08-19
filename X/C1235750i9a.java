package X;

import android.app.Activity;
import com.google.gson.annotations.Expose;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* renamed from: X.0i9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235750i9a {

    @Expose
    public final String LIZ;

    @Expose
    public final String LIZIZ;

    @Expose(deserialize = false, serialize = false)
    public final WeakReference<Activity> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235750i9a) {
            return CheckNpe.checkEqual(((C1235750i9a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageContainer:%s,%s,%s", LIZ());
    }

    public C1235750i9a(String str, String str2, WeakReference<Activity> weakReference) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = weakReference;
    }
}
