package X;

import com.bytedance.android.anniex.scene.handler.idle.TaskType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC789500UrJ<T> implements Comparable<AbstractC789500UrJ<T>> {
    public final String a;
    public final TaskType b;
    public final String c;
    public final String d;
    public final int e;
    public final long f;
    public final boolean g;
    public final T h;
    public final Long i;

    public AbstractC789500UrJ() {
        throw null;
    }

    public abstract void LIZIZ(T t2);

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AbstractC789500UrJ other = (AbstractC789500UrJ) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(other.e, this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC789500UrJ(String str, TaskType taskType, String str2, String str3, int i, long j, long j2, boolean z, Object obj) {
        Long lValueOf;
        this.a = str;
        this.b = taskType;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = j2;
        this.g = z;
        this.h = obj;
        if (j > 0) {
            lValueOf = Long.valueOf(System.currentTimeMillis() + j);
        } else {
            lValueOf = null;
        }
        this.i = lValueOf;
    }
}
