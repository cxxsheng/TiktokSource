package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591440N1n implements InterfaceC591450N1o {
    public static final C591440N1n LIZIZ = new C591440N1n();
    public final /* synthetic */ InterfaceC591450N1o LIZ = C591760N2t.LIZIZ.getIHybridHostUIService();

    @Override // X.InterfaceC591450N1o
    public final void showToast(Context context, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ.showToast(context, content);
    }
}
