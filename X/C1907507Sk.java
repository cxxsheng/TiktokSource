package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1907507Sk {
    public final DataCenter LIZ;
    public final C07ST LIZIZ;
    public final C07SU LIZJ;

    public C1907507Sk(Context context, DataCenter mDataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.LIZ = mDataCenter;
        this.LIZIZ = new C07ST(context);
        this.LIZJ = new C07SU(context);
    }
}
