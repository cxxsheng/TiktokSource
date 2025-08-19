package X;

import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181751AKc {
    public final int LIZ;
    public final boolean LIZIZ;
    public final VEEditor.SEEK_MODE LIZJ;
    public long LIZLLL;

    public C2181751AKc(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2181751AKc(long j, VEEditor.SEEK_MODE seekMode, InterfaceC730860Sev interfaceC730860Sev) {
        this(3, true);
        Intrinsics.checkNotNullParameter(seekMode, "seekMode");
        this.LIZLLL = j;
        this.LIZJ = seekMode;
    }
}
