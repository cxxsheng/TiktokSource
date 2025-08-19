package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661500PqL {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PqM] */
    public static final C661510PqM LIZ(final View view, final Function0 onStart) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        return new BaseControllerListener<Object>() { // from class: X.0PqM
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                View view2 = view;
                final Function0<Unit> function0 = onStart;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0JZe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        };
    }

    public static final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("midiEnhance_");
        sb.append(tag);
        ALogger.d(StringBuilderCache.release(sb), str);
    }
}
