package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.SmartMovieModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750360TOt implements InterfaceC749250TKm<SmartMovieModel> {
    public final VideoPublishEditModel LIZ;

    public C750360TOt(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(SmartMovieModel smartMovieModel) {
        SmartMovieModel smartMovieModel2 = smartMovieModel;
        if (smartMovieModel2 != null) {
            this.LIZ.smartMovieSelectedMedia = new ArrayList<>(smartMovieModel2.getSmSelectedMedia());
            this.LIZ.nleDraftPath = smartMovieModel2.getNleDraftPath();
        }
    }
}
