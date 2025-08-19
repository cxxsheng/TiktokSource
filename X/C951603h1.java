package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03h1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C951603h1 {
    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final float alpha = view.getAlpha();
        final float alpha2 = view.getAlpha() * 0.75f;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener(alpha, alpha2) { // from class: X.03h0
            public static final /* synthetic */ int c = 0;
            public final float a;
            public final float b;

            {
                this.a = alpha;
                this.b = alpha2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent event) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                int action = event.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    v.animate().alpha(this.a).setDuration(150L).start();
                    return false;
                }
                v.animate().alpha(this.b).setDuration(150L).start();
                return false;
            }
        });
    }
}
