package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650150PVi extends C0PW2 {
    public KtvMusic LIZ;
    public long LIZIZ;

    @Override // X.C0PW2
    public final KtvMusic LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C0PW2
    public final Long LIZ() {
        return Long.valueOf(this.LIZIZ);
    }

    public C650150PVi(KtvMusic music, long j) {
        Intrinsics.checkNotNullParameter(music, "music");
        this.LIZ = music;
        this.LIZIZ = j;
    }
}
