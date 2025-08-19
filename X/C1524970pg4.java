package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524970pg4 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<C1524990pg6> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebMainFrameScriptInjectStrategyProvider$CSPPolicy:%s", this.LIZ);
    }

    public C1524970pg4(List<C1524990pg6> directives) {
        Intrinsics.checkNotNullParameter(directives, "directives");
        this.LIZ = directives;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524970pg4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1524970pg4) obj).LIZ}, new Object[]{this.LIZ});
    }

    public final C1524990pg6 LIZ(String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals(((C1524990pg6) next).LIZ, name, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1524990pg6) next;
    }
}
