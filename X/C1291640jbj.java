package X;

import O.O;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.msg.network.HttpMethod;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;

/* renamed from: X.0jbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291640jbj {
    public HttpMethod LIZIZ;
    public String LIZJ;
    public C12Z8 LJI;
    public InterfaceC1430330nDQ LJII;
    public String LIZ = "";
    public final LinkedHashMap<String, String> LIZLLL = new LinkedHashMap<>();
    public final LinkedHashMap<String, String> LJ = new LinkedHashMap<>();
    public final LinkedHashMap<String, String> LJFF = new LinkedHashMap<>();

    public final String LIZLLL(String str) {
        String str2 = this.LIZ;
        if (str2 != null && (str2.startsWith("http://") || this.LIZ.startsWith("https://"))) {
            return this.LIZ;
        }
        return Uri.parse(str).buildUpon().encodedPath(this.LIZ).build().toString();
    }

    public final void LIZIZ(String str, String str2) {
        this.LIZLLL.put(str, str2);
    }

    public final void LIZ(String str, String str2, boolean z) throws UnsupportedEncodingException {
        if (str != null) {
            if (z) {
                try {
                    str = URLEncoder.encode(str, "UTF-8");
                    str2 = URLEncoder.encode(str2, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.upl13", "afor4fie", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    throw new RuntimeException(O.C("Unable to convert query parameter \"", str, "\" value to UTF-8: ", str2), e);
                }
            }
            if (str2 != null && !str2.isEmpty()) {
                this.LJFF.put(str, str2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("field param name must not be null.");
    }

    public final void LIZJ(String str, String str2, boolean z) throws UnsupportedEncodingException {
        if (str != null) {
            if (z) {
                try {
                    str = URLEncoder.encode(str, "UTF-8");
                    str2 = URLEncoder.encode(str2, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.upl13", "aqpar", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    throw new RuntimeException(O.C("Unable to convert query parameter \"", str, "\" value to UTF-8: ", str2), e);
                }
            }
            if (str2 != null && !str2.isEmpty()) {
                this.LJ.put(str, str2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Query param name must not be null.");
    }
}
