package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.046B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C046B {
    public static final void LIZ(final int i, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046A
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UnitUtils.dp2px(i));
            }
        });
        itemView.setClipToOutline(true);
    }
}
