package X;

import android.graphics.Typeface;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;

/* renamed from: X.1Fzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329341Fzt implements TypefaceCache.LazyProvider {
    public static final C2329341Fzt LIZ = new C2329341Fzt();

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
    public final Typeface getTypeface(String str, int i) {
        return TypefaceCache.getTypefaceFromAssets(AppContextManager.INSTANCE.getApplicationContext().getAssets(), str, i, "fonts/");
    }
}
