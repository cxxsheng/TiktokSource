package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051590dMY extends C0O4A {
    public String LJ;
    public String LJFF;

    @Override // X.C0O4A
    public final void LJ() {
        LIZIZ("action_type", this.LJFF);
        String str = this.LJ;
        if (str == null) {
            str = null;
        }
        LIZIZ("comment_num", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1051590dMY(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
