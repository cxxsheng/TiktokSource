package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Si5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732820Si5 {
    public static final boolean LIZIZ(C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(c733480Sj9, "<this>");
        if (c733480Sj9.L.LIZIZ.getInfoStickerType() == 11) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(c733480Sj9, "<this>");
        if (c733480Sj9.L.LIZIZ.getInfoStickerType() != 3 && c733480Sj9.L.LIZIZ.getInfoStickerType() != 17) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(c733480Sj9, "<this>");
        if (c733480Sj9.L.LIZIZ.getInfoStickerType() == 5) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(BaseSticker baseSticker) {
        Intrinsics.checkNotNullParameter(baseSticker, "<this>");
        if (baseSticker instanceof C733480Sj9) {
            C733480Sj9 c733480Sj9 = (C733480Sj9) baseSticker;
            if (!LJ(c733480Sj9) && !LIZLLL(c733480Sj9)) {
                return true;
            }
        }
        if (!(baseSticker instanceof TextStickerV2) && !(baseSticker instanceof C733600SjL)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(C733480Sj9 c733480Sj9) {
        Intrinsics.checkNotNullParameter(c733480Sj9, "<this>");
        if (c733480Sj9.L.LIZIZ.getInfoStickerType() != 15 && c733480Sj9.L.LIZIZ.getInfoStickerType() != 16) {
            return false;
        }
        return true;
    }
}
