package X;

import android.graphics.RectF;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC333320CvH {
    public final View LIZ;
    public final C333310CvG LIZIZ;

    public abstract boolean LIZ(int i);

    public void LIZIZ(RectF rectF) {
    }

    public void LIZJ(boolean z) {
    }

    public void LIZLLL(boolean z) {
    }

    public AbstractC333320CvH(View view, C333310CvG config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = view;
        this.LIZIZ = config;
    }
}
