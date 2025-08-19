package X;

import android.content.Context;
import android.view.OrientationEventListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HRS extends OrientationEventListener {
    public final C1HRF LIZ;

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        if (i > 45 && i <= 315) {
            if (46 <= i) {
                if (i < 136) {
                    i = 90;
                } else if (i < 226) {
                    i = 180;
                } else {
                    i = 270;
                }
            }
        } else {
            i = 0;
        }
        this.LIZ.LJI(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HRS(Context context, C1HRF mListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
    }
}
