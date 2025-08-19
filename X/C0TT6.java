package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleSnackBarType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TT6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TT6 {
    public boolean LIZ;
    public Drawable LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public String LJ;
    public Function0<Unit> LJFF;
    public C0TTD LJI;

    public final C2285151EPu LIZ(Context context, CreativeStyleSnackBarType type) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.LIZIZ == null && (i = this.LIZJ) > 0) {
            this.LIZIZ = AppCompatResources.getDrawable(context, i);
        }
        return new C2285151EPu(this.LIZ, this.LIZIZ, this.LIZLLL, this.LJ, null, this.LJFF, this.LJI, type);
    }
}
