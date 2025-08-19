package X;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: X.11PW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PW {
    public String LJ;
    public int LJFF;
    public boolean LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIJ;
    public JSONObject LJIIJJI;
    public String LJIIL;
    public long LIZ = -1;
    public int LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJIIIZ = -1;

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LJ});
    }

    public final void LIZ(C11XA c11xa) {
        C11UI c11ui = c11xa.LIZ;
        this.LJIIJ = c11ui.LJJIJIL;
        this.LJIIJJI = c11ui.LJIIIZ;
        this.LJIIL = c11ui.LJIIJ;
    }

    public final void LIZIZ(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.LIZ = downloadInfo.getId();
        this.LIZIZ = downloadInfo.getStatus();
        this.LIZLLL = downloadInfo.getCurBytes();
        this.LIZJ = downloadInfo.getTotalBytes();
        this.LJ = downloadInfo.getTargetFilePath();
        BaseException failedException = downloadInfo.getFailedException();
        if (failedException != null) {
            this.LJFF = failedException.getErrorCode();
        } else {
            this.LJFF = 0;
        }
        this.LJI = downloadInfo.isOnlyWifi();
        this.LJII = downloadInfo.getRealDownloadTime();
        this.LJIIIZ = downloadInfo.getCurBytes();
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if ((obj instanceof C11PW) && obj != null) {
            C11PW c11pw = (C11PW) obj;
            if (this.LIZ == c11pw.LIZ) {
                z = true;
            } else {
                z = false;
            }
            if (this.LIZIZ == c11pw.LIZIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.LIZJ == c11pw.LIZJ) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((TextUtils.isEmpty(this.LJ) && TextUtils.isEmpty(c11pw.LJ)) || (!TextUtils.isEmpty(this.LJ) && !TextUtils.isEmpty(c11pw.LJ) && this.LJ.equals(c11pw.LJ))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z && z2 && z3 && z4) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }
}
