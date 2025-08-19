package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YIN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(final View view, final int i, final int i2, final boolean z) {
        final View viewLIZ = C881390Yb8.LIZ(view);
        final SearchTouchDelegate searchTouchDelegate = new SearchTouchDelegate();
        if (viewLIZ != null) {
            viewLIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0XrL
                public final /* synthetic */ boolean e = false;

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    int width;
                    int height;
                    SearchTouchDelegate searchTouchDelegate2 = searchTouchDelegate;
                    View view3 = view;
                    if (z) {
                        Intrinsics.checkNotNull(view3);
                        width = view3.getWidth();
                    } else {
                        width = i;
                    }
                    if (this.e) {
                        View view4 = view;
                        Intrinsics.checkNotNull(view4);
                        height = view4.getHeight();
                    } else {
                        height = i2;
                    }
                    SearchTouchDelegate.LIZJ(searchTouchDelegate2, view3, width, height, viewLIZ, null, 16);
                    viewLIZ.removeOnLayoutChangeListener(this);
                }
            });
        }
    }

    public static SearchTouchDelegate LIZ(final View view, View view2, final int i, final int i2, final boolean z, final boolean z2) {
        final View viewLIZ = view2;
        if (viewLIZ == null) {
            viewLIZ = C881390Yb8.LIZ(view);
        }
        final SearchTouchDelegate searchTouchDelegate = new SearchTouchDelegate();
        if (viewLIZ != null) {
            viewLIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0XrJ
                public final /* synthetic */ boolean f = false;

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    int width;
                    int height;
                    View view4;
                    if (!z2 || ((view4 = view) != null && view4.getVisibility() == 0)) {
                        SearchTouchDelegate searchTouchDelegate2 = searchTouchDelegate;
                        View view5 = view;
                        if (z) {
                            Intrinsics.checkNotNull(view5);
                            width = view5.getWidth();
                        } else {
                            width = i;
                        }
                        if (this.f) {
                            View view6 = view;
                            Intrinsics.checkNotNull(view6);
                            height = view6.getHeight();
                        } else {
                            height = i2;
                        }
                        SearchTouchDelegate.LIZJ(searchTouchDelegate2, view5, width, height, viewLIZ, null, 16);
                        viewLIZ.removeOnLayoutChangeListener(this);
                    }
                }
            });
        }
        return searchTouchDelegate;
    }

    public static void LIZIZ(final int i, final int i2, final int i3, final int i4, final View view, View view2) {
        final View viewLIZ = view2;
        if (viewLIZ == null) {
            viewLIZ = C881390Yb8.LIZ(view);
        }
        final SearchTouchDelegate searchTouchDelegate = new SearchTouchDelegate();
        if (viewLIZ != null) {
            viewLIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0YIR
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view3, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                    SearchTouchDelegate.LIZIZ(searchTouchDelegate, view, i, i2, i3, i4, viewLIZ, null, false, false, 448);
                    viewLIZ.removeOnLayoutChangeListener(this);
                }
            });
        }
    }
}
