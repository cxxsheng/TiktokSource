package X;

import android.view.ViewGroup;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734990Sla {
    public static final <T extends BaseSticker> float LIZ(T sticker, float f, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                return c734710Sl8.LJIILL(f);
            }
            return 0.0f;
        }
        C736350Snm.LIZ.getClass();
        return f / C736350Snm.LJ(viewGroup);
    }

    public static final <T extends BaseSticker> float LIZIZ(T sticker, float f, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                return c734710Sl8.LJIILIIL(f);
            }
            return 0.0f;
        }
        C736350Snm.LIZ.getClass();
        return f / C736350Snm.LIZJ(viewGroup);
    }
}
