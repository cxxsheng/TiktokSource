package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.facebook.drawee.view.SimpleDraweeView;

/* renamed from: X.08La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2143108La {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final float f, SimpleDraweeView simpleDraweeView, boolean z) {
        ViewOutlineProvider viewOutlineProvider;
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.setClipToOutline(z);
        if (z) {
            viewOutlineProvider = new ViewOutlineProvider() { // from class: X.08JH
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (view != null && outline != null) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f);
                    }
                }
            };
        } else {
            viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
        }
        simpleDraweeView.setOutlineProvider(viewOutlineProvider);
    }
}
