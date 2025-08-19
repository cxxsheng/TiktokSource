package X;

import X.C1457790nvi;
import android.view.View;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1458000nw3<M extends IBaseLiveMessage, D extends C1457790nvi<M>> {
    public final View LIZ;

    public abstract boolean LIZ(D d);

    public abstract void LIZIZ(View view);

    public abstract long LIZJ();

    public AbstractC1458000nw3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        LIZIZ(view);
    }
}
