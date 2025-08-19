package X;

import Y.ACallableS404S0100000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS41S0110000_17;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import java.io.Serializable;

/* renamed from: X.0RsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713640RsF extends C709510Rla {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ DraftSaveFrom LIZIZ;
    public final /* synthetic */ VEVideoPublishEditActivity LIZJ;

    @Override // X.C709510Rla, X.InterfaceC709950RmI
    public final void LIZJ() {
        this.LIZJ.H = this.LIZ;
    }

    @Override // X.C709510Rla, X.InterfaceC709950RmI
    public final Task<Void> LIZ() {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = this.LIZJ;
        vEVideoPublishEditActivity.getClass();
        return Task.callInBackground(new ACallableS404S0100000_17(vEVideoPublishEditActivity, 3));
    }

    @Override // X.C709510Rla, X.InterfaceC709950RmI
    public final boolean LIZIZ(C709730Rlw c709730Rlw) {
        VideoPublishEditModel videoPublishEditModel;
        this.LIZJ.N.LLLLZIL();
        Serializable serializableExtra = c709730Rlw.LIZJ.getSerializableExtra("args");
        if (serializableExtra instanceof VideoPublishEditModel) {
            videoPublishEditModel = (VideoPublishEditModel) serializableExtra;
        } else {
            videoPublishEditModel = null;
        }
        if (videoPublishEditModel == null) {
            this.LIZJ.r.setSaveTypeNormal();
            CreativeStyleToastFactory.LIZJ(this.LIZJ.getApplicationContext(), this.LIZJ.getString(R.string.__res_0x7f117745));
            return true;
        }
        if (C416000GCt.LIZ()) {
            C415950GCo.LIZ(videoPublishEditModel, this.LIZIZ, DraftVisibility.VISIBLE, new AObjectS41S0110000_17(this, this.LIZ, 1), new AObjectS308S0100000_17(this, 18));
            return true;
        }
        AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(videoPublishEditModel);
        awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
        C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(this.LIZIZ, awemeDraftLIZLLL, videoPublishEditModel, DraftVisibility.VISIBLE);
        C713630RsE c713630RsE = new C713630RsE(this, awemeDraftLIZLLL);
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJIJJLI(true, c426320Ggt, c713630RsE);
        return true;
    }

    public C713640RsF(VEVideoPublishEditActivity vEVideoPublishEditActivity, boolean z, DraftSaveFrom draftSaveFrom) {
        this.LIZJ = vEVideoPublishEditActivity;
        this.LIZ = z;
        this.LIZIZ = draftSaveFrom;
    }
}
