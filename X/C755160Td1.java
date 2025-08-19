package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Td1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755160Td1 {
    public final NLETrack LIZ;
    public final AwemeDraft LIZIZ;

    public C755160Td1(NLETrack nTrack, AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(nTrack, "nTrack");
        Intrinsics.checkNotNullParameter(draft, "draft");
        this.LIZ = nTrack;
        this.LIZIZ = draft;
        if (nTrack.LJJLIIIJ()) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
