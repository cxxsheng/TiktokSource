package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0ISe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470970ISe {
    public final HashMap<String, AnonymousClass1545> LIZ;
    public final HashMap<String, AnonymousClass1545> LIZIZ;

    public C470970ISe() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470970ISe) {
            return CheckNpe.checkEqual(((C470970ISe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OtherPageAppearStrategy:%s,%s", LIZ());
    }

    public /* synthetic */ C470970ISe(int i) {
        this(new HashMap(), new HashMap());
    }

    public C470970ISe(HashMap<String, AnonymousClass1545> map, HashMap<String, AnonymousClass1545> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
