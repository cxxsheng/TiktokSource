package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPR implements InterfaceC749240TKl<SocialData> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public SocialData LIZJ() {
        return this.LIZ.getSocialData();
    }

    public C0TPR(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
