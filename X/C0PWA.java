package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWA extends C0PW9 {
    public final C0PV8 LIZJ;
    public final C0PWD LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PWA(MusicPanel currentMusic, C0PV8 c0pv8, C0PWD snapshot) {
        super(currentMusic, "Singing");
        Intrinsics.checkNotNullParameter(currentMusic, "currentMusic");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.LIZJ = c0pv8;
        this.LIZLLL = snapshot;
    }
}
