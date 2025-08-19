package X;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426060GgT {
    public static final String LIZ(BriefAwemeDraft briefAwemeDraft) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(briefAwemeDraft, "<this>");
        C425890GgC c425890GgCLIZ = briefAwemeDraft.LIZ();
        if (c425890GgCLIZ == null || (strLIZIZ = c425890GgCLIZ.LIZIZ()) == null) {
            if (briefAwemeDraft instanceof AwemeDraft) {
                return ((AwemeDraft) briefAwemeDraft).LJJIII();
            }
            return null;
        }
        return strLIZIZ;
    }

    public static final AwemeDraft LIZIZ(BriefAwemeDraft briefAwemeDraft) {
        Intrinsics.checkNotNullParameter(briefAwemeDraft, "<this>");
        if (briefAwemeDraft instanceof AwemeDraft) {
            return (AwemeDraft) briefAwemeDraft;
        }
        AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(briefAwemeDraft.LIZIZ());
        if (awemeDraftQueryDraft != null) {
            awemeDraftQueryDraft.LJII(briefAwemeDraft.LIZ());
            return awemeDraftQueryDraft;
        }
        return null;
    }

    public static final Integer LIZJ(BriefAwemeDraft briefAwemeDraft) {
        Integer numLJIIIIZZ;
        Intrinsics.checkNotNullParameter(briefAwemeDraft, "<this>");
        C425890GgC c425890GgCLIZ = briefAwemeDraft.LIZ();
        if (c425890GgCLIZ == null || (numLJIIIIZZ = c425890GgCLIZ.LJIIIIZZ()) == null) {
            if (briefAwemeDraft instanceof AwemeDraft) {
                return Integer.valueOf(((AwemeDraft) briefAwemeDraft).LJLJLLL());
            }
            return null;
        }
        return numLJIIIIZZ;
    }
}
