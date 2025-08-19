package X;

import android.view.SurfaceView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316760CNb implements C0COS {
    public final WeakReference<C0COS> a;

    @Override // X.C0COS
    public final SurfaceView LLLLLL() {
        C0COS c0cos = this.a.get();
        if (c0cos != null) {
            return c0cos.LLLLLL();
        }
        return null;
    }

    public C316760CNb(WeakReference<C0COS> callBackRef) {
        Intrinsics.checkNotNullParameter(callBackRef, "callBackRef");
        this.a = callBackRef;
    }
}
