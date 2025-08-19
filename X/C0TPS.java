package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPS implements InterfaceC749250TKm<SocialData> {
    public final VideoPublishEditModel LIZ;

    public C0TPS(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(SocialData socialData) {
        SocialData socialData2 = socialData;
        if (socialData2 != null) {
            this.LIZ.setSocialData(socialData2);
        }
    }
}
