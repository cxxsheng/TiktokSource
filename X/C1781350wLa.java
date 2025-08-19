package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.0wLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781350wLa implements TypedOutput {
    public final MutableSharedFlow<Integer> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final Function0<InputStream> LJFF;

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final String fileName() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final long length() {
        return this.LJ;
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final String md5Stub() {
        return this.LIZJ;
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
    public final String mimeType() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public final void writeTo(OutputStream outputStream) throws Throwable {
        Object objCreateFailure;
        try {
            InputStream inputStreamInvoke = this.LJFF.invoke();
            Throwable th = null;
            try {
                InputStream inputStream = inputStreamInvoke;
                byte[] bArr = new byte[4096];
                long j = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    j += i;
                    if (outputStream != null) {
                        outputStream.write(bArr, 0, i);
                    }
                    if (!(outputStream instanceof ByteArrayOutputStream)) {
                        this.LIZ.tryEmit(Integer.valueOf((int) RangesKt___RangesKt.coerceAtMost((100 * j) / this.LJ, 99L)));
                    }
                    th = null;
                }
                CloseableKt.closeFinally(inputStreamInvoke, th);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.med.upl.imupload.DirectPictureUploader$PictureTypedFile", "wrt", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        CloseableKt.closeFinally(inputStreamInvoke, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = null;
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.i.sd.cha.med.upl.imupload.DirectPictureUploader$PictureTypedFile", "wrt", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return;
        }
        IMLog.LIZLLL("DirectPictureUploader", "writeTo failed", thM1869exceptionOrNullimpl);
        throw thM1869exceptionOrNullimpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1781350wLa(MutableSharedFlow<Integer> progressFlow, String fileName, String md5, String mimeType, long j, Function0<? extends InputStream> inputStream) {
        Intrinsics.checkNotNullParameter(progressFlow, "progressFlow");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        this.LIZ = progressFlow;
        this.LIZIZ = fileName;
        this.LIZJ = md5;
        this.LIZLLL = mimeType;
        this.LJ = j;
        this.LJFF = inputStream;
    }
}
