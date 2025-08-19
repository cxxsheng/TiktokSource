package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750120TNv implements InterfaceC749240TKl<BeautyModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public BeautyModel LIZJ() {
        return this.LIZ.getBeautyModel();
    }

    public C750120TNv(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
