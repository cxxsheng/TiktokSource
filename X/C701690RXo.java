package X;

import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;

/* renamed from: X.0RXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701690RXo implements C1DRB {
    public static C701690RXo LJIILLIIL;
    public static boolean LJIIZILJ;
    public AVMusic LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public AVNationalTask LIZLLL;
    public VideoBindMaterial LJ;
    public C701360RWh LJFF;
    public String LJI;
    public int LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public CreationData LJIIL;
    public NLEModel LJIILIIL;
    public CreationData LJIILJJIL;
    public RecordScene LJIILL;

    public final C701360RWh LIZIZ() {
        return this.LJFF;
    }

    public final AVNationalTask LIZJ() {
        return this.LIZLLL;
    }

    public final VideoBindMaterial LIZLLL() {
        return this.LJ;
    }

    @Override // X.C1DRB
    public final AVMusic getCurMusic() {
        return this.LIZ;
    }

    public static C701690RXo LJ() {
        if (LJIILLIIL == null) {
            synchronized (C701690RXo.class) {
                if (LJIILLIIL == null) {
                    LJIILLIIL = new C701690RXo();
                }
            }
        }
        return LJIILLIIL;
    }

    @Override // X.C1DRB
    public final void LIZ(AVMusic aVMusic) {
        LJI(aVMusic, false);
    }

    public static void LJFF(RecordScene recordScene) {
        ExtractFramesModel extractFramesModel;
        if (recordScene != null && (extractFramesModel = recordScene.extractFramesModel) != null) {
            extractFramesModel.removeFileAndResetData();
        }
    }

    public final void LJI(AVMusic aVMusic, boolean z) {
        this.LIZ = aVMusic;
        this.LIZJ = z;
        if (aVMusic != null && !TextUtils.isEmpty(aVMusic.path) && aVMusic.path.startsWith("http")) {
            C1G59.LIZJ(C1776250wDM.LIZIZ, "music path is URL");
        }
    }
}
