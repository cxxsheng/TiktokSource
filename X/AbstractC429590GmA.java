package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC429590GmA<T> {
    public abstract T LIZ(AwemeDraft awemeDraft);

    public abstract Function1<T, Object> LIZIZ();

    public final void LIZJ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        LIZIZ().invoke(LIZ(draft));
    }
}
