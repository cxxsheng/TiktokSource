package X;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.07eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1954907eS {
    public static final Set<String> LJIIJJI;
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public String LJI;
    public final boolean LJII;
    public String LJIIIIZZ;
    public long LJIIIZ;
    public Map<String, String> LJIIJ;

    static {
        HashSet hashSet = new HashSet();
        LJIIJJI = hashSet;
        hashSet.add("pk");
        hashSet.add("anchor_profile");
        hashSet.add("audience_linkmic");
        hashSet.add("anchor_linkmic");
        hashSet.add("audience_audio");
    }

    public void setReportType(String str) {
        this.LJI = str;
    }

    public void setRequestPage(String str) {
        this.LJIIIIZZ = str;
    }

    public static boolean LIZ(String str) {
        if (!TextUtils.isEmpty(str) && ((HashSet) LJIIJJI).contains(str)) {
            return true;
        }
        return false;
    }

    public C1954907eS(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
    }

    public C1954907eS(String str, String str2, String str3, String str4, long j, boolean z, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = z;
    }
}
