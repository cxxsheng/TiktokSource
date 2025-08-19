package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752240TVz extends BaseEffectDownloadHandler<Effect> {
    public final String LIZIZ = "advanced_edit_transition";

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJ(Effect effect) {
        Effect obj = effect;
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.getEffect_id();
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJI(Effect effect) {
        Effect obj = effect;
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.getUnzipPath();
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final List<Effect> LJFF(AwemeDraft draft) {
        List<Effect> transitionEffectList;
        Intrinsics.checkNotNullParameter(draft, "draft");
        AdvanceEditorModel advanceEditorModel = draft.LJJIJ().getAdvanceEditorModel();
        if (advanceEditorModel == null || (transitionEffectList = advanceEditorModel.getTransitionEffectList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return transitionEffectList;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final void LJIILIIL(Effect obj, String path) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(path, "path");
    }
}
