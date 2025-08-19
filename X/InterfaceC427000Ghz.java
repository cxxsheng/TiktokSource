package X;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;

/* renamed from: X.0Ghz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC427000Ghz {
    @Deprecated(message = "已废弃即将下线，勿用")
    void LIZ(DraftSaveFrom draftSaveFrom, AwemeDraft awemeDraft, boolean z, IDraftSaveCallback iDraftSaveCallback);

    List<AwemeDraft> LIZIZ(boolean z, boolean z2);

    void LIZJ(BriefAwemeDraft briefAwemeDraft, String str, boolean z, boolean z2);

    List<AwemeDraft> LIZLLL();

    @Deprecated(message = "已废弃即将下线，勿用")
    boolean LJ(int i, DraftVisibility draftVisibility, AwemeDraft awemeDraft);

    void LJFF(AwemeDraft awemeDraft);

    ExecutorService LJI();

    IDraftDataWatcher getDataWatcher();

    AwemeDraft queryDraft(String str);
}
