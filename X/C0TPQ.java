package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.ug.UgModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPQ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPQ implements InterfaceC749250TKm<UgModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPQ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(UgModel ugModel) {
        UgModel ugModel2 = ugModel;
        if (ugModel2 != null) {
            this.LIZ.ugData = ugModel2.getUgData();
        }
    }
}
