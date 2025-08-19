package X;

import com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame;
import com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame$Companion$frameFifoCache$2$1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903200ZOp {
    public static MultiRenderSeiFrame LIZ(String str, List displayIds) {
        Intrinsics.checkNotNullParameter(displayIds, "displayIds");
        if (str != null && str.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "multi_view_data", false, 2, (Object) null)) {
            MultiRenderSeiFrame$Companion$frameFifoCache$2$1 value = MultiRenderSeiFrame.LJII.getValue();
            Integer numValueOf = Integer.valueOf(str.hashCode());
            Object multiRenderSeiFrame = value.get((Object) numValueOf);
            if (multiRenderSeiFrame == null) {
                multiRenderSeiFrame = new MultiRenderSeiFrame(str);
                value.put(numValueOf, multiRenderSeiFrame);
            }
            MultiRenderSeiFrame multiRenderSeiFrame2 = (MultiRenderSeiFrame) multiRenderSeiFrame;
            multiRenderSeiFrame2.LIZIZ = displayIds;
            return multiRenderSeiFrame2;
        }
        return MultiRenderSeiFrame.LJIIIIZZ.getValue();
    }
}
