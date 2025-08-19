package X;

import android.app.Application;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* renamed from: X.0TU4, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0TU4 implements C0TU9 {
    public final C705370Reu LIZIZ;
    public int LIZLLL;
    public VideoPublishEditModel LJ;
    public ExtractFramesModel LIZ = new ExtractFramesModel(LIZ());
    public String LIZJ = UUID.randomUUID().toString();

    public abstract List<C0TRS> LIZIZ();

    public boolean LIZLLL() {
        return !(this instanceof C751600TTn);
    }

    public void LJII() {
        C697720RIh.LIZIZ(1, "extracting_frame");
    }

    public static boolean LIZJ() {
        if (C019M.LIZ() == 0) {
            return true;
        }
        return false;
    }

    public void LJFF() {
        this.LIZ = new ExtractFramesModel(LIZ());
        this.LIZJ = UUID.randomUUID().toString();
    }

    public C0TU4(Application application) {
        this.LIZIZ = new C705370Reu(application);
    }

    public void LJI(C0TUA c0tua) {
        C697720RIh.LIZ(1, "extracting_frame", LIZ());
        if (!LIZJ()) {
            c0tua.LIZ(false);
            return;
        }
        this.LIZIZ.LIZLLL(LIZ(), this.LIZJ);
        this.LIZ.setExtractFramesDir(this.LIZIZ.LIZIZ);
        this.LIZ.addFrameSegment(new ArrayList<>());
    }

    public void LJ(int i, String str) {
        UploadFrameMonitorHelper.LJIJ(this.LIZLLL, str, this.LJ, i);
    }
}
