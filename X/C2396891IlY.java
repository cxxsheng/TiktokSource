package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.ugc.aweme.AudioStruct;
import java.io.File;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396891IlY extends AbstractC1404940mYT implements InterfaceC1400690mRc, InterfaceC1402570mUe {
    public final /* synthetic */ C2396901IlZ LIZJ;
    public final IMomentPublishModel LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC1400810mRo
    public final List<Float> LIZLLL() {
        return this.LIZJ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        this.LIZJ.LJFF();
        return "";
    }

    @Override // X.InterfaceC1401270mSY
    public final boolean LJIIIIZZ() {
        this.LIZJ.LJIIIIZZ();
        return true;
    }

    @Override // X.InterfaceC2306571FAe
    public final long LJIIJ() {
        this.LIZJ.getClass();
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final IMomentPublishState.SCOPE LJIIL() {
        return this.LIZJ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJIILIIL() {
        return this.LIZJ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final boolean LJIILJJIL() {
        this.LIZJ.LJIILJJIL();
        return true;
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean LJIILL() {
        return this.LIZJ.LJIILL();
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        return this.LIZJ.LJIIZILJ();
    }

    @Override // X.InterfaceC1400810mRo
    public final Uri LJIJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZJ.LJIJ(scene);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final long LJIJJLI() {
        return this.LIZJ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final IMomentPost.UPLOAD_SOURCE LJIL() {
        return this.LIZJ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final User author() {
        return this.LIZJ.author();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String authorId() {
        return this.LIZJ.authorId();
    }

    @Override // X.InterfaceC1400810mRo
    public final long getDuration() {
        return this.LIZJ.getDuration();
    }

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        this.LIZJ.getClass();
        return 0;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        this.LIZJ.getClass();
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        return this.LIZJ.id();
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean isPublishRunning() {
        return this.LIZJ.isPublishRunning();
    }

    @Override // X.InterfaceC1401630mT8
    public final boolean isValid() {
        return this.LIZJ.isValid();
    }

    @Override // X.AbstractC1404940mYT
    public final String LJJIII() {
        return this.LJ;
    }

    @Override // X.AbstractC1404940mYT, X.InterfaceC1401630mT8
    public final IMomentPublishModel getPublishModel() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1400690mRc
    public final String LJIIJJI() {
        return C1400680mRb.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZJ.LIZ.LIZIZ;
    }

    public final int hashCode() {
        return Objects.hashCode(this.LIZLLL);
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        C2396901IlZ c2396901IlZ = this.LIZJ;
        c2396901IlZ.getClass();
        return C1400580mRR.LIZIZ(c2396901IlZ);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZJ.LIZ.LIZIZ = i;
    }

    public C2396891IlY(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZJ = new C2396901IlZ(publishModel);
        this.LIZLLL = publishModel;
        this.LJ = "moment_fake_draft_";
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2396891IlY)) {
            return false;
        }
        return Intrinsics.areEqual(((C2396891IlY) obj).LIZLLL, this.LIZLLL);
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        this.LIZJ.getClass();
        return C1400580mRR.LIZ(i, i2);
    }

    @Override // X.AbstractC1404940mYT
    public final void LJJII(Aweme baseMockAweme, IMomentPublishModel publishModel) {
        String str;
        Intrinsics.checkNotNullParameter(baseMockAweme, "baseMockAweme");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        baseMockAweme.cfItemType = 9;
        String coverFilePath = publishModel.getCoverFilePath();
        String str2 = "";
        if (coverFilePath == null) {
            coverFilePath = "";
        }
        Uri uriFromFile = Uri.fromFile(new File(coverFilePath));
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(uriFromFile.toString()));
        urlModel.setWidth(0);
        urlModel.setHeight(0);
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setCodecType(0);
        String[] strArr = new String[1];
        String filePath = publishModel.getFilePath();
        if (filePath != null) {
            str2 = filePath;
        }
        strArr[0] = str2;
        videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strArr));
        videoUrlModel.setSourceId(publishModel.getPublishId());
        videoUrlModel.setUrlKey(publishModel.getPublishId());
        List<String> urlList = videoUrlModel.getUrlList();
        if (urlList != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str = null;
        }
        videoUrlModel.setUri(str);
        videoUrlModel.setWidth(0);
        videoUrlModel.setHeight(0);
        video.setCover(urlModel);
        video.setOriginCover(urlModel);
        video.setPlayAddr(videoUrlModel);
        video.setVideoLength(publishModel.getVideoDuration());
        video.setCover(urlModel);
        video.setOriginCover(urlModel);
        AudioStruct audioStruct = new AudioStruct();
        audioStruct.audioWave = publishModel.getNotesMomentAudioWave();
        video.audio = audioStruct;
        baseMockAweme.setVideo(video);
    }
}
