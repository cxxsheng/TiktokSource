package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.audio.wave.util.AudioWaveHelper;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396901IlZ implements InterfaceC1402570mUe, IMomentPost, InterfaceC1401630mT8 {
    public final /* synthetic */ C1G2B LIZ;
    public final /* synthetic */ C2396931Ilc LIZIZ;
    public final IMomentPublishModel LIZJ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        this.LIZ.getClass();
        return "";
    }

    @Override // X.InterfaceC1401270mSY
    public final boolean LJIIIIZZ() {
        this.LIZ.getClass();
        return true;
    }

    @Override // X.InterfaceC2306571FAe
    public final long LJIIJ() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final IMomentPublishState.SCOPE LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final boolean LJIILJJIL() {
        this.LIZ.getClass();
        return true;
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean LJIILL() {
        return this.LIZIZ.LJIILL();
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final long LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final IMomentPost.UPLOAD_SOURCE LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final User author() {
        return this.LIZ.author();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String authorId() {
        return this.LIZ.authorId();
    }

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        return 0;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        return this.LIZ.id();
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean isPublishRunning() {
        return this.LIZIZ.isPublishRunning();
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean isValid() {
        return this.LIZIZ.isValid();
    }

    @Override // X.InterfaceC1401630mT8
    public final IMomentPublishModel getPublishModel() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return C1400580mRR.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC1400810mRo
    public final long getDuration() {
        return this.LIZJ.getVideoDuration();
    }

    @Override // X.InterfaceC1400810mRo
    public final List<Float> LIZLLL() {
        List<Float> list = AudioWaveHelper.LIZ;
        return AudioWaveHelper.LIZIZ(this.LIZJ.getNotesMomentAudioWave());
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZ.LIZIZ = i;
    }

    public C2396901IlZ(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = new C1G2B(publishModel);
        this.LIZIZ = new C2396931Ilc(publishModel);
        this.LIZJ = publishModel;
    }

    @Override // X.InterfaceC1400810mRo
    public final Uri LJIJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String coverFilePath = this.LIZJ.getCoverFilePath();
        if (coverFilePath == null) {
            coverFilePath = "";
        }
        Uri uriFromFile = Uri.fromFile(new File(coverFilePath));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        return uriFromFile;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return C1400580mRR.LIZ(i, i2);
    }
}
