package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.widget.HSImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665870PxO {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final HSImageView LIZJ;
    public final InterfaceC665890PxQ LIZLLL;

    public C665870PxO(Context context, ViewGroup viewGroup, HSImageView hSImageView, InterfaceC665890PxQ callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = viewGroup;
        this.LIZJ = hSImageView;
        this.LIZLLL = callback;
    }
}
