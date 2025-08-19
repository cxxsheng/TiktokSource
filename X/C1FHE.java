package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.dynamic.ui.DynamicPublishActivity;
import com.ss.android.ugc.dynamic.ui.DynamicPublishActivity$PublishController$addPublishCallback$1;
import com.ss.android.ugc.dynamic.ui.PublishState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FHE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FHE {
    public String LIZ;
    public AwemeDraft LIZIZ;
    public final /* synthetic */ DynamicPublishActivity LIZJ;

    public final void LIZ() {
        DynamicPublishActivity dynamicPublishActivity = this.LIZJ;
        if (!dynamicPublishActivity.s) {
            dynamicPublishActivity.q4(PublishState.Start.a);
        }
        AwemeDraft awemeDraft = this.LIZIZ;
        if (awemeDraft != null) {
            String strLJIIJ = C2268221DjV.LIZ().LJIIJJI().LJIIJ(RealStartPublishServiceFrom.DYNAMIC_PUBLISH_PAGE, awemeDraft, this.LIZJ);
            if (strLJIIJ != null) {
                this.LIZ = strLJIIJ;
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new DynamicPublishActivity$PublishController$addPublishCallback$1(this.LIZJ, this), this.LIZ);
            }
        }
    }

    public C1FHE(DynamicPublishActivity dynamicPublishActivity, String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        this.LIZJ = dynamicPublishActivity;
        this.LIZ = publishId;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new DynamicPublishActivity$PublishController$addPublishCallback$1(dynamicPublishActivity, this), this.LIZ);
    }
}
