package X;

import android.content.Context;
import android.graphics.Typeface;

/* renamed from: X.0FBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC390240FBr extends AbstractC390260FBt {
    public final C387540F1h LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public Typeface LJI;

    public abstract Typeface LIZJ(Context context);

    @Override // X.C0FC8
    public final int LIZ() {
        return this.LJ;
    }

    @Override // X.C0FC8
    public final C387540F1h getWeight() {
        return this.LIZLLL;
    }

    public AbstractC390240FBr(C387540F1h c387540F1h, int i, C0FAV c0fav) {
        super(c0fav);
        this.LIZLLL = c387540F1h;
        this.LJ = i;
    }
}
