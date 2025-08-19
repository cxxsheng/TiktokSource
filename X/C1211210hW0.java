package X;

import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.AbstractSize;
import kotlin.Lazy;

/* renamed from: X.0hW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211210hW0 {
    public static AbstractSize LIZ(C1211210hW0 c1211210hW0) {
        Lazy lazy = SearchTools.LIZ;
        float fLJIIL = SearchTools.LJIIL();
        c1211210hW0.getClass();
        if (fLJIIL <= 1.0f) {
            return AbstractSize.NORMAl;
        }
        if (fLJIIL > 1.0f && fLJIIL <= 1.15f) {
            return AbstractSize.LARGE;
        }
        if (fLJIIL > 1.15f) {
            return AbstractSize.SUPER_LARGE;
        }
        return AbstractSize.NORMAl;
    }
}
