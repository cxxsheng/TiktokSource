package X;

import android.view.View;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738950Sry {
    public final BaseSticker LIZ;
    public final View LIZIZ;
    public final ExecutorService LIZJ;
    public final InterfaceC739210SsO LIZLLL;

    public C738950Sry(TextStickerV2 sticker, TextStickerViewV2 stickerView, ExecutorService executor, C738940Srx callback) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = sticker;
        this.LIZIZ = stickerView;
        this.LIZJ = executor;
        this.LIZLLL = callback;
    }
}
