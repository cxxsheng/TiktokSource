package X;

import android.content.Context;
import com.bytedance.android.ec.core.utils.OnECScreenCaptureListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E0Q, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E0Q {
    public final InterfaceC359500DwP LIZ;
    public final Context LIZIZ;
    public final C0E0R LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0E0R] */
    public C0E0Q(InterfaceC359500DwP tracker, Context context) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = tracker;
        this.LIZIZ = context;
        this.LIZJ = new OnECScreenCaptureListener() { // from class: X.0E0R
            @Override // com.bytedance.android.ec.core.utils.OnECScreenCaptureListener
            public final void onChange(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                this.LIZ.LIZ.LIZIZ();
            }
        };
    }
}
