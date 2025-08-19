package X;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Hf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367441Hf9 {
    public final AssetManager LIZLLL;
    public final C1CFF<String> LIZ = new C1CFF<>();
    public final Map<C1CFF<String>, Typeface> LIZIZ = new HashMap();
    public final Map<String, Typeface> LIZJ = new HashMap();
    public final String LJ = ".ttf";

    public C2367441Hf9(Drawable.Callback callback) {
        if (!(callback instanceof View)) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = ((View) callback).getContext().getAssets();
        }
    }
}
