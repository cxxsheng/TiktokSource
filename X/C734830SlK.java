package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734830SlK {
    public static void LIZ(InterfaceC734820SlJ interfaceC734820SlJ, BaseSticker item, int i, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (i == 0) {
            interfaceC734820SlJ.LIZJ(item, f, f2, f3, f4);
        }
    }

    public static void LIZIZ(InterfaceC734820SlJ interfaceC734820SlJ, BaseSticker item, float f, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(item, "item");
        interfaceC734820SlJ.LIZJ(item, f, f2, f3, f4);
        interfaceC734820SlJ.LJIIZILJ(item);
        interfaceC734820SlJ.LJIIIIZZ(item);
    }
}
