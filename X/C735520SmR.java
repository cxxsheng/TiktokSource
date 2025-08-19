package X;

import android.view.View;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;

/* renamed from: X.0SmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735520SmR {
    public static final StickerContainer LIZ(View view) {
        View view2;
        if (view == null) {
            return null;
        }
        if (view instanceof StickerContainer) {
            return (StickerContainer) view;
        }
        Object parent = view.getParent();
        if (!(parent instanceof View) || (view2 = (View) parent) == null) {
            return null;
        }
        return LIZ(view2);
    }
}
