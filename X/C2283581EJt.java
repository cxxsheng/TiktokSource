package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyTrimTrackClipView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283581EJt {
    public final UnifyTrimTrackClipView LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public static void LIZ(float f, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = (int) f;
        view.requestLayout();
    }

    public C2283581EJt(UnifyTrimTrackClipView trackClipView, int i) {
        Intrinsics.checkNotNullParameter(trackClipView, "trackClipView");
        this.LIZ = trackClipView;
        this.LIZIZ = i;
        this.LIZJ = C0OEG.e;
    }
}
