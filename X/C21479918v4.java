package X;

import Y.ARunnableS380S0100000_44;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ad.sdk.api.video.AdVideoDisplayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21479918v4 {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public AdVideoDisplayMode LJFF;
    public final ARunnableS380S0100000_44 LJI;

    public C21479918v4(FrameLayout containerView, View view) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = view;
        this.LJFF = AdVideoDisplayMode.DEFAULT;
        this.LJI = new ARunnableS380S0100000_44(this, 101);
    }
}
