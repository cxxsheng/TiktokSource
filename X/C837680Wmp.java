package X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Wmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837680Wmp {
    public final List<Path> LIZ;

    public C837680Wmp() {
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setXfermode(porterDuffXfermode);
        this.LIZ = new ArrayList();
    }
}
