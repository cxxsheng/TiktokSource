package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247740iSv implements InterfaceC1247650iSm {
    public final Thread a;
    public final Throwable b;
    public final String c;
    public final Map<String, String> d;
    public final boolean e;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, Boolean.valueOf(this.e)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247740iSv) {
            return CheckNpe.checkEqual(((C1247740iSv) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC1247650iSm
    public final String getTag() {
        return "ExceptionEvent";
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExceptionEvent:%s,%s,%s,%s,%s", LIZ());
    }

    public C1247740iSv(Thread thread, Throwable th, String str, Map<String, String> map, boolean z) {
        this.a = thread;
        this.b = th;
        this.c = str;
        this.d = map;
        this.e = z;
    }

    public /* synthetic */ C1247740iSv(Thread thread, Throwable th, String str, Map map, int i) {
        this((i & 1) != 0 ? null : thread, th, (i & 4) != 0 ? "" : str, (Map<String, String>) ((i & 8) == 0 ? map : null), false);
    }
}
