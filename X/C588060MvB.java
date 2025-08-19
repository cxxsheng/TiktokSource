package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588060MvB {
    public static final C588040Mv9 LIZJ = new C588040Mv9();
    public C588210MvQ LIZ;
    public String LIZIZ;

    public final synchronized C588210MvQ LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(Long l, String str) {
        if (this.LIZ != null) {
            return;
        }
        if (str == null) {
            LIZJ.getClass();
            str = C588040Mv9.LIZ();
        }
        this.LIZIZ = str;
        if (l != null) {
            l.longValue();
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            this.LIZ = new C588210MvQ(str2);
        }
    }
}
