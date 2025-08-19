package X;

import com.bytedance.dux.popupNotice.DuxPopupNotice;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19516511Hc {
    public final Integer LIZ;
    public DuxPopupNotice LIZIZ;
    public final C19516311Ha LIZJ;
    public final C19516611Hd LIZLLL;

    public C19516511Hc(Function1 sizeSetter, Function1 callback) {
        Intrinsics.checkNotNullParameter(sizeSetter, "sizeSetter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = null;
        C19516311Ha c19516311Ha = new C19516311Ha();
        callback.invoke(c19516311Ha);
        this.LIZJ = c19516311Ha;
        C19516611Hd c19516611Hd = new C19516611Hd();
        sizeSetter.invoke(c19516611Hd);
        this.LIZLLL = c19516611Hd;
    }
}
