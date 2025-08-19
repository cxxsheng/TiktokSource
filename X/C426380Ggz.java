package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426380Ggz {
    public static final Set<String> LIZ() {
        HashSet hashSet = new HashSet();
        AsyncService.Companion companion = AsyncService.Companion;
        hashSet.addAll(((IExternalService) companion.from(IExternalService.class).ensureReady()).publishService().getPublishingDraftKey());
        String hideDraftCreationIdOnAutoRetry = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishService().getHideDraftCreationIdOnAutoRetry();
        if (hideDraftCreationIdOnAutoRetry != null) {
            hashSet.add(hideDraftCreationIdOnAutoRetry);
        }
        return hashSet;
    }

    public static final void LIZIZ(DraftSaveFrom newSaveFrom, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        Intrinsics.checkNotNullParameter(newSaveFrom, "newSaveFrom");
        if (newSaveFrom != DraftSaveFrom.QUIT_TASK) {
            awemeDraft.LLLII(newSaveFrom.getUniqueCode());
        }
    }
}
