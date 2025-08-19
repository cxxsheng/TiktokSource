package X;

import android.util.LruCache;
import io.noties.markwon.ext.onetex.LatexAsyncDrawable;
import io.noties.markwon.image.AsyncDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ErK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298551ErK {
    public final C2298561ErL LIZ;
    public Boolean LIZIZ;

    public C2298551ErK() {
        this(20);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1ErL] */
    public C2298551ErK(final int i) {
        this.LIZ = new LruCache<C887803Sf, AsyncDrawable>(i) { // from class: X.1ErL
        };
    }

    public final void LIZ(LatexAsyncDrawable drawable, Integer num) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        C2298561ErL c2298561ErL = this.LIZ;
        String destination = drawable.getDestination();
        Intrinsics.checkNotNullExpressionValue(destination, "drawable.destination");
        c2298561ErL.getClass();
        c2298561ErL.put(new C887803Sf(destination, num), drawable);
    }
}
