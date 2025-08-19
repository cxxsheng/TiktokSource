package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.presenter.handler.AudioGraphStickerHandler;
import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0R6Q, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R6Q {
    public static boolean LIZ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMicState ");
        sb.append(AudioGraphStickerHandler.r);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return AudioGraphStickerHandler.r;
    }

    public static void LIZIZ(boolean z) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMicState ");
        sb.append(z);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        AudioGraphStickerHandler.r = z;
    }
}
