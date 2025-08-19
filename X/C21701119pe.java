package X;

import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.LoadEventType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.19pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21701119pe implements Cloneable {
    public String a;
    public String b;

    public Object clone() {
        return super.clone();
    }

    public C21701119pe() {
        this.a = "0620010001";
        this.b = "";
    }

    public final boolean LIZ() {
        return new File(C21702719pu.LJI(this.b)).exists();
    }

    public final boolean LIZIZ() {
        return new File(C21702719pu.LIZJ(this.b)).exists();
    }

    public final int LJFF() {
        return Integer.parseInt(this.a.substring(0, 3));
    }

    public final boolean LJII() {
        if (this.a.equals("0620010001") && this.b.equals("")) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VersionPair{mCoreVersion='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", mCoreMd5='");
        sb.append(this.b);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZJ(C21701219pf c21701219pf) {
        if (!LJII()) {
            c21701219pf.LIZ = LoadEventType.CheckSoVersion_has_cachesoVersionCode;
            if (this.a.length() >= 10) {
                c21701219pf.LIZ = LoadEventType.CheckSoVersion_not_old_soVersion;
                if (this.a.compareToIgnoreCase("0621130004009") >= 0 && this.a.length() == C21704419qB.LIZJ.length() && this.a.substring(3, 6).compareToIgnoreCase("113") >= 0) {
                    return true;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] checkNewSdkSoVersion failed.");
            sb.append(this.a);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            C21702119po.LIZLLL(EventType.LOAD_SDK_SO_MISMATCH);
            return false;
        }
        return true;
    }

    public C21701119pe(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
