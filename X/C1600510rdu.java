package X;

import android.view.View;
import com.bytedance.live.artist.render.RenderEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600510rdu {
    public static final void LIZ(RenderEntity renderEntity, final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(renderEntity, "<this>");
        renderEntity.LIZ(InterfaceC1602210rge.class, new InterfaceC1602210rge() { // from class: X.0rdv
            @Override // X.InterfaceC1602210rge
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(view);
                }
            }
        });
    }
}
