package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.14av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20335814av {
    public final LinkedList<C20335914aw> LIZ = new LinkedList<>();
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final String toString() {
        String string;
        String string2;
        int i = this.LIZLLL;
        if (i == 0) {
            string = this.LIZIZ + ",0";
        } else if (i == 1) {
            string = Integer.toString(this.LIZIZ + 1);
        } else {
            string = (this.LIZIZ + 1) + Constants.ACCEPT_TIME_SEPARATOR_SP + this.LIZLLL;
        }
        int i2 = this.LJ;
        if (i2 == 0) {
            string2 = this.LIZJ + ",0";
        } else if (i2 == 1) {
            string2 = Integer.toString(this.LIZJ + 1);
        } else {
            string2 = (this.LIZJ + 1) + Constants.ACCEPT_TIME_SEPARATOR_SP + this.LJ;
        }
        StringBuilder sb = new StringBuilder("@@ -");
        sb.append(string);
        sb.append(" +");
        sb.append(string2);
        sb.append(" @@\n");
        Iterator<C20335914aw> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C20335914aw next = it.next();
            int i3 = C20335714au.LIZ[next.LIZ.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        sb.append(' ');
                    }
                } else {
                    sb.append('-');
                }
            } else {
                sb.append('+');
            }
            try {
                sb.append(URLEncoder.encode(next.LIZIZ, "UTF-8").replace('+', ' '));
                sb.append("\n");
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.sy.diff.DiffMatchPatch$Patch", "tstr", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new Error("This system does not support UTF-8.", e);
            }
        }
        return sb.toString().replace("%21", "!").replace("%7E", Constants.WAVE_SEPARATOR).replace("%27", "'").replace("%28", "(").replace("%29", ")").replace("%3B", ";").replace("%2F", "/").replace("%3F", "?").replace("%3A", Constants.COLON_SEPARATOR).replace("%40", "@").replace("%26", "&").replace("%3D", "=").replace("%2B", "+").replace("%24", "$").replace("%2C", Constants.ACCEPT_TIME_SEPARATOR_SP).replace("%23", "#");
    }
}
