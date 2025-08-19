package X;

import android.graphics.Typeface;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;

/* renamed from: X.1Fzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329351Fzu implements TypefaceCache.LazyProvider {
    public static final C2329351Fzu LIZ = new C2329351Fzu();

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
    public final Typeface getTypeface(String str, int i) {
        return TypefaceCache.getTypefaceFromAssets(LiveLifeSaaSUtil.LIZ().getAssets(), str, i, "fonts/");
    }
}
