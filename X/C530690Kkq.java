package X;

import android.net.Uri;
import bytedance.io.BdFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDMediaDataReader;
import java.io.BufferedInputStream;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530690Kkq implements BDMediaDataReader {
    public final Uri LIZ;
    public final long LIZIZ;
    public InputStream LIZJ;
    public BufferedInputStream LIZLLL;

    @Override // com.ss.bduploader.BDMediaDataReader
    public final int close(int i) {
        Unit unit;
        try {
            BufferedInputStream bufferedInputStream = this.LIZLLL;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.up.vid79", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return 0;
        }
    }

    @Override // com.ss.bduploader.BDMediaDataReader
    public final int open(int i) {
        Object objCreateFailure;
        try {
            objCreateFailure = BdFileSystem.getInputStream(C1621630sBy.LJI(), this.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.j.met1.up.vid79", "op", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        InputStream inputStream = (InputStream) objCreateFailure;
        this.LIZJ = inputStream;
        if (inputStream != null) {
            return 1;
        }
        return -1;
    }

    @Override // com.ss.bduploader.BDMediaDataReader
    public final long getValue(int i, int i2) {
        if (i2 == 0) {
            return this.LIZIZ;
        }
        return 0L;
    }

    public C530690Kkq(Uri filePath, long j) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
        this.LIZIZ = j;
    }

    @Override // com.ss.bduploader.BDMediaDataReader
    public final int read(int i, long j, byte[] bArr, int i2) {
        if (this.LIZJ == null) {
            return -1;
        }
        if (j > this.LIZIZ) {
            return 0;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.LIZJ);
        this.LIZLLL = bufferedInputStream;
        return bufferedInputStream.read(bArr);
    }
}
