package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2308908uS extends AbstractC2309008uT<C2308908uS> {
    public static final /* synthetic */ int LIZJ = 0;
    public String LIZIZ;

    public final boolean LIZJ() {
        String str = this.LIZIZ;
        if (str == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ(value, "sec_user_id");
    }

    public C2308908uS(Context context, String str) {
        super(context, str);
        this.LIZIZ = "";
    }
}
