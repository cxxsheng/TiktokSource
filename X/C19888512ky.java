package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.depend.http.typedoutput.MultipartTypedOutput;
import com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput;
import java.io.IOException;

/* renamed from: X.12ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19888512ky {
    public final TypedOutput LIZ;
    public final String LIZIZ;
    public final String LIZJ = "binary";
    public final boolean LIZLLL;
    public final String LJ;
    public byte[] LJFF;
    public byte[] LJI;
    public boolean LJII;

    public final void LIZ() {
        if (this.LJII) {
            return;
        }
        this.LJFF = MultipartTypedOutput.LIZ(this.LJ, this.LIZLLL, false);
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        TypedOutput typedOutput = this.LIZ;
        try {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Content-Disposition: form-data; name=\"");
            sb.append(str);
            String strFileName = typedOutput.fileName();
            if (strFileName != null) {
                sb.append("\"; filename=\"");
                sb.append(strFileName);
            }
            sb.append("\"\r\nContent-Type: ");
            sb.append(typedOutput.mimeType());
            long length = typedOutput.length();
            if (length != -1) {
                sb.append("\r\nContent-Length: ");
                sb.append(length);
            }
            sb.append("\r\nContent-Transfer-Encoding: ");
            sb.append(str2);
            sb.append("\r\n\r\n");
            this.LJI = sb.toString().getBytes("UTF-8");
            this.LJII = true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.dep.ht.typedoutput.MultipartTypedOutput", "buhea", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException("Unable to write multipart header", e);
        }
    }

    public C19888512ky(String str, TypedOutput typedOutput, String str2, boolean z) {
        this.LIZIZ = str;
        this.LIZ = typedOutput;
        this.LIZLLL = z;
        this.LJ = str2;
    }
}
