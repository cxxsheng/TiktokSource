package X;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.FontAssetDelegate;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1HfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367451HfA {
    public final AssetManager LIZLLL;
    public FontAssetDelegate LJ;
    public final C1CFG<String> LIZ = new C1CFG<>();
    public final Map<C1CFG<String>, Typeface> LIZIZ = new HashMap();
    public final Map<String, Typeface> LIZJ = new HashMap();
    public final String LJFF = ".ttf";

    public C2367451HfA(Drawable.Callback callback, FontAssetDelegate fontAssetDelegate) {
        this.LJ = fontAssetDelegate;
        if (!(callback instanceof View)) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = ((View) callback).getContext().getAssets();
        }
    }
}
