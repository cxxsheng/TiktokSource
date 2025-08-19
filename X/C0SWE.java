package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SWE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SWE {
    public static final int[] LIZ(int i, int i2, View view) {
        int bottomMargin;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
        if (interfaceC726820SWf != null) {
            interfaceC726820SWf.LIZJ(i, i2, view);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        InterfaceC726820SWf interfaceC726820SWf2 = C0T31.LIZJ;
        if (interfaceC726820SWf2 != null) {
            bottomMargin = interfaceC726820SWf2.getBottomMargin();
        } else {
            bottomMargin = 0;
        }
        InterfaceC726820SWf interfaceC726820SWf3 = C0T31.LIZJ;
        if (interfaceC726820SWf3 != null) {
            iLIZLLL = interfaceC726820SWf3.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerLayoutManager->updateStickerParentLayout view: ");
        sb.append(view);
        sb.append(", ");
        sb.append(view.getWidth());
        sb.append(", ");
        sb.append(view.getHeight());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StickerLayoutManager->updateStickerParentLayout canvasSize: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
        InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("StickerLayoutManager->updateStickerParentLayout param: ");
        sb3.append(layoutParams.width);
        sb3.append(", ");
        sb3.append(layoutParams.height);
        interfaceC699930RQuLJFF3.d(StringBuilderCache.release(sb3));
        InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("StickerLayoutManager->updateStickerParentLayout margin: ");
        sb4.append(iLIZLLL);
        sb4.append(", ");
        sb4.append(bottomMargin);
        interfaceC699930RQuLJFF4.d(StringBuilderCache.release(sb4));
        if (i * 16 > i2 * 9.01d) {
            int iLIZJ = (((C706770RhA.LIZJ(view.getContext()) - bottomMargin) - layoutParams.height) / 2) + iLIZLLL;
            InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("StickerLayoutManager->updateStickerParentLayout 1: ");
            sb5.append(0);
            sb5.append(", ");
            sb5.append(iLIZJ);
            interfaceC699930RQuLJFF5.d(StringBuilderCache.release(sb5));
            return new int[]{0, iLIZJ};
        }
        int iLJIIIZ = (C706770RhA.LJIIIZ(view.getContext()) - layoutParams.width) >> 1;
        InterfaceC699930RQu interfaceC699930RQuLJFF6 = CukaieManifest.LJFF();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("StickerLayoutManager->updateStickerParentLayout 2: ");
        sb6.append(iLJIIIZ);
        sb6.append(", ");
        sb6.append(iLIZLLL);
        interfaceC699930RQuLJFF6.d(StringBuilderCache.release(sb6));
        return new int[]{iLJIIIZ, iLIZLLL};
    }
}
