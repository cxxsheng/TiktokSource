package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.12ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19888112ku {
    public final String LIZIZ;
    public final List<C19888012kt> LIZ = new ArrayList();
    public final String LIZJ = "UTF-8";

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZIZ() {
        String strLIZ;
        if (((ArrayList) this.LIZ).isEmpty()) {
            return this.LIZIZ;
        }
        List<C19888012kt> list = this.LIZ;
        String str = this.LIZJ;
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC19888212kv interfaceC19888212kv = (InterfaceC19888212kv) it.next();
            String strLIZ2 = C02GM.LIZ(interfaceC19888212kv.getName(), str);
            String value = interfaceC19888212kv.getValue();
            if (value != null) {
                strLIZ = C02GM.LIZ(value, str);
            } else {
                strLIZ = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strLIZ2);
            sb.append("=");
            sb.append(strLIZ);
        }
        String string = sb.toString();
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() != 0) {
            int iIndexOf = this.LIZIZ.indexOf(63);
            if (iIndexOf >= 0) {
                if (this.LIZIZ.indexOf(61, iIndexOf) > 0) {
                    int i = iIndexOf + 1;
                    String strSubstring = this.LIZIZ.substring(0, i);
                    String strSubstring2 = this.LIZIZ.substring(i);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strSubstring);
                    sb2.append(string);
                    sb2.append("&");
                    sb2.append(strSubstring2);
                    return StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZIZ);
                sb3.append("&");
                sb3.append(string);
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LIZIZ);
            sb4.append("?");
            sb4.append(string);
            return StringBuilderCache.release(sb4);
        }
        return string;
    }

    public C19888112ku(String str) {
        this.LIZIZ = str;
    }

    public final void LIZ(String str, String str2) {
        ((ArrayList) this.LIZ).add(new C19888012kt(str, str2));
    }
}
