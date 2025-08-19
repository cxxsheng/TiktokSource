package X;

import android.graphics.Typeface;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;

/* renamed from: X.0qgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563920qgt implements TypefaceCache.LazyProvider {
    public static final C1563920qgt LIZ = new C1563920qgt();

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
    public final Typeface getTypeface(String str, int i) {
        return TypefaceCache.getTypefaceFromAssets(LiveLifeSaaSUtil.LIZ().getAssets(), str, i, "fonts/");
    }
}
