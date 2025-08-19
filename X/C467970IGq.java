package X;

import android.text.TextUtils;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;

/* renamed from: X.0IGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467970IGq {
    public long LIZIZ;
    public String LIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";

    public final ThirdPartyAuthInfo LIZ() {
        if (!TextUtils.isEmpty(this.LJFF)) {
            ThirdPartyAuthInfo thirdPartyAuthInfo = new ThirdPartyAuthInfo(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJI);
            thirdPartyAuthInfo.i = this.LJFF;
            thirdPartyAuthInfo.j = this.LJII;
            return thirdPartyAuthInfo;
        }
        throw new IllegalStateException("platform cannot be null");
    }
}
