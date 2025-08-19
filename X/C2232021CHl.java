package X;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* renamed from: X.1CHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2232021CHl {
    public final ColorStateList LIZ;
    public final Configuration LIZIZ;
    public final int LIZJ;

    public C2232021CHl(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        int iHashCode;
        this.LIZ = colorStateList;
        this.LIZIZ = configuration;
        if (theme == null) {
            iHashCode = 0;
        } else {
            iHashCode = theme.hashCode();
        }
        this.LIZJ = iHashCode;
    }
}
