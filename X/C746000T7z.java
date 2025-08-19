package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.interest.uploader.image.ImageXUploader$upload$1;
import com.bytedance.ies.ugc.aweme.interest.uploader.image.UploadException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDImageXUploader;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0T7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746000T7z extends AbstractC745950T7u<C745940T7t> {
    public final C745940T7t LIZJ;
    public final CoroutineScope LIZLLL;
    public BDImageXUploader LJ;

    public C746000T7z(C745940T7t imageMedia) {
        Intrinsics.checkNotNullParameter(imageMedia, "imageMedia");
        this.LIZJ = imageMedia;
        this.LIZLLL = CoroutineScopeKt.MainScope();
    }

    @Override // X.AbstractC745950T7u
    public final void LIZ(C745990T7y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZJ.LIZ.isEmpty()) {
            listener.LJ(new UploadException(2, "upload image list is empty!", null));
            return;
        }
        try {
            this.LJ = new BDImageXUploader();
            BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, null, null, new ImageXUploader$upload$1(listener, this, null), 3, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.int27.upl.ima.ima68", "up", "java/lang/Throwable", ProfileManager.VERSION);
            listener.LJ(new UploadException(3, "init BDImageXUploader failed!", null));
        }
    }
}
