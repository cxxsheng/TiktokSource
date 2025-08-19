package X;

import android.content.Context;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0y3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846840y3D {
    public final C1846860y3F LIZ;
    public final ActionsManager LIZIZ;

    public final void LIZ() {
        TimonTransmit.android_view_View_post(this.LIZ.LIZ, new Runnable() { // from class: X.0y3C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object parent = this.a.LIZ.LIZ.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
                if (bottomSheetBehaviorFrom != null) {
                    bottomSheetBehaviorFrom.setPeekHeight(this.a.LIZ.LIZ.getMeasuredHeight());
                }
            }
        });
    }

    public C1846840y3D(C1846860y3F data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = new ActionsManager(new InterfaceC945000aad() { // from class: X.0y3E
            @Override // X.InterfaceC945000aad
            public final void dismiss(String str) {
            }

            @Override // X.InterfaceC945000aad
            public final Context getContext() {
                return this.a.LIZ.LIZ.getContext();
            }
        }, data.LJIIJ, data.LIZJ, "", data.LIZLLL, null, data.LJI, null, null, null, null, null, 3968);
    }
}
