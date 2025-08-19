package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879530ytw implements InterfaceC1879520ytv {
    public final WeakReference<Context> LIZ;
    public InterfaceC1879520ytv LIZIZ;

    @Override // X.InterfaceC1879520ytv
    public final void LIZ(AVMusic aVMusic, boolean z) {
        InterfaceC1879520ytv interfaceC1879520ytv = this.LIZIZ;
        if (interfaceC1879520ytv != null) {
            interfaceC1879520ytv.LIZ(aVMusic, z);
        }
    }

    @Override // X.InterfaceC1879520ytv
    public final void LIZIZ(AVMusic aVMusic, boolean z) {
        InterfaceC1879520ytv interfaceC1879520ytv = this.LIZIZ;
        if (interfaceC1879520ytv != null) {
            interfaceC1879520ytv.LIZIZ(aVMusic, z);
        }
    }

    public C1879530ytw(InterfaceC1879520ytv interfaceC1879520ytv, WeakReference context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = interfaceC1879520ytv;
    }
}
