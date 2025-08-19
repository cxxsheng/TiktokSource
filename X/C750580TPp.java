package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750580TPp extends AbstractC429590GmA<EditContextModel> {
    public final Function1<EditContextModel, Object> LIZ;
    public final CreationData LIZIZ;

    @Override // X.AbstractC429590GmA
    public final Function1<EditContextModel, Object> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC429590GmA
    public final EditContextModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (CreationReviewerExtKt.LLLFF(this.LIZIZ) && this.LIZIZ.getEditContextModel().getNeedShowChooseMusicScene() == null) {
            this.LIZIZ.getEditContextModel().setNeedShowChooseMusicScene(Boolean.FALSE);
        }
        return this.LIZIZ.getEditContextModel();
    }

    public C750580TPp(CreationData creationData, Function1 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = impl;
        this.LIZIZ = creationData;
    }
}
