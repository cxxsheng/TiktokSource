package X;

import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736480Snz implements InterfaceC736650SoG {
    public static final C736480Snz LIZ = new C736480Snz();

    @Override // X.InterfaceC736650SoG
    public final String LIZIZ(C736470Sny context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "WYSIWYGStickerSizeStrategy";
    }

    @Override // X.InterfaceC736650SoG
    public final C736500So1 LIZ(C736470Sny context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C736460Snx c736460Snx = context.LIZLLL;
        return new C736500So1(c736460Snx.LIZJ, c736460Snx.LIZLLL, 0, 0, 0, 0);
    }

    @Override // X.InterfaceC736650SoG
    public final C736500So1 LIZJ(C736470Sny context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C736460Snx c736460Snx = context.LIZLLL;
        int i = c736460Snx.LIZJ;
        int i2 = c736460Snx.LIZLLL;
        if (context.LIZIZ == StickerContainerType.PROJECT) {
            C736460Snx c736460Snx2 = context.LIZJ;
            return new C736500So1(i, i2, c736460Snx2.LJ, c736460Snx2.LJFF, c736460Snx2.LJI, c736460Snx2.LJII);
        }
        return new C736500So1(i, i2, 0, 0, 0, 0);
    }
}
