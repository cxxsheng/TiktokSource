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
import java.io.File;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396881IlX extends AbstractC1404940mYT implements InterfaceC1400690mRc, InterfaceC2396941Ild {
    public final /* synthetic */ C2396911Ila LIZJ;
    public final IMomentPublishModel LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return this.LIZJ.LIZJ();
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

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZJ.LJIIIZ(i);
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

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return this.LIZJ.LJIILLIIL(i, i2);
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        return this.LIZJ.LJIIZILJ();
    }

    @Override // X.InterfaceC1400710mRe
    public final Uri LJIJI(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZJ.LJIJI(scene);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZJ.LJIJJ();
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

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        return this.LIZJ.getHeight();
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        return this.LIZJ.getWidth();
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

    public final int hashCode() {
        return Objects.hashCode(this.LIZLLL);
    }

    public C2396881IlX(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZJ = new C2396911Ila(publishModel);
        this.LIZLLL = publishModel;
        this.LJ = "moment_fake_draft_";
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2396881IlX)) {
            return false;
        }
        return Intrinsics.areEqual(((C2396881IlX) obj).LIZLLL, this.LIZLLL);
    }

    @Override // X.AbstractC1404940mYT
    public final void LJJII(Aweme baseMockAweme, IMomentPublishModel publishModel) {
        int iIntValue;
        int iIntValue2;
        String str;
        Intrinsics.checkNotNullParameter(baseMockAweme, "baseMockAweme");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Integer canvasWidth = publishModel.getCanvasWidth();
        if (canvasWidth != null) {
            iIntValue = canvasWidth.intValue();
        } else {
            iIntValue = 0;
        }
        Integer canvasHeight = publishModel.getCanvasHeight();
        if (canvasHeight != null) {
            iIntValue2 = canvasHeight.intValue();
        } else {
            iIntValue2 = 0;
        }
        baseMockAweme.cfItemType = 1;
        String coverFilePath = publishModel.getCoverFilePath();
        String str2 = "";
        if (coverFilePath == null) {
            coverFilePath = "";
        }
        Uri uriFromFile = Uri.fromFile(new File(coverFilePath));
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(uriFromFile.toString()));
        urlModel.setWidth(Integer.valueOf(iIntValue));
        urlModel.setHeight(Integer.valueOf(iIntValue2));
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
        videoUrlModel.setWidth(Integer.valueOf(iIntValue));
        videoUrlModel.setHeight(Integer.valueOf(iIntValue2));
        video.setCover(urlModel);
        video.setOriginCover(urlModel);
        video.setPlayAddr(videoUrlModel);
        video.setCover(urlModel);
        video.setOriginCover(urlModel);
        baseMockAweme.setVideo(video);
    }
}
