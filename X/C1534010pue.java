package X;

import android.graphics.Typeface;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeFontFamily;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0pue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534010pue implements TypefaceCache.LazyProvider {
    public static final C1534010pue LIZ = new C1534010pue();

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
    public final Typeface getTypeface(String str, int i) {
        String[] assetFonts;
        CubeFontFamily cubeFontFamily = C1533920puV.LIZJ;
        if (cubeFontFamily != null && (assetFonts = cubeFontFamily.getAssetFonts()) != null && ArraysKt___ArraysKt.contains(assetFonts, str)) {
            return TypefaceCache.getTypefaceFromAssets(ApplicationHolder.getApplication().getAssets(), str, i, "fonts/");
        }
        return null;
    }
}
