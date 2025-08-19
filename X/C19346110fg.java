package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.settings.MockProfileSetting;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.10fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19346110fg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Boolean LJIILIIL;
    public Boolean LJIILJJIL;
    public final Map<String, String> LJIILL;
    public final String LJIILLIIL;

    public C19346110fg(String str, String str2, String str3, int i) {
        this(str, i, str2, str3, null);
    }

    public C19346110fg(String str, int i, String str2, String str3, String str4) {
        this.LJFF = -1;
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        Boolean bool = Boolean.FALSE;
        this.LJIILIIL = bool;
        this.LJIILJJIL = bool;
        this.LJIILL = new HashMap();
        this.LJIILLIIL = null;
        if (MockProfileSetting.LIZ() && TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("Both of userId & secUserId are empty !!"));
        }
        if (TextUtils.isEmpty(str3)) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("profileSource is empty !!"));
        }
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = null;
        this.LJIILLIIL = str4;
    }
}
