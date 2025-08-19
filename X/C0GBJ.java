package X;

import android.content.Context;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.BaseStickerExtraStyleFetcher;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBJ {
    public static final void LIZ(Context context, String stickerId, BaseStickerExtraStyleFetcher baseStickerExtraStyleFetcher, Function0 task) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(task, "task");
        if (baseStickerExtraStyleFetcher != null) {
            if (baseStickerExtraStyleFetcher.LIZIZ) {
                C620802Nn.LIZ(new ALambdaS840S0100000_9(task, (Function0<? extends ArrayList<C0A26>>) BuildConfig.VERSION_CODE));
            } else {
                C0LLN.LJFF(context, stickerId, new ALambdaS482S0200000_9((InterfaceC415280G9z) baseStickerExtraStyleFetcher, (InterfaceC415280G9z) task, (Function0<Unit>) 262), new ALambdaS893S0100000_9(task, (Function0<Unit>) 1054));
            }
        }
    }
}
