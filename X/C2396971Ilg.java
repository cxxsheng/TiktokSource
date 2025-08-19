package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ilg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396971Ilg extends AbstractC1404940mYT implements InterfaceC1400690mRc, InterfaceC2397041Iln {
    public final /* synthetic */ C2396961Ilf LIZJ;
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

    @Override // X.InterfaceC1400700mRd
    public final Uri LJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZJ.LJ(scene);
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

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        String momentType;
        IMomentPublishModel iMomentPublishModel = this.LIZLLL;
        if (!iMomentPublishModel.isValid() || (momentType = iMomentPublishModel.getMomentType()) == null) {
            return "";
        }
        return momentType;
    }

    public C2396971Ilg(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZJ = new C2396961Ilf(publishModel);
        this.LIZLLL = publishModel;
        this.LJ = "moment_fake_draft_";
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2396971Ilg)) {
            return false;
        }
        return Intrinsics.areEqual(((C2396971Ilg) obj).LIZLLL, this.LIZLLL);
    }

    @Override // X.AbstractC1404940mYT
    public final void LJJII(Aweme baseMockAweme, IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(baseMockAweme, "baseMockAweme");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        baseMockAweme.cfItemType = 7;
    }
}
