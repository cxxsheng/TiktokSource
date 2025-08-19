package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1633706Lc {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("InteractionFrameworkTracer", info);
    }

    public static String LIZ(ElementType elementType) {
        if (elementType != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(elementType.getTag());
            sb.append(':');
            sb.append(elementType.LIZ);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @JvmStatic
    public static final void LIZJ(LiveWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("component load success, elementType is ");
        sb.append(LIZ(widget.getElementType()));
        sb.append(", class is ");
        sb.append(widget.getClass().getSimpleName());
        LIZIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(LiveWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("component unload, elementType is ");
        sb.append(LIZ(widget.getElementType()));
        LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LJ(LoadState currentState, LoadState updateState, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(updateState, "updateState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load state changed: ");
        sb.append(currentState);
        sb.append(" -> ");
        sb.append(updateState);
        sb.append(", change ");
        if (z) {
            str = "success";
        } else {
            str = "failed";
        }
        sb.append(str);
        LIZIZ(StringBuilderCache.release(sb));
    }
}
