package X;

import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670200QAl {
    public final InterfaceC670190QAk LIZ;

    public final C668960Q5r LIZ() {
        IKtvComponentFeedView ktvComponentFeedView = this.LIZ.getKtvComponentFeedView();
        if (ktvComponentFeedView != null) {
            return new C668960Q5r(ktvComponentFeedView);
        }
        return null;
    }

    public C670200QAl(InterfaceC670190QAk original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
