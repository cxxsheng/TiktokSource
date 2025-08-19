package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0I extends C0O0G<View, C0O0J> {
    public static final C0O0I LIZLLL = new C0O0I();

    @Override // X.C0O0G
    public final void LIZIZ(View v, C0O0J vo) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(vo, "vo");
    }

    @Override // X.C0O0G
    public final void LIZJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public C0O0I() {
        super(View.class, C0O0J.class, "");
    }

    @Override // X.C0O0G
    public final C0O0J LIZLLL(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return LIZ(jsonString);
    }
}
