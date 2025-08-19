package X;

import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426320Ggt<T extends BaseShortVideoContext> {
    public final DraftSaveFrom LIZ;
    public final AwemeDraft LIZIZ;
    public final T LIZJ;
    public final DraftVisibility LIZLLL;

    public C426320Ggt(DraftSaveFrom saveFrom, AwemeDraft awemeDraft, T model, DraftVisibility draftVisibility) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = saveFrom;
        this.LIZIZ = awemeDraft;
        this.LIZJ = model;
        this.LIZLLL = draftVisibility;
    }
}
