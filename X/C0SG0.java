package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SG0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SG0 {
    public final C0SG4 LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public float LJFF;
    public int LJI;

    public C0SG0(C0SG4 infiniDataDiffService) {
        Intrinsics.checkNotNullParameter(infiniDataDiffService, "infiniDataDiffService");
        this.LIZ = infiniDataDiffService;
        this.LIZIZ = "";
    }

    public final boolean LIZ(InfiniAudioModel newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (TextUtils.isEmpty(newData.getMusicId())) {
            return !TextUtils.isEmpty(this.LIZIZ);
        }
        if (this.LIZLLL != newData.getMusicStartTime() + newData.getMusicDuration() || this.LIZJ != newData.getMusicStartTime() || !this.LIZIZ.equals(newData.getMusicId())) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(InfiniAudioModel newData, InfiniPackData newPackData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        Intrinsics.checkNotNullParameter(newPackData, "newPackData");
        boolean zLIZIZ = this.LIZ.LIZIZ(newPackData, DataDiff$Stage.NLE_ONLY_AUDIO, C725300SQj.LIZIZ);
        if (LIZ(newData) || this.LJ != ((float) newData.getMusicModel().getVoiceVolume()) || this.LJFF != ((float) newData.getMusicModel().getMusicVolume()) || this.LJI != InfiniPackDataReviewerExtKt.LIZJ(newPackData) || zLIZIZ) {
            return true;
        }
        return false;
    }

    public final void LIZJ(InfiniAudioModel model, InfiniPackData pack) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (TextUtils.isEmpty(model.getMusicId())) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = model.getMusicId();
        }
        if (!TextUtils.isEmpty(model.getMusicFilePath())) {
            model.getMusicFilePath();
        }
        this.LIZJ = model.getMusicStartTime();
        this.LIZLLL = model.getMusicStartTime() + model.getMusicDuration();
        this.LJ = (float) model.getMusicModel().getVoiceVolume();
        this.LJFF = (float) model.getMusicModel().getMusicVolume();
        this.LJI = InfiniPackDataReviewerExtKt.LIZJ(pack);
        this.LIZ.LIZJ(pack, DataDiff$Stage.NLE_ONLY_AUDIO, C725300SQj.LIZIZ);
    }
}
