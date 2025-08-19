package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PW9, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PW9 extends C0PVZ {
    public final MusicPanel LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PW9(MusicPanel currentMusic, String tag) {
        super(tag);
        Intrinsics.checkNotNullParameter(currentMusic, "currentMusic");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZIZ = currentMusic;
    }
}
