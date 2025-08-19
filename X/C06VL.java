package X;

import com.bytedance.android.livesdk.widget.Priority;

/* renamed from: X.06VL, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06VL implements C06OM {
    public final C06VS LIZ;
    public final Priority LIZIZ;

    @Override // X.C06OM
    public final C06VS getId() {
        return this.LIZ;
    }

    @Override // X.C06OM
    public final Priority getPriority() {
        return this.LIZIZ;
    }

    public C06VL(C06VS c06vs, Priority priority) {
        this.LIZ = c06vs;
        this.LIZIZ = priority;
    }
}
