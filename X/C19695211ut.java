package X;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19695211ut {
    public final String LIZ;
    public final C19694311uk LIZIZ;
    public final WeakReference<View> LIZJ;

    public C19695211ut(String nodeKey, C19694311uk paramNode, WeakReference<View> rootView) {
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        Intrinsics.checkNotNullParameter(paramNode, "paramNode");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = nodeKey;
        this.LIZIZ = paramNode;
        this.LIZJ = rootView;
    }
}
