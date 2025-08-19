package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PL8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PL8 extends C0PL6 {
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;

    @Override // X.C0PL6, X.C0PL7
    public final String getName() {
        return this.LIZJ;
    }

    @Override // X.C0PL6, X.C0PL7
    public final Map<String, Object> getParams() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PL8(String name) {
        super(name, null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZJ = name;
        this.LIZLLL = null;
    }
}
