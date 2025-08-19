package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWB extends C0PW9 {
    public final C0PWD LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PWB(MusicPanel currentMusic, C0PWD snapshot) {
        super(currentMusic, "Paused");
        Intrinsics.checkNotNullParameter(currentMusic, "currentMusic");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.LIZJ = snapshot;
    }
}
