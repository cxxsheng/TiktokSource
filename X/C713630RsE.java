package X;

import Y.AObjectS497S0100000_17;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;

/* renamed from: X.0RsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C713630RsE implements IDraftSaveCallback {
    public final /* synthetic */ AwemeDraft LIZ;
    public final /* synthetic */ C713640RsF LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
    public final void onDraftSaveSuccess() {
        this.LIZIZ.LIZJ.v4();
        C713640RsF c713640RsF = this.LIZIZ;
        if (c713640RsF.LIZ) {
            C0S8H c0s8h = C0S8H.LIZ;
            VEVideoPublishEditActivity vEVideoPublishEditActivity = c713640RsF.LIZJ;
            C0S8C c0s8c = new C0S8C(vEVideoPublishEditActivity, vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.z, vEVideoPublishEditActivity.o, this.LIZ, new AObjectS497S0100000_17(this, 9));
            c0s8h.getClass();
            C0S8H.LIZ(c0s8c);
            this.LIZIZ.LIZJ.f12409Y.LIZIZ("save_draft");
            return;
        }
        VEVideoPublishEditActivity vEVideoPublishEditActivity2 = c713640RsF.LIZJ;
        CreativeStyleToastFactory.LIZJ(vEVideoPublishEditActivity2, vEVideoPublishEditActivity2.getString(R.string.__res_0x7f11658b));
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
    public final void onDraftSaveFailed(String str) {
        this.LIZIZ.LIZJ.r.setSaveTypeNormal();
        CreativeStyleToastFactory.LIZJ(this.LIZIZ.LIZJ.getApplicationContext(), this.LIZIZ.LIZJ.getString(R.string.__res_0x7f117745));
    }

    public C713630RsE(C713640RsF c713640RsF, AwemeDraft awemeDraft) {
        this.LIZIZ = c713640RsF;
        this.LIZ = awemeDraft;
    }
}
