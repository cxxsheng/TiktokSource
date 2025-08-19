package X;

import android.net.Uri;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.closefriends.settings.MomentAudioReplaceVideoByDraft;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406650mbE implements InterfaceC1400690mRc, InterfaceC1400620mRV, InterfaceC1402560mUd {
    public final /* synthetic */ C1406660mbF LIZ;
    public final Aweme LIZIZ;
    public final InterfaceC1402570mUe LIZJ;
    public final Video LIZLLL;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1400810mRo
    public final List<Float> LIZLLL() {
        return this.LIZ.LIZLLL();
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

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // X.InterfaceC1400810mRo
    public final Uri LJIJ(IMomentPost.SCENE scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJIJ(scene);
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

    @Override // X.InterfaceC1400810mRo
    public final long getDuration() {
        return this.LIZ.getDuration();
    }

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        this.LIZ.getClass();
        return 0;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        this.LIZ.getClass();
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        return this.LIZ.id();
    }

    @Override // X.InterfaceC1400690mRc
    public final Aweme LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2306571FAe
    public final long LJIIJ() {
        return this.LIZ.LIZIZ.cfTextTtl;
    }

    @Override // X.InterfaceC1400690mRc
    public final String LJIIJJI() {
        return C1400680mRb.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZ.LIZ.LIZJ;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        C1406660mbF c1406660mbF = this.LIZ;
        c1406660mbF.getClass();
        return C1400580mRR.LIZIZ(c1406660mbF);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZ.LIZ.LIZJ = i;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        this.LIZ.getClass();
        return C1400580mRR.LIZ(i, i2);
    }

    public C1406650mbE(Aweme aweme, C2396891IlY c2396891IlY) {
        C2396891IlY c2396891IlY2;
        Aweme awemeLJJIFFI;
        Video video;
        VideoUrlModel playAddr;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = null;
        if (c2396891IlY != null && c2396891IlY.isValid()) {
            c2396891IlY2 = c2396891IlY;
        } else {
            c2396891IlY2 = null;
        }
        this.LIZ = new C1406660mbF(aweme, c2396891IlY2);
        this.LIZIZ = aweme;
        this.LIZJ = c2396891IlY;
        if ((c2396891IlY instanceof C2396891IlY) && c2396891IlY != null) {
            awemeLJJIFFI = c2396891IlY.LJJIFFI();
        } else {
            awemeLJJIFFI = null;
        }
        if (awemeLJJIFFI != null && (video = awemeLJJIFFI.getVideo()) != null && (playAddr = video.getPlayAddr()) != null && (urlList = playAddr.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        }
        if (((Boolean) MomentAudioReplaceVideoByDraft.LIZ.getValue()).booleanValue() && str != null && str.length() != 0 && new File(str).exists()) {
            this.LIZLLL = aweme.getVideo();
            aweme.setVideo(awemeLJJIFFI.getVideo());
            ALog.i("MomentAudioPostAweme", "replace aweme video by draft ");
        }
    }
}
