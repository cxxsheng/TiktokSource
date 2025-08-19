package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;

/* renamed from: X.0LVQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVQ implements C0LVM {
    public final CompletableDeferred<C0LVM> LIZ;

    public C0LVQ(CompletableDeferred<C0LVM> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
    }
}
