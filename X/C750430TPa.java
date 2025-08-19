package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750430TPa implements InterfaceC749240TKl<NearbyModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public NearbyModel LIZJ() {
        return this.LIZ.nearbyModel;
    }

    public C750430TPa(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
