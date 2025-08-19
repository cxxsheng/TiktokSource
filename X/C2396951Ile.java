package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ile, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396951Ile implements InterfaceC1401540mSz, IMomentPost, InterfaceC1400700mRd {
    public final /* synthetic */ C1G2B LIZ;
    public final /* synthetic */ C1402440mUR LIZIZ;
    public final IMomentPublishModel LIZJ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1400700mRd
    public final Uri LJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZIZ.LJ(scene);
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
        return this.LIZIZ.getHeight();
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        return this.LIZIZ.getWidth();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        return this.LIZ.id();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        C1402440mUR c1402440mUR = this.LIZIZ;
        c1402440mUR.getClass();
        return C1400580mRR.LIZIZ(c1402440mUR);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZ.LIZIZ = i;
    }

    public C2396951Ile(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = new C1G2B(publishModel);
        this.LIZIZ = new C1402440mUR(publishModel);
        this.LIZJ = publishModel;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        this.LIZIZ.getClass();
        return C1400580mRR.LIZ(i, i2);
    }
}
