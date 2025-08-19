package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModelKt;
import com.ss.ugc.aweme.NowPostInfo;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ilk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397011Ilk extends AbstractC1404940mYT implements InterfaceC1400690mRc, InterfaceC2397051Ilo {
    public final /* synthetic */ C2397001Ilj LIZJ;
    public final InterfaceC1400700mRd LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC1400870mRu
    public final InterfaceC1400570mRQ LIZ() {
        this.LIZJ.LIZ();
        return C1400560mRP.LIZ;
    }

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
        return this.LIZJ.LJFF();
    }

    @Override // X.InterfaceC1400870mRu
    public final Uri LJI(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZJ.LJI(scene);
    }

    @Override // X.InterfaceC1401270mSY
    public final boolean LJIIIIZZ() {
        this.LIZJ.LJIIIIZZ();
        return false;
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

    @Override // X.InterfaceC1400690mRc
    public final String LJIIJJI() {
        return C1400680mRb.LIZ(this);
    }

    @Override // X.AbstractC1404940mYT, X.InterfaceC1401630mT8
    public final IMomentPublishModel getPublishModel() {
        return this.LIZJ.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC1400700mRd
    public final Uri LJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZLLL.LJ(scene);
    }

    public C2397011Ilk(final IMomentPublishModel publishModel) {
        C1402440mUR c1402440mUR = new C1402440mUR(publishModel) { // from class: X.0mUI
            public final IMomentPublishModel LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(publishModel);
                Intrinsics.checkNotNullParameter(publishModel, "publishModel");
                this.LIZIZ = publishModel;
            }

            @Override // X.C1402440mUR, X.InterfaceC1400700mRd
            public final Uri LJ(IMomentPost.SCENE scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                String strBackFilePath = IMomentPublishModelKt.backFilePath(this.LIZIZ);
                if (strBackFilePath == null) {
                    strBackFilePath = "";
                }
                Uri uriFromFile = Uri.fromFile(new File(strBackFilePath));
                if (uriFromFile == null) {
                    Uri EMPTY = Uri.EMPTY;
                    Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                    return EMPTY;
                }
                return uriFromFile;
            }
        };
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZJ = new C2397001Ilj(publishModel);
        this.LIZLLL = c1402440mUR;
        this.LJ = "moment_fake_draft_";
    }

    @Override // X.AbstractC1404940mYT
    public final void LJJII(Aweme baseMockAweme, IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(baseMockAweme, "baseMockAweme");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        baseMockAweme.nowPostType = 1;
        NowPostInfo nowPostInfo = new NowPostInfo();
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        IMomentPost.SCENE scene = IMomentPost.SCENE.HIGH_RES;
        String string = LJ(scene).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        arrayList.add(string);
        urlModel.setUrlList(arrayList);
        nowPostInfo.backImage = urlModel;
        nowPostInfo.backImageThumbnail = urlModel;
        UrlModel urlModel2 = new UrlModel();
        ArrayList arrayList2 = new ArrayList();
        String string2 = LJI(scene).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        arrayList2.add(string2);
        urlModel2.setUrlList(arrayList2);
        nowPostInfo.frontImage = urlModel2;
        nowPostInfo.frontImageThumbnail = urlModel2;
        baseMockAweme.nowPostInfo = nowPostInfo;
    }
}
