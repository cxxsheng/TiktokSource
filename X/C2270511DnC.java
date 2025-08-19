package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270511DnC {
    public final String LIZ;
    public final Map<String, Long> LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public C2270511DnC(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.LIZ = groupName;
        this.LIZIZ = new ConcurrentHashMap();
    }
}
