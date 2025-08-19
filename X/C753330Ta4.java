package X;

import android.os.SystemClock;
import com.bytedance.wave.core.DispatchPath;
import com.ss.android.ugc.aweme.property.JXPrePublishNoEncryption;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.shortvideo.upload.terminal.WaitClickPublishTimeCounter;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniNormalUploadTask;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ta4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753330Ta4 implements BDVideoUploaderListener {
    public final /* synthetic */ InfiniNormalUploadTask LIZ;
    public final /* synthetic */ BDVideoUploader LIZIZ;
    public final /* synthetic */ C0R93 LIZJ;
    public final /* synthetic */ UploadAuthKeyConfig LIZLLL;
    public final /* synthetic */ CreationData LJ;
    public final /* synthetic */ C0T5N LJFF;

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final void onLog(int i, int i2, String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final String getStringFromExtern(int i) {
        C749120TJz c749120TJz = new C749120TJz(this.LJ, 0);
        return C0TRC.LIZIZ(c749120TJz.LJIIIIZZ, c749120TJz);
    }

    public final void LIZ(VideoCreation videoCreation) {
        C0T5N c0t5n;
        if (!JXPrePublishNoEncryption.LIZ() || (c0t5n = this.LJFF) == null || c0t5n.LIZ) {
            C748050TFw c748050TFw = C748050TFw.LIZ;
            C0T50 c0t50 = this.LIZ.c;
            if (c0t50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                c0t50 = null;
            }
            C748050TFw.LJIIZILJ(c0t50.LIZ.getCreationId(), videoCreation);
        }
        C1G59.LJIILIIL(C0GHI.LIZIZ, "InfiniNormalUploadTask | end");
        this.LIZJ.LIZIZ(new C0T4Z(videoCreation, this.LIZ.LJ()), false);
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final int videoUploadCheckNetState(int i, int i2) {
        return C532740Ko9.LIZ(this.LIZLLL.a, "SerialUpload");
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final void onUploadVideoStage(int i, long j) {
        if (i == 1003) {
            this.LIZ.j = SystemClock.uptimeMillis();
            ((WaitClickPublishTimeCounter) this.LIZ.f13707m.getValue()).LIZJ();
        }
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) {
        C0T5N c0t5n;
        C0T40 c0t40;
        BDVideoInfo bDVideoInfo2 = bDVideoInfo;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && (c0t40 = this.LIZ.g) != null && c0t40.LIZ) {
                        this.LIZIZ.close();
                        if (bDVideoInfo2 == null) {
                            bDVideoInfo2 = new BDVideoInfo("", "", 0L, "", "", "", "");
                        }
                        bDVideoInfo2.mErrorCode = -39993L;
                        InterfaceC753430TaE interfaceC753430TaE = this.LIZ.f;
                        if (interfaceC753430TaE != null) {
                            interfaceC753430TaE.LIZ(new UploadException(bDVideoInfo2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (bDVideoInfo2 == null) {
                    this.LIZJ.LIZJ(-23305, new UploadException((BDVideoInfo) null));
                } else {
                    this.LIZJ.LIZJ((int) bDVideoInfo2.mErrorCode, new UploadException(bDVideoInfo2));
                }
                this.LIZIZ.close();
                return;
            }
            this.LIZJ.LIZ(new C753040TZb(j / 100), DispatchPath.OUTER);
            return;
        }
        if (bDVideoInfo2 == null) {
            this.LIZJ.LIZJ(-23305, new UploadException((BDVideoInfo) null));
        } else {
            this.LIZ.k = SystemClock.uptimeMillis();
            VideoCreation videoCreationLJ = C0TGC.LJ(bDVideoInfo2);
            if (JXPrePublishNoEncryption.LIZ() && (c0t5n = this.LJFF) != null && !c0t5n.LIZ) {
                String materialId = videoCreationLJ.getMaterialId();
                Intrinsics.checkNotNullExpressionValue(materialId, "getMaterialId(...)");
                C0G5Q.LIZIZ(materialId, new ALambdaS491S0200000_18(this, videoCreationLJ, 274), new ALambdaS491S0200000_18(this, videoCreationLJ, 275));
            } else {
                LIZ(videoCreationLJ);
            }
        }
        this.LIZIZ.close();
    }

    public C753330Ta4(InfiniNormalUploadTask infiniNormalUploadTask, BDVideoUploader bDVideoUploader, C0R93 c0r93, UploadAuthKeyConfig uploadAuthKeyConfig, CreationData creationData, C0T5N c0t5n) {
        this.LIZ = infiniNormalUploadTask;
        this.LIZIZ = bDVideoUploader;
        this.LIZJ = c0r93;
        this.LIZLLL = uploadAuthKeyConfig;
        this.LJ = creationData;
        this.LJFF = c0t5n;
    }
}
