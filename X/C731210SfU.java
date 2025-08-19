package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;

/* renamed from: X.0SfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731210SfU implements C16YW {
    public final /* synthetic */ VEVideoPublishEditActivity LIZ;

    @Override // X.C16YW
    public final String LIZIZ() {
        return this.LIZ.r.poiData;
    }

    @Override // X.C16YW
    public final C16F2 getCallback() {
        return new C16F2() { // from class: X.0SfV
            @Override // X.C16F2
            public final void onSuccess(String str, String str2) {
                VideoPublishEditModel videoPublishEditModel = this.LIZ.LIZ.r;
                videoPublishEditModel.poiIdsFromZipUri = str;
                videoPublishEditModel.poiAwemeTag = str2;
            }
        };
    }

    @Override // X.C16YW
    public final boolean LIZ() {
        return this.LIZ.r.isMediaFromGallery();
    }

    public C731210SfU(VEVideoPublishEditActivity vEVideoPublishEditActivity) {
        this.LIZ = vEVideoPublishEditActivity;
    }
}
