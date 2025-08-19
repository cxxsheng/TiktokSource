package X;

import android.graphics.Typeface;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;

/* renamed from: X.0qgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563910qgs implements TypefaceCache.LazyProvider {
    public static final C1563910qgs LIZ = new C1563910qgs();

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
    public final Typeface getTypeface(String str, int i) {
        return TypefaceCache.getTypefaceFromAssets(AppContextManager.INSTANCE.getApplicationContext().getAssets(), str, i, "fonts/");
    }
}
