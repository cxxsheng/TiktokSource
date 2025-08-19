package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.audio.wave.util.AudioWaveHelper;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.MomentPostImpByAweme;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AudioStruct;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406660mbF implements InterfaceC1402560mUd, IMomentPost {
    public final /* synthetic */ MomentPostImpByAweme LIZ;
    public final Aweme LIZIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        return this.LIZ.LJFF();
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
        return this.LIZ.LJIILJJIL();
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

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return C1400580mRR.LIZIZ(this);
    }

    @Override // X.InterfaceC2306571FAe
    public final long LJIIJ() {
        return this.LIZIZ.cfTextTtl;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC1400810mRo
    public final long getDuration() {
        int duration;
        Video video = this.LIZIZ.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        return duration;
    }

    @Override // X.InterfaceC1400810mRo
    public final List<Float> LIZLLL() {
        String str;
        AudioStruct audioStruct;
        List<Float> list = AudioWaveHelper.LIZ;
        Video video = this.LIZIZ.getVideo();
        if (video != null && (audioStruct = video.audio) != null) {
            str = audioStruct.audioWave;
        } else {
            str = null;
        }
        return AudioWaveHelper.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZ.LIZJ = i;
    }

    @Override // X.InterfaceC1400810mRo
    public final Uri LJIJ(IMomentPost.SCENE scene) {
        UrlModel cover;
        List<String> urlList;
        String str;
        UrlModel originCover;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C1406670mbG.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Video video = this.LIZIZ.getVideo();
                if (video != null && (originCover = video.getOriginCover()) != null && (urlList2 = originCover.getUrlList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                    if (str == null) {
                    }
                }
                str = "";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Video video2 = this.LIZIZ.getVideo();
            if (video2 != null && (cover = video2.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                if (str == null) {
                }
            }
            str = "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return C1400580mRR.LIZ(i, i2);
    }

    public C1406660mbF(Aweme aweme, InterfaceC1402570mUe interfaceC1402570mUe) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = new MomentPostImpByAweme((interfaceC1402570mUe == null || !interfaceC1402570mUe.isValid()) ? null : interfaceC1402570mUe, aweme);
        this.LIZIZ = aweme;
    }
}
