package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEJ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SEJ extends C0SEH {
    public final int LIZIZ = 30;

    @Override // X.C0SEH
    public final int LIZ(BaseSticker sticker, List<? extends BaseSticker> stickers) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        int iLIZ = super.LIZ(sticker, stickers);
        if (iLIZ == -2) {
            return iLIZ;
        }
        if (((ArrayList) stickers).size() >= this.LIZIZ) {
            C0SXE.LIZ(null, "CountInterceptor");
            return -2;
        }
        return -1;
    }
}
