package X;

import android.widget.ImageView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ljf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555440Ljf {
    public final FrescoLoadParams LIZ;

    public final void LIZIZ(BaseControllerListener baseControllerListener) {
        this.LIZ.setFrescoDisplayListener(baseControllerListener);
    }

    public final void LIZJ(UrlModel urlModel) {
        this.LIZ.setUrlModel(urlModel);
    }

    public C555440Ljf(ImageView imageView) {
        this.LIZ = new FrescoLoadParams(imageView);
    }

    public final void LIZ(String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        this.LIZ.setCallerId(callerId);
    }
}
