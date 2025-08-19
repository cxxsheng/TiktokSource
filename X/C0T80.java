package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.interest.uploader.image.UploadException;
import com.bytedance.ies.ugc.aweme.interest.uploader.video.VideoUploader$upload$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.bduploader.BDVideoUploader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0T80, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T80 extends AbstractC745950T7u<C1997607lL> {
    public final C1997607lL LIZJ;
    public final CoroutineScope LIZLLL;
    public BDVideoUploader LJ;

    public final void LIZIZ() {
        BDVideoUploader bDVideoUploader = this.LJ;
        if (bDVideoUploader != null) {
            bDVideoUploader.close();
        }
        BDVideoUploader bDVideoUploader2 = this.LJ;
        if (bDVideoUploader2 != null) {
            bDVideoUploader2.setListener(null);
        }
        this.LJ = null;
    }

    public C0T80(C1997607lL videoMedia) {
        Intrinsics.checkNotNullParameter(videoMedia, "videoMedia");
        this.LIZJ = videoMedia;
        this.LIZLLL = CoroutineScopeKt.MainScope();
    }

    @Override // X.AbstractC745950T7u
    public final void LIZ(C745990T7y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.getClass();
        if (StringsKt__StringsKt.isBlank(null)) {
            listener.LJ(new UploadException(2, "upload video file is empty!", null));
            return;
        }
        try {
            this.LJ = new BDVideoUploader();
            BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new VideoUploader$upload$1(this, listener, null), 3, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.int27.upl.vi.vid66", "up", "java/lang/Throwable", ProfileManager.VERSION);
            listener.LJ(new UploadException(3, "init BDVideoUploader failed!", null));
            EnsureManager.ensureNotReachHere(th, "init BDVideoUploader failed");
        }
    }
}
