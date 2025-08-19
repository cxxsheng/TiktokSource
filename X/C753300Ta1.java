package X;

import android.os.SystemClock;
import com.bytedance.wave.core.DispatchPath;
import com.ss.android.ugc.aweme.property.JXPrePublishNoEncryption;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.shortvideo.upload.terminal.WaitClickPublishTimeCounter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ta1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753300Ta1 implements BDVideoUploaderListener {
    public final /* synthetic */ C753290Ta0 LIZ;
    public final /* synthetic */ C0R93 LIZIZ;
    public final /* synthetic */ BDVideoUploader LIZJ;
    public final /* synthetic */ C0T5N LIZLLL;
    public final /* synthetic */ InterfaceC753490TaK LJ;
    public final /* synthetic */ UploadAuthKeyConfig LJFF;
    public final /* synthetic */ CreationData LJI;

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final String getStringFromExtern(int i) {
        C749120TJz c749120TJz = new C749120TJz(this.LJI, 0);
        return C0TRC.LIZIZ(c749120TJz.LJIIIIZZ, c749120TJz);
    }

    public final void LIZ(BDVideoInfo bDVideoInfo) {
        BDVideoInfo bDVideoInfo2 = bDVideoInfo;
        if (bDVideoInfo2 == null) {
            bDVideoInfo2 = new BDVideoInfo("", "", -23305L, "", "", "", "");
        }
        this.LIZIZ.LIZJ((int) bDVideoInfo2.mErrorCode, new UploadException(bDVideoInfo2));
        this.LIZJ.close();
    }

    public final void LIZIZ(VideoCreation videoCreation) {
        C0T5N c0t5n;
        if (!JXPrePublishNoEncryption.LIZ() || (c0t5n = this.LIZLLL) == null || c0t5n.LIZ) {
            C748050TFw c748050TFw = C748050TFw.LIZ;
            C0T50 c0t50 = this.LIZ.f2287m;
            if (c0t50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                c0t50 = null;
            }
            C748050TFw.LJIIZILJ(c0t50.LIZ.getCreationId(), videoCreation);
        }
        C1G59.LJIILIIL(C0GHI.LIZIZ, "InfiniSingleVideoUploadTask | end");
        this.LIZIZ.LIZIZ(new C0T4Z(videoCreation, this.LIZ.LJFF()), false);
        this.LIZJ.close();
        this.LJ.LJ(true);
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final int videoUploadCheckNetState(int i, int i2) {
        return C532740Ko9.LIZ(this.LJFF.a, "SynthetiseUploadTaskExtra");
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final void onUploadVideoStage(int i, long j) {
        if (i == 1003) {
            this.LIZ.j = SystemClock.uptimeMillis();
            ((WaitClickPublishTimeCounter) this.LIZ.e.getValue()).LIZJ();
        }
    }

    @Override // com.ss.bduploader.BDVideoUploaderListener
    public final void onLog(final int i, final int i2, final String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", info);
        this.LIZIZ.LIZ(new Object(i, i2, info) { // from class: X.03As
            public final int LIZ;
            public final int LIZIZ;
            public final String LIZJ;

            public final Object[] LIZ() {
                return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C842303As) {
                    return CheckNpe.checkEqual(((C842303As) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("UploadSDKLog:%s,%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ = i;
                this.LIZIZ = i2;
                this.LIZJ = info;
            }
        }, DispatchPath.OUTER);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    @Override // com.ss.bduploader.BDVideoUploaderListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNotify(int r16, long r17, com.ss.bduploader.BDVideoInfo r19) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C753300Ta1.onNotify(int, long, com.ss.bduploader.BDVideoInfo):void");
    }

    public C753300Ta1(C753290Ta0 c753290Ta0, C0R93 c0r93, BDVideoUploader bDVideoUploader, C0T5N c0t5n, C21448618q1 c21448618q1, UploadAuthKeyConfig uploadAuthKeyConfig, CreationData creationData) {
        this.LIZ = c753290Ta0;
        this.LIZIZ = c0r93;
        this.LIZJ = bDVideoUploader;
        this.LIZLLL = c0t5n;
        this.LJ = c21448618q1;
        this.LJFF = uploadAuthKeyConfig;
        this.LJI = creationData;
    }
}
