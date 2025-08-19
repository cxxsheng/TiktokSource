package X;

import androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2;
import androidx.compose.foundation.gestures.ScrollableKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0Ear, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371620Ear implements InterfaceC371540Eaj {
    public InterfaceC384990EwQ<Float> LIZ;
    public final InterfaceC373180EdN LIZIZ;

    public C371620Ear() {
        throw null;
    }

    public C371620Ear(InterfaceC384990EwQ interfaceC384990EwQ) {
        C373290EdY c373290EdY = ScrollableKt.LJ;
        this.LIZ = interfaceC384990EwQ;
        this.LIZIZ = c373290EdY;
    }

    @Override // X.InterfaceC371540Eaj
    public final Object LIZ(C371520Eah c371520Eah, float f, Continuation continuation) {
        return BuildersKt.withContext(this.LIZIZ, new DefaultFlingBehavior$performFling$2(f, this, c371520Eah, null), continuation);
    }
}
