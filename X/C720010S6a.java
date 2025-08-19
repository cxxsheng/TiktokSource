package X;

import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720010S6a {
    public static final boolean LIZ(VideoPublishEditModel model) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isIMForceConvertToImage && model.isCanvasPhoto()) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual("message_button", model.imEntrance);
        Lazy lazy = ImVideoPublishExperimentWrapper.LIZ;
        return IMProxy.get().getShootPublishShare().isSupportExchange(!(!z), model.conversationId, Boolean.valueOf(zAreEqual));
    }
}
