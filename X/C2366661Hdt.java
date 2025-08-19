package X;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;

/* renamed from: X.1Hdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366661Hdt extends Paint {
    @Override // android.graphics.Paint
    public final void setTextLocales(LocaleList localeList) {
    }

    public C2366661Hdt() {
    }

    public C2366661Hdt(int i) {
        super(i);
    }

    public C2366661Hdt(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C2366661Hdt(PorterDuff.Mode mode, int i) {
        super(1);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
