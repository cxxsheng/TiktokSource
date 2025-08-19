package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.MusicModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750500TPh implements InterfaceC749240TKl<MusicModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public MusicModel LIZJ() {
        return this.LIZ.getEditMusicModel();
    }

    public C750500TPh(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
