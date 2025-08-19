package X;

import android.graphics.RectF;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import kotlin.Pair;

/* renamed from: X.0Slc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735010Slc {
    public static void LIZ(InterfaceC735000Slb interfaceC735000Slb, float f) {
        if (!C0S4R.LIZ() && StickerHelpBoxBtnOpt.LIZ()) {
            RectF rectFLIZJ = interfaceC735000Slb.LIZJ(f);
            float helpBoxDefaultPadding = interfaceC735000Slb.getHelpBoxDefaultPadding();
            Pair<Float, Float> helpBoxBtnSize = interfaceC735000Slb.getHelpBoxBtnSize();
            float f2 = 2;
            float f3 = f2 * helpBoxDefaultPadding;
            if (rectFLIZJ.width() + f3 >= helpBoxBtnSize.getFirst().floatValue() && rectFLIZJ.height() + f3 >= helpBoxBtnSize.getSecond().floatValue()) {
                interfaceC735000Slb.setHelpBoxPadding(helpBoxDefaultPadding);
            } else {
                interfaceC735000Slb.setHelpBoxPadding(Math.max(helpBoxBtnSize.getFirst().floatValue() - rectFLIZJ.width(), helpBoxBtnSize.getSecond().floatValue() - rectFLIZJ.height()) / f2);
            }
        }
    }
}
