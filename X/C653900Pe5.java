package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pe5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653900Pe5 {

    @SerializedName("draft_id")
    public final String LIZ;

    @SerializedName("song_model")
    public final C653870Pe2 LIZIZ;

    @SerializedName("video_model")
    public final C653550PdW LIZJ;

    @SerializedName("user_record_model")
    public C653890Pe4 LIZLLL;
    public List<C652880PcR> LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final C653890Pe4 LIZIZ() {
        return this.LIZLLL;
    }

    public final C653870Pe2 LIZJ() {
        return this.LIZIZ;
    }

    public final C653550PdW LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ(C653890Pe4 c653890Pe4) {
        Intrinsics.checkNotNullParameter(c653890Pe4, "<set-?>");
        this.LIZLLL = c653890Pe4;
    }

    public C653900Pe5(String draftId, C653870Pe2 songSourceModel, C653550PdW videoSourceModel) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(songSourceModel, "songSourceModel");
        Intrinsics.checkNotNullParameter(videoSourceModel, "videoSourceModel");
        this.LIZ = draftId;
        this.LIZIZ = songSourceModel;
        this.LIZJ = videoSourceModel;
        this.LIZLLL = new C653890Pe4();
    }
}
