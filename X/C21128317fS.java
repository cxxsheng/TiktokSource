package X;

import android.os.FileObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21128317fS implements InterfaceC21128617fV {
    public final FileObserver LIZ;

    @Override // X.InterfaceC21128617fV
    public final void LIZ() {
        this.LIZ.stopWatching();
    }

    public final void LIZIZ() {
        this.LIZ.startWatching();
    }

    public C21128317fS(FileObserverC21128417fT fileObserver) {
        Intrinsics.checkNotNullParameter(fileObserver, "fileObserver");
        this.LIZ = fileObserver;
    }
}
