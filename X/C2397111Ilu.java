package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ilu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2397111Ilu implements InterfaceC1400690mRc, IMomentPost, InterfaceC1400710mRe, InterfaceC1400620mRV {
    public final /* synthetic */ C2397101Ilt LIZ;
    public final Aweme LIZIZ;
    public final InterfaceC2396941Ild LIZJ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC1401270mSY
    public final boolean LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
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
        return this.LIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return this.LIZ.LJIILLIIL(i, i2);
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // X.InterfaceC1400710mRe
    public final Uri LJIJI(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJIJI(scene);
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
        return this.LIZ.getHeight();
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        return this.LIZ.getWidth();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        return this.LIZ.id();
    }

    @Override // X.InterfaceC1400690mRc
    public final Aweme LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1400690mRc
    public final String LJIIJJI() {
        return C1400680mRb.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZ.LIZ.LIZJ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ, this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZ.LIZ.LIZJ = i;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2397111Ilu)) {
            return false;
        }
        C2397111Ilu c2397111Ilu = (C2397111Ilu) obj;
        if (!Intrinsics.areEqual(c2397111Ilu.LIZIZ, this.LIZIZ) || !Intrinsics.areEqual(c2397111Ilu.LIZJ, this.LIZJ)) {
            return false;
        }
        return true;
    }

    public C2397111Ilu(Aweme aweme, C2396881IlX c2396881IlX) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = new C2397101Ilt(aweme, c2396881IlX);
        this.LIZIZ = aweme;
        this.LIZJ = c2396881IlX;
    }
}
