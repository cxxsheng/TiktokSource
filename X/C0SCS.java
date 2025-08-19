package X;

import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SCS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SCS {
    public final List<? extends BubbleItemType> LIZ;
    public final C0SCY LIZIZ;

    public C0SCS(List features, C0SCZ stickerUIConfigFactory) {
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(stickerUIConfigFactory, "stickerUIConfigFactory");
        this.LIZ = features;
        this.LIZIZ = stickerUIConfigFactory;
    }
}
